package smartfood.domain;

public class MenuItem {
    private String id;
    private String name;
    private double price;
    private boolean available;

    public MenuItem(String id, String name, double price, boolean available) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.available = available;
    }

    public String getId() {
    	return id; 
    	}
    public String getName() {
    	return name; 
    	}
    public double getPrice() {
    	return price; 
    	}
    public boolean isAvailable() {
    	return available; 
    	}

    public void setAvailable(boolean available) {
    	this.available = available; 
    	}
}