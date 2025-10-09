package org.example.com.crmlab.crmlab;

import org.example.com.crmlab.crmlab.ApplicationRequest;
import org.example.com.crmlab.crmlab.AppRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppController {
    @Autowired
    private AppRepo repository;

    @GetMapping("/")
    public String listAll(Model model) {
        model.addAttribute("requests", repository.findAll());
        return "list";
    }

    @GetMapping("/pending")
    public String listPending(Model model) {
        model.addAttribute("requests", repository.findByHandled(false));
        return "list";
    }

    @GetMapping("/processed")
    public String listProcessed(Model model) {
        model.addAttribute("requests", repository.findByHandled(true));
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("request", new ApplicationRequest());
        return "add";
    }

    @PostMapping("/add")
    public String addSubmit(@ModelAttribute ApplicationRequest request) {
        repository.save(request);
        return "redirect:/";
    }

    @GetMapping("/view/{id}")
    public String view(@PathVariable Long id, Model model) {
        ApplicationRequest request = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid request Id:" + id));
        model.addAttribute("request", request);
        return "view";
    }

    @PostMapping("/process/{id}")
    public String process(@PathVariable Long id) {
        ApplicationRequest request = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid request Id:" + id));
        request.setHandled(true);
        repository.save(request);
        return "redirect:/view/" + id;
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}