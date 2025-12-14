package vn.quynhon.phongtro.model;

public class Room {
    private int id;
    private String title;
    private String description;
    private double price;
    private double area;
    private String address;
    private String image;

    public Room() {
    }

    public Room(int id, String title, String description, double price, double area, String address, String image) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.price = price;
        this.area = area;
        this.address = address;
        this.image = image;
    }

    // Các Getter và Setter (Bắt buộc phải có để JSP đọc được dữ liệu)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
}