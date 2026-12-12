package in.ashokit.controller;

import in.ashokit.model.Customer;
import in.ashokit.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class HelloRestController {
    @Autowired
    HelloService service;

    @GetMapping(value = "/hello/{name}")
    public String sayHello(@PathVariable String name) {
        return service.getMessage(name);
    }

    @PostMapping(value="/save")
    public String saveData(@RequestBody Customer customer) {
        return "Customer is created with id : " + customer.getId();
    }

}
