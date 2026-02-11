package ac.rw.restfullApiAssignment.controller.restaurant;

import ac.rw.restfullApiAssignment.model.restaurant.MenuItem;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/menu")
public class MenuController {
    
    private List<MenuItem> menuItems = new ArrayList<>();
    private Long nextId = 1L;
    
    // Initialize with 8 menu items
    public MenuController() {
        menuItems.add(new MenuItem(nextId++, "Caesar Salad", 
                "Fresh romaine lettuce with Caesar dressing", 8.99, "Appetizer", true));
        menuItems.add(new MenuItem(nextId++, "Buffalo Wings", 
                "Spicy chicken wings with ranch", 12.99, "Appetizer", true));
        menuItems.add(new MenuItem(nextId++, "Grilled Salmon", 
                "Atlantic salmon with vegetables", 24.99, "Main Course", true));
        menuItems.add(new MenuItem(nextId++, "Beef Burger", 
                "Angus beef with cheese and fries", 15.99, "Main Course", true));
        menuItems.add(new MenuItem(nextId++, "Margherita Pizza", 
                "Classic pizza with tomato and mozzarella", 13.99, "Main Course", false));
        menuItems.add(new MenuItem(nextId++, "Chocolate Cake", 
                "Rich chocolate layer cake", 7.99, "Dessert", true));
        menuItems.add(new MenuItem(nextId++, "Tiramisu", 
                "Italian coffee-flavored dessert", 8.99, "Dessert", true));
        menuItems.add(new MenuItem(nextId++, "Fresh Lemonade", 
                "Homemade lemonade", 4.99, "Beverage", true));
    }
    
    // GET /api/menu - Get all menu items
    @GetMapping
    public ResponseEntity<List<MenuItem>> getAllMenuItems() {
        return new ResponseEntity<>(menuItems, HttpStatus.OK);
    }
    
    // GET /api/menu/{id} - Get specific menu item
    @GetMapping("/{id}")
    public ResponseEntity<MenuItem> getMenuItemById(@PathVariable Long id) {
        for (MenuItem item : menuItems) {
            if (item.getId().equals(id)) {
                return new ResponseEntity<>(item, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // GET /api/menu/category/{category} - Get items by category
    @GetMapping("/category/{category}")
    public ResponseEntity<List<MenuItem>> getItemsByCategory(@PathVariable String category) {
        List<MenuItem> results = new ArrayList<>();
        
        for (MenuItem item : menuItems) {
            if (item.getCategory().equalsIgnoreCase(category)) {
                results.add(item);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/menu/available?available=true - Get available items
    @GetMapping("/available")
    public ResponseEntity<List<MenuItem>> getAvailableItems(
            @RequestParam(defaultValue = "true") boolean available) {
        List<MenuItem> results = new ArrayList<>();
        
        for (MenuItem item : menuItems) {
            if (item.isAvailable() == available) {
                results.add(item);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // GET /api/menu/search?name={name} - Search by name
    @GetMapping("/search")
    public ResponseEntity<List<MenuItem>> searchByName(@RequestParam String name) {
        List<MenuItem> results = new ArrayList<>();
        
        for (MenuItem item : menuItems) {
            if (item.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(item);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // POST /api/menu - Add new menu item
    @PostMapping
    public ResponseEntity<MenuItem> addMenuItem(@RequestBody MenuItem menuItem) {
        menuItem.setId(nextId++);
        menuItems.add(menuItem);
        return new ResponseEntity<>(menuItem, HttpStatus.CREATED);
    }
    
    // PUT /api/menu/{id}/availability - Toggle availability
    @PutMapping("/{id}/availability")
    public ResponseEntity<MenuItem> toggleAvailability(@PathVariable Long id) {
        for (MenuItem item : menuItems) {
            if (item.getId().equals(id)) {
                item.setAvailable(!item.isAvailable());
                return new ResponseEntity<>(item, HttpStatus.OK);
            }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // DELETE /api/menu/{id} - Remove menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMenuItem(@PathVariable Long id) {
        boolean removed = menuItems.removeIf(item -> item.getId().equals(id));
        
        if (removed) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}