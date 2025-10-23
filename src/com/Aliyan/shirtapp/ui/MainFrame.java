package com.Aliyan.shirtapp.ui;

import com.Aliyan.shirtapp.domain.ProfitCalculator;
import com.Aliyan.shirtapp.service.AnalysisFactory;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.xy.XYSeries;
import org.jfree.data.xy.XYSeriesCollection;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.net.URL;
import java.util.Hashtable;
import java.util.List;

public class MainFrame extends JFrame {
    private static final long serialVersionUID = 1L;

    // --- Shared model & result table ---
    private ProfitCalculator calculator;
    private final DefaultTableModel beModel =
        new DefaultTableModel(new Object[]{"Break-Even Qty"}, 0);
    private final JTable beTable = new JTable(beModel);

    // --- Run Profit tab controls ---
    private final JTextField kField     = new JTextField("20", 6);
    private final JTextField mField     = new JTextField("0.5", 6);
    private final JTextField fixedField = new JTextField("2500",6);
    private final JTextField varField   = new JTextField("15",6);
    private final JButton    computeBtn = new JButton("Compute");
    private final JLabel     optimumLabel    = new JLabel("–");
    private final JLabel     breakEvenLabel  = new JLabel("–");
    private final ChartPanel chartPanel      = new ChartPanel(null);

    // --- Sensitivity tab controls ---
    private final JSpinner kSpinner     = new JSpinner(new SpinnerNumberModel(20.0, 0.0, 1000.0, 1.0));
    private final JSlider  mSlider      = new JSlider(25, 65, 50);
    private final JSpinner fixedSpinner = new JSpinner(new SpinnerNumberModel(2500.0, 0.0, 10000.0, 50.0));
    private final JSpinner varSpinner   = new JSpinner(new SpinnerNumberModel(15.0, 0.0, 100.0, 1.0));

    public MainFrame() {
        super("T-Shirt Profit Optimiser");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        ((JComponent)getContentPane()).setBorder(new EmptyBorder(10,10,10,10));
        setLayout(new BorderLayout(10,10));

        // Nimbus look-and-feel
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            SwingUtilities.updateComponentTreeUI(this);
        } catch(Exception ignored){}

        // Build and add tabs
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Run Profit",  buildProfitTab());
        tabs.addTab("Sensitivity", buildSensitivityTab());
        tabs.addTab("Break-Even",  buildBreakEvenTab());
        add(tabs, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);

