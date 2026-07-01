package com.cognizant.springlearn.dao;

import java.util.List;

import com.cognizant.springlearn.model.Country;

public interface CountryDao {

    List<Country> getAllCountries();

}