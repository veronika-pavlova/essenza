package app;

public class Sale {

    private int id;
    private int perfumeId;
    private String perfumeName;
    private String brand;
    private int quantity;
    private double unitPrice;
    private double totalPrice;
    private String paymentMethod;
    private String saleDate;

    public Sale(int id, int perfumeId, String perfumeName,
            String brand, int quantity, double unitPrice,
            double totalPrice, String paymentMethod,
            String saleDate) {

        this.id = id;
        this.perfumeId = perfumeId;
        this.perfumeName = perfumeName;
        this.brand = brand;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalPrice = totalPrice;
        this.paymentMethod = paymentMethod;
        this.saleDate = saleDate;
    }

    public int getId() {
        return id;
    }

    public int getPerfumeId() {
        return perfumeId;
    }

    public String getPerfumeName() {
        return perfumeName;
    }

    public String getBrand() {
        return brand;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getSaleDate() {
        return saleDate;
    }

    @Override
    public String toString() {
        return perfumeName + " - " + totalPrice + " €";
    }

    public Object[] getProperties() {
        return new Object[]{
            id,
            saleDate,
            perfumeName,
            brand,
            quantity,
            unitPrice,
            totalPrice,
            paymentMethod
        };
    }
}