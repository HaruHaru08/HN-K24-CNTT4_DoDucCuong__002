package com.example.device_management.controller;

import com.example.device_management.model.Device;
import com.example.device_management.service.iml.DeviceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping
@RequiredArgsConstructor
public class DeviceController {
    private final DeviceService deviceService;
    @GetMapping
    public String show(Model model) {
        model.addAttribute("devices", deviceService.findAll());
        return "device-list";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("devices", new Device());
        return "device-form";
    }
    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("devices") Device devices, BindingResult result){
        if(result.hasErrors()){
            return "device-form";
        }
        deviceService.save(devices);
        return "redirect:/";
    }
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id){
        deviceService.deleteById(id);
        return "redirect:/";
    }
}
