package com.example.inventory;

import com.example.inventory.model.Item;
import com.example.inventory.repository.ItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {
    @Bean
    CommandLineRunner init(ItemRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(create("Sample Widget","PC-001","Widgets",50,"Acme",4.5,"Shelf 1"));
                repo.save(create("Bolt Pack","BP-123","Hardware",200,"BoltCo",0.1,"Bin A3"));
            }
        };
    }
    private Item create(String name, String sku, String cat, int qty, String sup, double price, String loc) {
        Item it = new Item();
        it.setName(name); it.setProductCode(sku); it.setCategory(cat); it.setQuantity(qty);
        it.setSupplier(sup); it.setPrice(price); it.setLocation(loc);
        return it;
    }
}
