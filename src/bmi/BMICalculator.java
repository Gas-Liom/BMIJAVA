package bmi;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;

public class BMICalculator extends JFrame {

    // Colors
    private static final Color BG_DARK      = new Color(15, 23, 42);
    private static final Color BG_CARD      = new Color(30, 41, 59);
    private static final Color ACCENT       = new Color(99, 102, 241);
    private static final Color ACCENT_LIGHT = new Color(129, 140, 248);
    private static final Color TEXT_PRIMARY = new Color(248, 250, 252);
    private static final Color TEXT_MUTED   = new Color(148, 163, 184);
    private static final Color SUCCESS      = new Color(34, 197, 94);
    private static final Color WARNING      = new Color(251, 191, 36);
    private static final Color DANGER       = new Color(239, 68, 68);
    private static final Color INFO         = new Color(56, 189, 248);
    private static final Color BORDER_COLOR = new Color(51, 65, 85);

    // Fonts
    private static final Font FONT_TITLE    = new Font("SansSerif", Font.BOLD, 26);
    private static final Font FONT_SUBTITLE = new Font("SansSerif", Font.PLAIN, 13);
    private static final Font FONT_LABEL    = new Font("SansSerif", Font.BOLD, 12);
    private static final Font FONT_INPUT    = new Font("SansSerif", Font.PLAIN, 15);
    private static final Font FONT_RESULT   = new Font("SansSerif", Font.BOLD, 48);
    private static final Font FONT_CATEGORY = new Font("SansSerif", Font.BOLD, 16);
    private static final Font FONT_SMALL    = new Font("SansSerif", Font.PLAIN, 11);

    // UI Components
    private JTextField heightField;
    private JTextField weightField;
    private JLabel bmiValueLabel;
    private JLabel categoryLabel;
    private JLabel adviceLabel;
    private JLabel bmiRangeLabel;
    private JRadioButton metricBtn;
    private JRadioButton imperialBtn;
    private JPanel resultPanel;
    private JPanel gaugePanel;
    private double currentBMI = -1;

    public BMICalculator() {
        setTitle("BMI Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(BG_DARK);
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel();
        mainPanel.setBackground(BG_DARK);
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

        mainPanel.add(buildHeader());
        mainPanel.add(Box.createVerticalStrut(24));
        mainPanel.add(buildUnitToggle());
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buildInputSection());
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buildCalculateButton());
        mainPanel.add(Box.createVerticalStrut(24));
        mainPanel.add(buildResultSection());
        mainPanel.add(Box.createVerticalStrut(20));
        mainPanel.add(buildBMIScale());

        JScrollPane scrollPane = new JScrollPane(mainPanel);
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(BG_DARK);
        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        add(scrollPane, BorderLayout.CENTER);

