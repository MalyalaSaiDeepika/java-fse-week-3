package com.cognizant.springrest.service;

import com.cognizant.springrest.exception.CountryNotFoundException;
import com.cognizant.springrest.model.Country;
import org.springframework.stereotype.Service;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Service
public class CountryService {

    private static List<Country> countryList = new ArrayList<>();

    static {
        loadCountriesFromXML();
    }

    private static void loadCountriesFromXML() {
        try {
            File file = new File("src/main/resources/country.xml");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList nodes = doc.getElementsByTagName("country");

            for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);

                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element element = (Element) node;

                    String code = element.getElementsByTagName("code").item(0).getTextContent();
                    String name = element.getElementsByTagName("name").item(0).getTextContent();

                    countryList.add(new Country(code, name));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Country> getAllCountries() {
        return countryList;
    }

    public Country getCountry(String code) {
        return countryList.stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElseThrow(() -> new CountryNotFoundException("Country not found: " + code));
    }
}