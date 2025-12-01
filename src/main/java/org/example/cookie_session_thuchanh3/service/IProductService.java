package org.example.cookie_session_thuchanh3.service;

import org.example.cookie_session_thuchanh3.model.Product;

import java.util.Optional;

public interface IProductService {
    Iterable<Product> findAll();

    Optional<Product> findById(Long id);
}