        pack();
        setMinimumSize(new Dimension(480, 600));
        setLocationRelativeTo(null);
    }

    private JPanel buildHeader() {
        JPanel panel = new JPanel();
        panel.setBackground(BG_DARK);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel icon = new JLabel("⚖");
        icon.setFont(new Font("SansSerif", Font.PLAIN, 36));
        icon.setForeground(ACCENT_LIGHT);
        icon.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel title = new JLabel("BMI Calculator");
        title.setFont(FONT_TITLE);
        title.setForeground(TEXT_PRIMARY);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Body Mass Index — Know your health status");
        subtitle.setFont(FONT_SUBTITLE);
        subtitle.setForeground(TEXT_MUTED);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(icon);
        panel.add(Box.createVerticalStrut(6));
        panel.add(title);
        panel.add(Box.createVerticalStrut(4));
        panel.add(subtitle);
        return panel;
    }

    private JPanel buildUnitToggle() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        panel.setBackground(BG_DARK);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JPanel toggleBg = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 4));
        toggleBg.setBackground(BG_CARD);
        toggleBg.setBorder(new LineBorder(BORDER_COLOR, 1, true));

        ButtonGroup group = new ButtonGroup();
        metricBtn    = createToggleButton("Metric (kg, cm)",  true);
        imperialBtn  = createToggleButton("Imperial (lb, in)", false);

        group.add(metricBtn);
        group.add(imperialBtn);
        toggleBg.add(metricBtn);
        toggleBg.add(imperialBtn);

        ActionListener unitListener = e -> updateLabels();
        metricBtn.addActionListener(unitListener);
        imperialBtn.addActionListener(unitListener);

        panel.add(toggleBg);
        return panel;
    }

    private JRadioButton createToggleButton(String text, boolean selected) {
        JRadioButton btn = new JRadioButton(text, selected) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isSelected()) {
                    g2.setColor(ACCENT);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    g2.setColor(TEXT_PRIMARY);
                } else {
                    g2.setColor(new Color(0,0,0,0));
                    g2.setColor(TEXT_MUTED);
                }
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setOpaque(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(160, 32));
        return btn;
    }

    private JPanel buildInputSection() {
        JPanel panel = new JPanel(new GridLayout(1, 2, 16, 0));
        panel.setBackground(BG_DARK);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));

        heightField = new JTextField();
        weightField = new JTextField();

        panel.add(buildInputCard("Height", heightField, "cm"));
        panel.add(buildInputCard("Weight", weightField, "kg"));
        return panel;
    }

    private JPanel buildInputCard(String label, JTextField field, String unit) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(BG_CARD);
        card.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(14, 16, 14, 16)
        ));

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        top.setBackground(BG_CARD);
        JLabel lbl = new JLabel(label.toUpperCase());
        lbl.setFont(FONT_LABEL);
        lbl.setForeground(TEXT_MUTED);
        top.add(lbl);

        styleTextField(field);
        field.setName(unit);

        card.add(top, BorderLayout.NORTH);
        card.add(field, BorderLayout.CENTER);
        return card;
    }

    private void styleTextField(JTextField field) {
        field.setBackground(new Color(15, 23, 42));
        field.setForeground(TEXT_PRIMARY);
        field.setCaretColor(ACCENT_LIGHT);
        field.setFont(FONT_INPUT);
        field.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(8, 10, 8, 10)
        ));
        field.addFocusListener(new FocusAdapter() {
            @Override public void focusGained(FocusEvent e) {
                field.setBorder(new CompoundBorder(
                    new LineBorder(ACCENT, 2, true),
                    new EmptyBorder(7, 9, 7, 9)
                ));
            }
            @Override public void focusLost(FocusEvent e) {
                field.setBorder(new CompoundBorder(
                    new LineBorder(BORDER_COLOR, 1, true),
                    new EmptyBorder(8, 10, 8, 10)
                ));
            }
        });
        field.addActionListener(e -> calculate());
    }

    private JPanel buildCalculateButton() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_DARK);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 52));

        JButton btn = new JButton("Calculate BMI") {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = getModel().isPressed() ? ACCENT.darker()
                        : getModel().isRollover() ? ACCENT_LIGHT
                        : ACCENT;
                GradientPaint gp = new GradientPaint(0, 0, c, getWidth(), getHeight(), c.darker());
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 10, 10);
                g2.setColor(Color.WHITE);
                g2.setFont(getFont());
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(getText())) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(getText(), x, y);
                g2.dispose();
            }
        };
        btn.setFont(new Font("SansSerif", Font.BOLD, 15));
        btn.setPreferredSize(new Dimension(0, 48));
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> calculate());

        panel.add(btn, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildResultSection() {
        resultPanel = new JPanel(new BorderLayout(0, 12));
        resultPanel.setBackground(BG_CARD);
        resultPanel.setBorder(new CompoundBorder(
            new LineBorder(BORDER_COLOR, 1, true),
            new EmptyBorder(20, 24, 20, 24)
        ));
        resultPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        resultPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));

        JLabel heading = new JLabel("Your Result");
        heading.setFont(FONT_LABEL);
        heading.setForeground(TEXT_MUTED);

        bmiValueLabel = new JLabel("—");
        bmiValueLabel.setFont(FONT_RESULT);
        bmiValueLabel.setForeground(TEXT_MUTED);

        categoryLabel = new JLabel("Enter your height and weight");
        categoryLabel.setFont(FONT_CATEGORY);
        categoryLabel.setForeground(TEXT_MUTED);

        adviceLabel = new JLabel(" ");
        adviceLabel.setFont(FONT_SMALL);
        adviceLabel.setForeground(TEXT_MUTED);

        bmiRangeLabel = new JLabel(" ");
        bmiRangeLabel.setFont(FONT_SMALL);
        bmiRangeLabel.setForeground(TEXT_MUTED);

        JPanel textPanel = new JPanel();
        textPanel.setBackground(BG_CARD);
        textPanel.setLayout(new BoxLayout(textPanel, BoxLayout.Y_AXIS));
        textPanel.add(heading);
        textPanel.add(Box.createVerticalStrut(4));
        textPanel.add(bmiValueLabel);
        textPanel.add(Box.createVerticalStrut(4));
        textPanel.add(categoryLabel);
        textPanel.add(Box.createVerticalStrut(8));
        textPanel.add(adviceLabel);
        textPanel.add(Box.createVerticalStrut(2));
        textPanel.add(bmiRangeLabel);

        resultPanel.add(textPanel, BorderLayout.CENTER);
        return resultPanel;
    }

    private JPanel buildBMIScale() {
        JPanel wrapper = new JPanel(new BorderLayout(0, 8));
        wrapper.setBackground(BG_DARK);
        wrapper.setAlignmentX(Component.LEFT_ALIGNMENT);
        wrapper.setMaximumSize(new Dimension(Integer.MAX_VALUE, 120));

        JLabel heading = new JLabel("BMI CATEGORIES");
        heading.setFont(FONT_LABEL);
        heading.setForeground(TEXT_MUTED);

        gaugePanel = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawGauge((Graphics2D) g);
            }
        };
        gaugePanel.setPreferredSize(new Dimension(400, 80));
        gaugePanel.setBackground(BG_DARK);

        wrapper.add(heading, BorderLayout.NORTH);
        wrapper.add(gaugePanel, BorderLayout.CENTER);
        return wrapper;
    }

    private void drawGauge(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        int w = gaugePanel.getWidth() - 20;
        int x0 = 10, y0 = 10, h = 20, arc = 6;

        // Segments: Underweight | Normal | Overweight | Obese
        Color[] colors = { INFO, SUCCESS, WARNING, DANGER };
        String[] labels = { "Underweight", "Normal", "Overweight", "Obese" };
        String[] ranges = { "< 18.5", "18.5–24.9", "25–29.9", "≥ 30" };
        float[] widths  = { 0.20f, 0.30f, 0.25f, 0.25f };

        int x = x0;
        for (int i = 0; i < 4; i++) {
            int segW = (int)(w * widths[i]);
            g2.setColor(colors[i]);
            if (i == 0) g2.fillRoundRect(x, y0, segW, h, arc, arc);
            else if (i == 3) g2.fillRoundRect(x, y0, segW, h, arc, arc);
            else g2.fillRect(x, y0, segW, h);

            // Label below
            g2.setColor(TEXT_MUTED);
            g2.setFont(FONT_SMALL);
            g2.drawString(labels[i], x + 2, y0 + h + 14);
            g2.setColor(colors[i]);
            g2.drawString(ranges[i], x + 2, y0 + h + 26);

            x += segW;
        }

        // Draw needle if BMI is calculated
        if (currentBMI > 0) {
            double bmiClamped = Math.max(10, Math.min(40, currentBMI));
            double ratio = (bmiClamped - 10.0) / 30.0;
            int needleX = x0 + (int)(w * ratio);
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2.5f));
            g2.drawLine(needleX, y0 - 4, needleX, y0 + h + 4);
            // Triangle tip
            int[] px = { needleX - 5, needleX + 5, needleX };
            int[] py = { y0 - 4, y0 - 4, y0 - 10 };
            g2.fillPolygon(px, py, 3);
        }
    }

    private void updateLabels() {
        boolean metric = metricBtn.isSelected();
        // Update placeholder hints dynamically
        heightField.setToolTipText(metric ? "Height in centimetres" : "Height in inches");
        weightField.setToolTipText(metric ? "Weight in kilograms" : "Weight in pounds");
    }

    private void calculate() {
        String hText = heightField.getText().trim();
        String wText = weightField.getText().trim();

        if (hText.isEmpty() || wText.isEmpty()) {
            shake(heightField.getText().isEmpty() ? heightField : weightField);
            showError("Please fill in both height and weight.");
            return;
        }

        double height, weight;
        try {
            height = Double.parseDouble(hText);
            weight = Double.parseDouble(wText);
        } catch (NumberFormatException ex) {
            showError("Please enter valid numeric values.");
            return;
        }

        if (height <= 0 || weight <= 0) {
            showError("Values must be greater than zero.");
            return;
        }

        double bmi;
        if (metricBtn.isSelected()) {
            double hM = height / 100.0;
            bmi = weight / (hM * hM);
        } else {
            bmi = (weight / (height * height)) * 703;
        }

        currentBMI = bmi;
        displayResult(bmi);
    }

    private void displayResult(double bmi) {
        String formatted = String.format("%.1f", bmi);
        bmiValueLabel.setText(formatted);

        Color color;
        String category, advice, range;

        if (bmi < 18.5) {
            color    = INFO;
            category = "Underweight";
            advice   = "Consider increasing your caloric intake with nutrient-rich foods.";
            range    = "Healthy range: 18.5 – 24.9";
        } else if (bmi < 25.0) {
            color    = SUCCESS;
            category = "Normal Weight";
            advice   = "Great job! Maintain your healthy lifestyle.";
            range    = "You are within the healthy BMI range.";
        } else if (bmi < 30.0) {
            color    = WARNING;
            category = "Overweight";
            advice   = "Consider a balanced diet and regular physical activity.";
            range    = "Healthy range: 18.5 – 24.9";
        } else {
            color    = DANGER;
            category = "Obese";
            advice   = "Consult a healthcare professional for a personalized plan.";
            range    = "Healthy range: 18.5 – 24.9";
        }

        bmiValueLabel.setForeground(color);
        categoryLabel.setForeground(color);
        categoryLabel.setText(category);
        adviceLabel.setText(advice);
        adviceLabel.setForeground(TEXT_MUTED);
        bmiRangeLabel.setText(range);
        bmiRangeLabel.setForeground(TEXT_MUTED);
        resultPanel.setBorder(new CompoundBorder(
            new LineBorder(color, 2, true),
            new EmptyBorder(19, 23, 19, 23)
        ));

        gaugePanel.repaint();
    }

    private void showError(String msg) {
        bmiValueLabel.setText("!");
        bmiValueLabel.setForeground(DANGER);
        categoryLabel.setText(msg);
        categoryLabel.setForeground(DANGER);
        adviceLabel.setText(" ");
        bmiRangeLabel.setText(" ");
        resultPanel.setBorder(new CompoundBorder(
            new LineBorder(DANGER, 2, true),
            new EmptyBorder(19, 23, 19, 23)
        ));
        currentBMI = -1;
        gaugePanel.repaint();
    }

    private void shake(JComponent comp) {
        Point origin = comp.getLocation();
        Timer t = new Timer(30, null);
        int[] offsets = { -8, 8, -6, 6, -4, 4, -2, 2, 0 };
        final int[] idx = { 0 };
        t.addActionListener(e -> {
            if (idx[0] >= offsets.length) { t.stop(); comp.setLocation(origin); return; }
            comp.setLocation(origin.x + offsets[idx[0]++], origin.y);
        });
        t.start();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {}
            new BMICalculator().setVisible(true);
        });
    }
}
