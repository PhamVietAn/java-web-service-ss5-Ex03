package rikkei.edu.ex03.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import rikkei.edu.ex03.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}