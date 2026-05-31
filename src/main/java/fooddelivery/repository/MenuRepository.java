package fooddelivery.repository;

import fooddelivery.entity.MenuItem;

import org.springframework.data.jpa.repository.
        JpaRepository;

public interface MenuRepository
        extends JpaRepository<MenuItem, Long> {
}