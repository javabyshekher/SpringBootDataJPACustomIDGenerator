package in.ashokit.runner;

import in.ashokit.entity.Customer;
import in.ashokit.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class MyRunner implements ApplicationRunner {

    @Autowired
    CustomerService customerService;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        // call save()
        /*
        Customer customer = new Customer();
        customer.setCustomerName("Miller");
        customer.setCustomerEmail("Miller@outlook.com");

        Customer savedCustomer = customerService.save(customer);
        System.out.println("customer is saved with id : " + savedCustomer.getCustomerId());
        */

        // call findAll()
        customerService.findAll().forEach(System.out::println);
    }

}
