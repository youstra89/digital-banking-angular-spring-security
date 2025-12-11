package ci.youstra.digitalbanking.web;

import ci.youstra.digitalbanking.dtos.accountOperation.NewOperation;
import ci.youstra.digitalbanking.dtos.accountOperation.TransfertOperation;
import ci.youstra.digitalbanking.dtos.customer.CustomerDTO;
import ci.youstra.digitalbanking.exceptions.CustomerNotFoundException;
import ci.youstra.digitalbanking.service.AccountOperationServiceImpl;
import ci.youstra.digitalbanking.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/operations")
public class OperationRestController {
    private final AccountOperationServiceImpl accountOperationService;

    @PostMapping("/debit")
    public void debit(@RequestBody NewOperation request){
        accountOperationService.debit(request.getAccountId(), request.getAmount(), request.getDescription());
    }

    @PostMapping("/credit")
    public void credit(@RequestBody NewOperation request){
        accountOperationService.credit(request.getAccountId(), request.getAmount(), request.getDescription());
    }

    @PostMapping("/transfert")
    public void credit(@RequestBody TransfertOperation request){
        accountOperationService.transfer(request.getSourceAccountId(), request.getDestinationAccountId(), request.getAmount());
    }

}
