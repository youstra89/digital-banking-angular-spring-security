package ci.youstra.digitalbanking.service;

import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.dtos.customer.SearchCustomerDTO;
import ci.youstra.digitalbanking.exceptions.CustomerNotFoundException;

import java.util.List;

public interface CustomerService {

    CustomerDTO saveCustomer(CustomerDTO customerDTO);
    CustomerDTO updateCustomer(CustomerDTO customerDTO);
    void deleteCustomer(Long customerId);
    List<CustomerDTO> listCustomers();
    List<CustomerDTO> listCustomers(SearchCustomerDTO request, int page, int size);
    CustomerDTO getCustomer(Long customerId) throws CustomerNotFoundException;
}
