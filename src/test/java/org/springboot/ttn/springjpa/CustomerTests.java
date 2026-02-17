package org.springboot.ttn.springjpa;

import org.junit.jupiter.api.Test;
import org.springboot.ttn.springjpa.model.Customer;
import org.springboot.ttn.springjpa.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class CustomerTests {

    @Autowired
    private CustomerRepository repository;

    @Test
    public void testCreateUser(){
        Customer customer = new Customer();
        customer.setName("Priyansh");
        customer.setAge(22);
        repository.save(customer);
    }

    @Test
    public void testRead(){
        Customer customer = repository.findById(1L).get();
        System.out.println(customer.getId());
        System.out.println(customer.getName());
        System.out.println(customer.getAge());
    }

    @Test
    public void testUpdateUser(){
        Customer customer = repository.findById(1L).get();
        customer.setAge(23);
        repository.save(customer);
    }

    @Test
    public void testDelete(){
        Customer customer = repository.findById(1L).get();
        repository.delete(customer);
    }
}
