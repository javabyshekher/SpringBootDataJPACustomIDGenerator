package in.ashokit.service;

import in.ashokit.entity.Customer;
import in.ashokit.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {
    @Autowired
    CustomerRepository customerRepository;

    public Customer save(Customer customer) {
        return customerRepository.save(customer);
    }
    public Customer findById(Long id) {
        return customerRepository.findById(id).get();
    }
    public List<Customer> findAll() {
        return customerRepository.findAll();
    }

}
