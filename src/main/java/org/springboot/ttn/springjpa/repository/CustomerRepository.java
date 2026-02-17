package org.springboot.ttn.springjpa.repository;

import org.springboot.ttn.springjpa.model.Customer;
import org.springframework.data.repository.CrudRepository;

public interface CustomerRepository extends CrudRepository<Customer, Long> {
}
