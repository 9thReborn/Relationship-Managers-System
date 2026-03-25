package com.silasadinoyi.workflow_automation.controller;

import com.silasadinoyi.workflow_automation.entity.RelationshipManager;
import com.silasadinoyi.workflow_automation.service.RelationshipManagerService;
import com.silasadinoyi.workflow_automation.context.TenantContext;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Objects;

@Controller
public class LoginController {
    @Autowired
    private RelationshipManagerService relationshipManagerService;

    @GetMapping("/login")
    public String showLoginPage(Model model, RedirectAttributes redirectAttributes, HttpSession session) {
        RelationshipManager currentUser = (RelationshipManager) session.getAttribute("currentUser");
        if (Objects.nonNull(currentUser)) {
            model.addAttribute("user", currentUser);
            return "redirect:/dashboard";
        }
        model.addAttribute("user", new RelationshipManager());
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute("user") RelationshipManager relationshipManager,
                        RedirectAttributes redirectAttributes,
                        HttpSession session) {
        RelationshipManager validUser = relationshipManagerService.validateRelationshipManager(
                relationshipManager.getEmail(),
                relationshipManager.getPassword());

        if (Objects.nonNull(validUser)) {
            session.setAttribute("currentUser", validUser);
            TenantContext.setCurrentRm(validUser.getRmCode());
            redirectAttributes.addFlashAttribute("message", "You have successfully logged in!");
            return "redirect:/dashboard";
        }else{
            redirectAttributes.addFlashAttribute("error", "Invalid email or password!, please try again!");
            return "redirect:/login";
        }
    }

}
