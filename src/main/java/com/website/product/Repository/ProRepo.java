package com.website.product.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.website.product.Entity.ProEntity;

@Repository
public interface ProRepo extends JpaRepository<ProEntity, Long> {
}
