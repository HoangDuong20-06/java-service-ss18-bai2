package org.test.bai2.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.test.bai2.modal.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
