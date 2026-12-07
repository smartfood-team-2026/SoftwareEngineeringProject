
package smartfood.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Restaurant {

    private String id;
    private String name;
    private boolean open;
    private List<MenuItem> menu;

    public Restaurant(String id, String name, boolean open) {

        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant ID cannot be empty");
        }

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Restaurant name cannot be empty");
        }

        this.id = id;
        this.name = name;
        this.open = open;
        this.menu = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public List<MenuItem> getMenu() {
        return Collections.unmodifiableList(menu);
    }

    public void addMenuItem(MenuItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Menu item cannot be null");
        }

        this.menu.add(item);
    }
}
