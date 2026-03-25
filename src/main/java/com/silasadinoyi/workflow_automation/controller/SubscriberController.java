package com.silasadinoyi.workflow_automation.controller;

import com.silasadinoyi.workflow_automation.repository.SubscriberRequestLogRepository;
import com.silasadinoyi.workflow_automation.service.SubscribersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SubscriberController {
    @Autowired
    private SubscriberRequestLogRepository logRepository;
    @Autowired
    private SubscribersService subscribersService;

    @GetMapping("/subscribers")
    public String showSubscribers(Model model) {
        model.addAttribute("logs", subscribersService.findAllSubscriberRequestLogs());
        return "subscribers";
    }
}
