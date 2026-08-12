package com.mapping.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mapping.model.Order;

import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface OrderRepository extends CrudRepository<Order, Integer> {

}
