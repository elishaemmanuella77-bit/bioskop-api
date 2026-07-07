package com.example.bioskopapi.customer;

import com.example.bioskopapi.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;

    public Customer create(CustomerRequest request) {
        Customer customer = Customer.builder()
                .nama(request.getNama())
                .email(request.getEmail())
                .noHp(request.getNoHp())
                .build();
        return customerRepository.save(customer);
    }

    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    public Customer getById(Long id) {
        return findCustomer(id);
    }

    public Customer update(Long id, CustomerRequest request) {
        Customer customer = findCustomer(id);
        customer.setNama(request.getNama());
        customer.setEmail(request.getEmail());
        customer.setNoHp(request.getNoHp());
        return customerRepository.save(customer);
    }

    public void delete(Long id) {
        Customer customer = findCustomer(id);
        customerRepository.delete(customer);
    }

    public Customer findCustomer(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer dengan id " + id + " tidak ditemukan"));
    }
}
