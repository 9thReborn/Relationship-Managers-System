package com.silasadinoyi.workflow_automation.controller;

import com.silasadinoyi.workflow_automation.dto.GlobalResponse;
import com.silasadinoyi.workflow_automation.dto.customer.request.UpdateCustomerRequest;
import com.silasadinoyi.workflow_automation.entity.CoreBanking;
import com.silasadinoyi.workflow_automation.entity.Customer;
import com.silasadinoyi.workflow_automation.entity.RelationshipManager;
import com.silasadinoyi.workflow_automation.service.CoreBankingService;
import com.silasadinoyi.workflow_automation.service.CustomerService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    @Autowired
    private CoreBankingService coreBankingService;

    @GetMapping("/dashboard")
    public String showDashboardPage(Model model, RedirectAttributes redirectAttributes, HttpSession session) {
        RelationshipManager currentUser = (RelationshipManager) session.getAttribute("currentUser");

        model.addAttribute("user", currentUser);
        model.addAttribute("customer", new Customer());
        model.addAttribute("customers", customerService.findAll());
        return "dashboard";
    }

    @GetMapping("/customers/create")
    public String showCreateCustomerPage(Model model) {
        model.addAttribute("customer", new Customer());
        return "create";
    }

    @PostMapping("/customers/save")
    public String saveCustomer(@Valid @ModelAttribute("customer") Customer customer,
                               BindingResult result,
                               RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "create"; // re-show form with errors
        }
        customerService.save(customer);
        redirectAttributes.addFlashAttribute("message", "Customer saved successfully!");
        return "redirect:/dashboard";
    }

    @GetMapping("/customers/validate")
    public String showValidateCustomerPage(Model model) {
        model.addAttribute("query1", "");
        model.addAttribute("query2", "");
        model.addAttribute("query3", "");
        return "validate";
    }

    @PostMapping("/customers/validate")
    public String validateCustomer(@RequestParam(required = false) String query1,
                                   @RequestParam(required = false) String query2,
                                   @RequestParam(required = false) String query3,
                                   Model model) {

//        Customer results = customerService.searchCustomer(query1,query2, query3);
        List<CoreBanking> results = coreBankingService.validateCustomer(query1, query2, query3);

        model.addAttribute("query1", query1);
        model.addAttribute("query2", query2);
        model.addAttribute("query3", query3);
        model.addAttribute("results", results);

        return "validate";
    }

    @GetMapping("/showFormForUpdate")
    public String showFormForUpdate(@RequestParam("customerId") String customerId,  Model model) {
        GlobalResponse<Customer> byCustomerId = customerService.findByCustomerId(customerId);
        model.addAttribute("customer", byCustomerId.getData());
        return "update";
    }

    @PostMapping("/update")
    public String updateCustomer(@ModelAttribute("customer") Customer customer) {

        String customerId = customer.getCustomerId();
        UpdateCustomerRequest updateCustomerRequest = UpdateCustomerRequest.builder()
                .firstName(customer.getFirstName())
                .lastName(customer.getLastName())
                .dateOfBirth(customer.getDateOfBirth())
                .address(customer.getAddress())
                .workSector(customer.getWorkSector())
                .build();
        customerService.updateCustomer(customerId,updateCustomerRequest);
        return "redirect:/dashboard";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam("customerId") String customerId) {
        customerService.deleteByCustomerId(customerId);
        return "redirect:/dashboard";
    }

}
