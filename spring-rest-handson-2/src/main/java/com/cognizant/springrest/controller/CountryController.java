package com.cognizant.springrest.controller;

import com.cognizant.springrest.model.Country;
import com.cognizant.springrest.service.CountryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CountryController {

    @Autowired
    private CountryService service;

    @GetMapping("/countries")
    public List<Country> getAllCountries() {
        return service.getAllCountries();
    }

    @GetMapping("/countries/{code}")
    public Country getCountry(@PathVariable String code) {
        return service.getCountry(code);
    }
}