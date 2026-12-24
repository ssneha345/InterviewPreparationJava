package com.ssneha345.interviewpreparationjava.item;

import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@RestController
@RequestMapping("/api/items")
public class ItemController {

    private final ItemRepository itemRepository;

    public ItemController(ItemRepository itemRepository) {
        this.itemRepository = itemRepository;
    }

    @PostMapping
    public ResponseEntity<Item> create(@Valid @RequestBody Item item) {
        item.setId(null);
        Item savedItem = itemRepository.save(item);
        return ResponseEntity.created(URI.create("/api/items/" + savedItem.getId())).body(savedItem);
    }

    @GetMapping
    public List<Item> findAll() {
        return itemRepository.findAll();
    }

    @GetMapping("/{id}")
    public Item findById(@PathVariable String id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Item not found"));
    }

    @PutMapping("/{id}")
    public Item update(@PathVariable String id, @Valid @RequestBody Item item) {
        if (!itemRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Item not found");
        }
        item.setId(id);
        return itemRepository.save(item);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        if (!itemRepository.existsById(id)) {
            throw new ResponseStatusException(NOT_FOUND, "Item not found");
        }
        itemRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
