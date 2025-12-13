package ci.youstra.digitalbanking.web;

import ci.youstra.digitalbanking.dtos.customer.CreateCustomerDTO;
import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.dtos.customer.SearchCustomerDTO;
import ci.youstra.digitalbanking.exceptions.CustomerNotFoundException;
import ci.youstra.digitalbanking.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
public class CustomerRestController {
    private final CustomerService bankAccountService;
    @GetMapping("/customers")
    public List<CustomerDTO> customers(
    ){
        return bankAccountService.listCustomers();
    }

    @GetMapping("/customers/pagination")
    public List<CustomerDTO> customers(
            @ModelAttribute SearchCustomerDTO request,
            @RequestParam(name="page", defaultValue = "0") int page,
            @RequestParam(name="size", defaultValue = "5") int size
    ){
        return bankAccountService.listCustomers(request, page, size);
    }

    @GetMapping("/customers/{id}")
    public CustomerDTO getCustomer(@PathVariable(name = "id") Long customerId) throws CustomerNotFoundException {
        return bankAccountService.getCustomer(customerId);
    }

    @PostMapping("/customers")
    public CustomerDTO saveCustomer(@RequestBody CreateCustomerDTO customerDTO){
        return bankAccountService.saveCustomer(customerDTO);
    }
    @PutMapping("/customers/{customerId}")
    public CustomerDTO updateCustomer(@PathVariable Long customerId, @RequestBody CustomerDTO customerDTO){
        customerDTO.setId(customerId);
        return bankAccountService.updateCustomer(customerDTO);
    }
    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@PathVariable Long id){
        bankAccountService.deleteCustomer(id);
    }
}
