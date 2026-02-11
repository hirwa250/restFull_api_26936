package ac.rw.restfullApiAssignment.controller.library;

import ac.rw.restfullApiAssignment.model.library.Book;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {
    
    // In-memory storage for books (like a simple database)
    private List<Book> books = new ArrayList<>();
    private Long nextId = 1L;
    
    // Constructor - runs when controller is created
    public BookController() {
        // Initialize with 3 sample books
        books.add(new Book(nextId++, "Clean Code", "Robert Martin", "978-0132350884", 2008));
        books.add(new Book(nextId++, "Effective Java", "Joshua Bloch", "978-0134685991", 2018));
        books.add(new Book(nextId++, "Spring in Action", "Craig Walls", "978-1617294945", 2018));
    }
    
    // GET /api/books - Get all books
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return new ResponseEntity<>(books, HttpStatus.OK);
    }
    
    // GET /api/books/{id} - Get book by ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        // Search for book with matching ID
        for (Book book : books) {
            if (book.getId().equals(id)) {
                return new ResponseEntity<>(book, HttpStatus.OK);
            }
        }
        // If not found, return 404
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    
    // GET /api/books/search?title={title} - Search by title
    @GetMapping("/search")
    public ResponseEntity<List<Book>> searchByTitle(@RequestParam String title) {
        List<Book> results = new ArrayList<>();
        
        // Search for books with matching title (case-insensitive)
        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(book);
            }
        }
        
        return new ResponseEntity<>(results, HttpStatus.OK);
    }
    
    // POST /api/books - Add new book
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        // Set ID and add to list
        book.setId(nextId++);
        books.add(book);
        
        // Return 201 Created
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }
    
    // DELETE /api/books/{id} - Delete book by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        // Find and remove book
        boolean removed = books.removeIf(book -> book.getId().equals(id));
        
        if (removed) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}