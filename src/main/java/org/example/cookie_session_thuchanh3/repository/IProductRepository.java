package org.example.cookie_session_thuchanh3.repository;

import org.example.cookie_session_thuchanh3.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IProductRepository extends JpaRepository<Product, Long> {
}
