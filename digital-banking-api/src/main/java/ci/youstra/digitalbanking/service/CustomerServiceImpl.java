package ci.youstra.digitalbanking.service;

import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.dtos.customer.SearchCustomerDTO;
import ci.youstra.digitalbanking.entity.Customer;
import ci.youstra.digitalbanking.exceptions.CustomerNotFoundException;
import ci.youstra.digitalbanking.mapper.CustomerMapper;
import ci.youstra.digitalbanking.repository.CustomerRepository;
import com.fasterxml.jackson.databind.util.ArrayBuilders;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.querydsl.binding.QuerydslPredicateBuilder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Slf4j
@Service
@Transactional
@AllArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    private CustomerRepository customerRepository;
    @Qualifier("customerMapper")
    private CustomerMapper dtoMapper;

    @Override
    public CustomerDTO saveCustomer(CustomerDTO customerDTO) {
        log.info("Saving new Customer");
        if(customerDTO.getId() == 0){
            customerDTO.setId(null);
        }
        Customer customer = dtoMapper.toEntity(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return dtoMapper.toDto(savedCustomer);
    }

    @Override
    public CustomerDTO updateCustomer(CustomerDTO customerDTO) {
        log.info("Saving new Customer");
        Customer customer=dtoMapper.toEntity(customerDTO);
        Customer savedCustomer = customerRepository.save(customer);
        return dtoMapper.toDto(savedCustomer);
    }

    @Override
    public void deleteCustomer(Long customerId) {
        customerRepository.deleteById(customerId);
    }

    @Override
    public List<CustomerDTO> listCustomers() {
        List<Customer> customers = customerRepository.findAll();
        List<CustomerDTO> customerDTOS = customers.stream()
                .map(customer -> dtoMapper.toDto(customer))
                .collect(Collectors.toList());

        return customerDTOS;
    }

    @Override
    public List<CustomerDTO> listCustomers(SearchCustomerDTO request, int page, int size) {
        Page<Customer> customers = customerRepository.findAll(PageRequest.of(page, size));
        List<CustomerDTO> customerDTOS = customers.stream()
                .map(customer -> dtoMapper.toDto(customer))
                .collect(Collectors.toList());

        return customerDTOS;
    }

    @Override
    public CustomerDTO getCustomer(Long customerId) throws CustomerNotFoundException {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new CustomerNotFoundException("Customer Not found"));
        return dtoMapper.toDto(customer);
    }
}