        // Populate initial sample data:
        doComputeFromFields();
    }

    // 1) Profit tab: text-fields + compute button + inline chart + results
    private JPanel buildProfitTab() {
        JPanel p = new JPanel(new BorderLayout(10,10));

        // 1) Inputs panel
        JPanel in = new JPanel(new GridLayout(5,2,5,5));
        in.setBorder(new TitledBorder("Inputs"));

        addRow(in, "k (start price £):", kField);
        addRow(in, "m (price sens. £/unit):", mField);
        addRow(in, "Fixed cost (£):", fixedField);
        addRow(in, "Variable cost (£/shirt):", varField);

        // ——— icon + compute button ———
        // load & scale icon
        URL iconUrl = getClass().getResource(
            "/com/Aliyan/shirtapp/ui/icons/5027823_calculator_coin_dollar_money_icon.png"
        );
        if (iconUrl != null) {
            ImageIcon raw = new ImageIcon(iconUrl);
            Image scaled = raw.getImage()
                              .getScaledInstance(16, 16, Image.SCALE_SMOOTH);
            computeBtn.setIcon(new ImageIcon(scaled));
            computeBtn.setHorizontalTextPosition(SwingConstants.RIGHT);
            computeBtn.setIconTextGap(6);
        }
        // wrap in FlowLayout so it’s centered (or adjust to LEFT/RIGHT as you like)
        JPanel btnWrapper = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        btnWrapper.setOpaque(false);
        btnWrapper.add(computeBtn);

        in.add(new JLabel());       // empty cell
        in.add(btnWrapper);

        p.add(in, BorderLayout.NORTH);

        // 2) Chart area
        chartPanel.setPreferredSize(new Dimension(450,250));
        p.add(chartPanel, BorderLayout.CENTER);

        // 3) Results panel
        JPanel res = new JPanel(new GridLayout(1,4,5,5));
        res.setBorder(new TitledBorder("Results"));
        res.add(new JLabel("Optimal:"));    res.add(optimumLabel);
        res.add(new JLabel("Break-even:")); res.add(breakEvenLabel);
        p.add(res, BorderLayout.SOUTH);

        computeBtn.addActionListener(e -> doComputeFromFields());
        return p;
    }


    // 2) Sensitivity tab: spinners & slider update inline chart
    private JPanel buildSensitivityTab() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        JPanel ctrl = new JPanel(new GridLayout(4,2,5,5));
        ctrl.setBorder(new TitledBorder("Sensitivity Controls"));

        // Row 1–4: parameter labels and controls
        ctrl.add(new JLabel("k (start price):"));         ctrl.add(kSpinner);
        ctrl.add(new JLabel("m (price sensitivity):"));   ctrl.add(mSlider);
        ctrl.add(new JLabel("Fixed cost (£):"));          ctrl.add(fixedSpinner);
        ctrl.add(new JLabel("Variable cost (£/shirt):")); ctrl.add(varSpinner);

        // ── Configure mSlider for true 0.01 resolution ──────────
        // Internal range 25..65 corresponds to m = 0.25..0.65
        mSlider.setMinimum(25);
        mSlider.setMaximum(65);
        mSlider.setValue(50);                  // default = 0.50

        // minor tick every 1 step = 0.01  
        mSlider.setMinorTickSpacing(1);
        // major tick every 10 steps = 0.10  
        mSlider.setMajorTickSpacing(10);

        mSlider.setPaintTicks(true);
        mSlider.setPaintLabels(true);
        // custom labels at 25,35,45,55,65 rendered as decimals
        Hashtable<Integer, JLabel> labelTable = new Hashtable<>();
        for (int v = 25; v <= 65; v += 10) {
            labelTable.put(v, new JLabel(String.format("%.2f", v / 100.0)));
        }
        mSlider.setLabelTable(labelTable);

        // widen it so the decimal labels don’t overlap
        mSlider.setPreferredSize(new Dimension(
            300, mSlider.getPreferredSize().height
        ));

        p.add(ctrl, BorderLayout.NORTH);

        // Chart area below
        chartPanel.setPreferredSize(new Dimension(450,250));
        p.add(chartPanel, BorderLayout.CENTER);

        // Link all controls to the same ChangeListener
        ChangeListener cl = (ChangeEvent e) -> {
            double k  = ((Number)kSpinner.getValue()).doubleValue();
            double m  = mSlider.getValue() / 100.0;   // precise to 0.01
            double fc = ((Number)fixedSpinner.getValue()).doubleValue();
            double vc = ((Number)varSpinner.getValue()).doubleValue();
            runCalculation(k, m, fc, vc, false);
        };

        kSpinner.addChangeListener(cl);
        mSlider .addChangeListener(cl);
        fixedSpinner.addChangeListener(cl);
        varSpinner.addChangeListener(cl);

        return p;
    }




    // 3) Break-Even tab: table of roots + highlight button
    private JPanel buildBreakEvenTab() {
        JPanel p = new JPanel(new BorderLayout(10,10));
        p.setBorder(new TitledBorder("Break-Even Quantities"));

        beTable.setFillsViewportHeight(true);
        p.add(new JScrollPane(beTable), BorderLayout.CENTER);

        JButton hl = new JButton("Highlight on Chart");
        hl.addActionListener(e -> {
            if (calculator != null) {
                List<Integer> roots = calculator.findBreakEvenQuantities();
                JOptionPane.showMessageDialog(this,
                    "Would overlay markers at: " + roots
                );
            }
        });
        p.add(hl, BorderLayout.SOUTH);
        return p;
    }

    // Runs computation reading only from the text fields
    private void doComputeFromFields() {
        try {
            double k  = Double.parseDouble(kField.getText());
            double m  = Double.parseDouble(mField.getText());
            double fc = Double.parseDouble(fixedField.getText());
            double vc = Double.parseDouble(varField.getText());
            if (m < 0.25 || m > 0.65) {
                mField.setBorder(new LineBorder(Color.RED, 2));
                JOptionPane.showMessageDialog(
                    this,
                    "Price sensitivity (m) must be between 0.25 and 0.65.",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
                );
                return;
            }
            runCalculation(k,m,fc,vc, true);
        } catch(NumberFormatException ex) {
            mField.setBorder(new LineBorder(Color.RED,2));
            JOptionPane.showMessageDialog(this,
                "Please enter valid numeric values (m between 0.25–0.65).",
                "Input Error", JOptionPane.ERROR_MESSAGE
            );
        }
    }

    // Shared logic: update chart, labels, and optionally break-even table
    private void runCalculation(double k, double m,
                                double fc, double vc,
                                boolean updateTable)
    {
        calculator = AnalysisFactory.createProfitCalculator(k,m,fc,vc);
        int bestX    = calculator.findMaxProfitQuantity();
        double bestP = calculator.profitAt(bestX);
        List<Integer> roots = calculator.findBreakEvenQuantities();

        optimumLabel.setText(bestX + " → £" + String.format("%.2f", bestP));
        breakEvenLabel.setText( roots.isEmpty() ? "None" : roots.toString() );

        // update inline chart
        XYSeries series = new XYSeries("Profit");
        for(int x=0; x<=bestX*2; x++){
            series.add(x, calculator.profitAt(x));
        }
        JFreeChart chart = ChartFactory.createXYLineChart(
            "Profit vs Quantity", "Quantity", "Profit (£)",
            new XYSeriesCollection(series)
        );
        chartPanel.setChart(chart);

        // optionally refill the break-even table
        if(updateTable){
            beModel.setRowCount(0);
            roots.forEach(r -> beModel.addRow(new Object[]{r}));
        }
    }

    // Utility: add a right-aligned label + centred component
    private void addRow(JPanel p, String text, JComponent comp) {
        JLabel lbl = new JLabel(text);
        lbl.setHorizontalAlignment(SwingConstants.RIGHT);
        p.add(lbl);

        if(comp instanceof JTextField){
            ((JTextField)comp).setHorizontalAlignment(SwingConstants.CENTER);
        }
        p.add(comp);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
    
    
}

