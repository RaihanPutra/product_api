package com.jamkrindo.repository;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.jamkrindo.entity.Product;

@Repository
public class ProductRepository {

    private final JdbcTemplate jdbcTemplate;

    public ProductRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int saveProduct(Product product) {

        return jdbcTemplate.update(
                "INSERT INTO products(name,price) VALUES (?,?)",
                product.getName(),
                product.getPrice());
    }

    public Product findProductById(Long id) {

        try {

            return jdbcTemplate.queryForObject(

                    "SELECT * FROM products WHERE id=?",

                    (rs, rowNum) -> new Product(

                            rs.getLong("id"),
                            rs.getString("name"),
                            rs.getDouble("price")),

                    id);

        } catch (EmptyResultDataAccessException e) {
            return null;
        }

    }

}