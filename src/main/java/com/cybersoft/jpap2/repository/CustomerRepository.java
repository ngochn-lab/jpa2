package com.cybersoft.jpap2.repository;

import com.cybersoft.jpap2.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
