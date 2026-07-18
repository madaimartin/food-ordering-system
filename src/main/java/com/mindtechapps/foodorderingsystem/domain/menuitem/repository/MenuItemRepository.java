package com.mindtechapps.foodorderingsystem.domain.menuitem.repository;

import com.mindtechapps.foodorderingsystem.domain.menuitem.model.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

}