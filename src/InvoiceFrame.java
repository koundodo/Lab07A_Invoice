import javax.swing.*;
import java.awt.*;

public class InvoiceFrame extends JFrame
{
    private JTextField productNameField;
    private JTextField unitPriceField;
    private JTextField quantityField;
    private JTextArea invoiceArea;

    private JButton addItemButton;
    private JButton clearFieldsButton;
    private JButton exitButton;

    private Invoice invoice;
    public InvoiceFrame()
    {
        invoice = new Invoice();
        setTitle("Invoice Entry");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createInputPanel();
        createInvoicePanel();
        createButtonPanel();

        setSize(750, 500);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void createInputPanel ()
    {
        JPanel inputPanel = new JPanel(new GridLayout(4,2,10,10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Line Item"));
        JLabel productNameLabel = new JLabel("Product Name:");
        JLabel unitPriceLabel = new JLabel("Unit Price:");
        JLabel quantityLabel = new JLabel("Quantity:");

        productNameField = new JTextField();
        unitPriceField = new JTextField();
        quantityField = new JTextField();

        addItemButton = new JButton("Add Item");
        clearFieldsButton = new JButton("Clear Fields");

        addItemButton.addActionListener(e -> addLineItem());
        clearFieldsButton.addActionListener(e -> clearFields());

        inputPanel.add(productNameLabel);
        inputPanel.add(productNameField);
        inputPanel.add(unitPriceLabel);
        inputPanel.add(unitPriceField);
        inputPanel.add(quantityLabel);
        inputPanel.add(quantityField);
        inputPanel.add(addItemButton);
        inputPanel.add(clearFieldsButton);

        add(inputPanel, BorderLayout.WEST);
    }
    private void createInvoicePanel()
    {
        JPanel invoicePanel = new JPanel(new BorderLayout());
        invoicePanel.setBorder(BorderFactory.createTitledBorder("Invoice"));

        invoiceArea = new JTextArea(20, 40);
        invoiceArea.setEditable(false);
        invoiceArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(invoiceArea);
        invoicePanel.add(scrollPane, BorderLayout.CENTER);
        add(invoicePanel, BorderLayout.CENTER);
    }
    private void createButtonPanel()
    {
        JPanel buttonPanel = new JPanel();
        exitButton = new JButton("Exit");
        exitButton.addActionListener(e -> System.exit(0));
        buttonPanel.add(exitButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    private void addLineItem()
    {
        String productName = productNameField.getText();
        if(productName.equals(""))
        {
            JOptionPane.showMessageDialog(this, "Please enter a product name.");
            return;
        }
        try
        {
            double unitPrice = Double.parseDouble(unitPriceField.getText());
            int quantity = Integer.parseInt(quantityField.getText());

            if (unitPrice <= 0 || quantity <= 0)
            {
                JOptionPane.showMessageDialog(this, "Price and quantity must be greater than zero");
                return;
            }
            Product product = new Product(productName, unitPrice);
            LineItem item = new LineItem(product, quantity);

            invoice.addLineItem(item);
            invoiceArea.setText(invoice.getInvoiceText());
            clearFields();
        }
        catch(NumberFormatException e)
        {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers for price and quantity.");
        }
    }
    private void clearFields()
    {
        productNameField.setText("");
        unitPriceField.setText("");
        quantityField.setText("");
        productNameField.requestFocus();

    }

}
