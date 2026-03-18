import java.awt.*;
import java.awt.event.*;

public class CurrencyConverter extends Frame implements ActionListener {
    private TextField amountInput;
    private Choice fromCurrency, toCurrency;
    private Label resultLabel;
    private Button convertButton;

    // Fixed exchange rates (as of a sample date)
    // 1 USD to: [0] USD, [1] INR, [2] EUR, [3] GBP
    private double[] rates = {1.0, 83.0, 0.92, 0.79};
    private String[] currencies = {"USD", "INR", "EUR", "GBP"};

    public CurrencyConverter() {
        // 1. Frame Setup
        setTitle("AWT Currency Converter");
        setSize(350, 300);
        setLayout(new GridLayout(5, 1, 10, 10));
        setBackground(new Color(240, 240, 240));

        // 2. Input Section
        Panel inputPanel = new Panel(new FlowLayout());
        inputPanel.add(new Label("Amount:"));
        amountInput = new TextField("1", 10);
        inputPanel.add(amountInput);
        add(inputPanel);

        // 3. From Currency Dropdown
        Panel fromPanel = new Panel(new FlowLayout());
        fromPanel.add(new Label("From:"));
        fromCurrency = new Choice();
        for (String c : currencies) fromCurrency.add(c);
        fromPanel.add(fromCurrency);
        add(fromPanel);

        // 4. To Currency Dropdown
        Panel toPanel = new Panel(new FlowLayout());
        toPanel.add(new Label("To:    "));
        toCurrency = new Choice();
        for (String c : currencies) toCurrency.add(c);
        toCurrency.select(1); // Default to INR
        toPanel.add(toCurrency);
        add(toPanel);

        // 5. Result Display
        resultLabel = new Label("Result will appear here", Label.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        add(resultLabel);

        // 6. Convert Button
        convertButton = new Button("Convert Now");
        convertButton.addActionListener(this);
        add(convertButton);

        // Window Closing
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) { dispose(); }
        });

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double amount = Double.parseDouble(amountInput.getText());
            int fromIdx = fromCurrency.getSelectedIndex();
            int toIdx = toCurrency.getSelectedIndex();

            // Logic: Convert to USD first, then to target currency
            double inUSD = amount / rates[fromIdx];
            double finalAmount = inUSD * rates[toIdx];

            resultLabel.setText(String.format("%.2f %s = %.2f %s", 
                                amount, currencies[fromIdx], 
                                finalAmount, currencies[toIdx]));
            
        } catch (NumberFormatException ex) {
            resultLabel.setText("Please enter a valid number!");
        }
    }

    public static void main(String[] args) {
        new CurrencyConverter();
    }
}
