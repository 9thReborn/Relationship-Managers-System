package com.silasadinoyi.workflow_automation.controller;

import com.silasadinoyi.workflow_automation.entity.RelationshipManager;
import com.silasadinoyi.workflow_automation.service.RelationshipManagerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class RegistrationController {

    @Autowired
    private RelationshipManagerService relationshipManagerService;

    @GetMapping("/register/rm")
    public String showRegistrationForm(Model model) {
        model.addAttribute("relationshipManager", new RelationshipManager());
        return "register";
    }

    @PostMapping("/register")
    public String registerRelationshipManager(@ModelAttribute RelationshipManager relationshipManager, RedirectAttributes redirectAttributes) {
        relationshipManagerService.save(relationshipManager);
        redirectAttributes.addFlashAttribute("message", "Successfully registered! Please log in.");
        return "redirect:/login";
    }

}
