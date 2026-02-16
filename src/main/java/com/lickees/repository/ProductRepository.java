//ProductRepository.java
package com.lickees.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lickees.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
