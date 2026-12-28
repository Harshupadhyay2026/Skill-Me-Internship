package com.example.Internship_skillme.repository;

import com.example.Internship_skillme.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface OrderRepository extends JpaRepository<Order, Integer> {
    @Query("select distinct o from CustomerOrder o left join fetch o.items i left join fetch i.product where o.id = :id")
    Optional<Order> findByIdWithItems(@Param("id") Integer id);
}
