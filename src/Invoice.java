import java.util.ArrayList;

public class Invoice
{
    private ArrayList<LineItem> lineItems;
    public Invoice()
    {
        lineItems = new ArrayList<>();
    }
    public void addLineItem(LineItem item)
    {
        lineItems.add(item);
    }
    public double getTotal()
    {
        double total = 0;
        for (LineItem item : lineItems)
        {
            total += item.getTotal();
        }
        return total;
    }
    public String getInvoiceText()
    {
        String output = "";
        output += "INVOICE\n";
        output += "----------------------------------------------\n";
        output += String.format("%-15s %-8s %-12s %-10s\n", "Product", "Qty", "Unit Price", "Total");

        for (LineItem item : lineItems)
        {
            output += String.format(
                    "%-15s %-8d $%-11.2f $%-10.2f\n", item.getProduct().getName(),
                    item.getQuantity(), item.getProduct().getUnitPrice(), item.getTotal());
        }
        output += "----------------------------------------------\n";
        output += String.format("TOTAL AMOUNT DUE: $%.2f\n", getTotal());
        return output;
    }
}
