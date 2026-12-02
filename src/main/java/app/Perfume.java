package app;

public class Perfume {

    private int id;
    private String name;
    private String brand;
    private String gender;
    private String concentration;
    private String fragranceFamily;
    private int volume;
    private double price;
    private int quantity;
    private String imagePath;

    public Perfume(String name, String brand, String gender,
            String concentration, String fragranceFamily,
            int volume, double price, int quantity,
            String imagePath) {

        this.name = name;
        this.brand = brand;
        this.gender = gender;
        this.concentration = concentration;
        this.fragranceFamily = fragranceFamily;
        this.volume = volume;
        this.price = price;
        this.quantity = quantity;
        this.imagePath = imagePath;
    }

    public Perfume(int id, String name, String brand,
            String gender, String concentration,
            String fragranceFamily, int volume,
            double price, int quantity, String imagePath) {

        this(name, brand, gender, concentration,
                fragranceFamily, volume, price,
                quantity, imagePath);

        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getConcentration() {
        return concentration;
    }

    public void setConcentration(String concentration) {
        this.concentration = concentration;
    }

    public String getFragranceFamily() {
        return fragranceFamily;
    }

    public void setFragranceFamily(String fragranceFamily) {
        this.fragranceFamily = fragranceFamily;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }

    @Override
    public String toString() {
        return brand + " - " + name + " (" + volume + " ml)";
    }

    public Object[] getProperties() {
        return new Object[]{
            id, name, brand, gender, concentration,
            fragranceFamily, volume, price, quantity
        };
    }
}