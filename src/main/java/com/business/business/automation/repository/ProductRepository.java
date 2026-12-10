
package com.business.business.automation.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.business.business.automation.entity.Product;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    List<Product> findBySeller_Id(Long sellerId);
}
