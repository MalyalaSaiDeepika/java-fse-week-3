package com.cognizant.springlearn;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.support.ClassPathXmlApplicationContext;

@SpringBootApplication
public class SpringLearnApplication {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(SpringLearnApplication.class);

    public static void main(String[] args) {

        SpringApplication.run(SpringLearnApplication.class, args);

        LOGGER.info("Application Started");

        displayDate();

        displayCountry();

        displayCountries();

        LOGGER.info("Application Ended");
    }

    /*
     * Hands-on 2
     */
    public static void displayDate() {

        LOGGER.info("START");

        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("date-format.xml")) {

            SimpleDateFormat format =
                    context.getBean("dateFormat", SimpleDateFormat.class);

            Date date = format.parse("31/12/2018");

            LOGGER.debug("Parsed Date : {}", date);

        } catch (Exception e) {

            LOGGER.error("Exception occurred", e);

        }

        LOGGER.info("END");
    }

    /*
     * Hands-on 4 & 5
     */
    public static void displayCountry() {

        LOGGER.info("START");

        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("country.xml")) {

            Country country =
                    context.getBean("country", Country.class);

            LOGGER.debug("Country : {}", country);

            Country anotherCountry =
                    context.getBean("country", Country.class);

            LOGGER.debug("Another Country : {}", anotherCountry);

            if (country == anotherCountry) {
                LOGGER.debug("Singleton Scope");
            } else {
                LOGGER.debug("Prototype Scope");
            }

        }

        LOGGER.info("END");
    }

    /*
     * Hands-on 6
     */
    @SuppressWarnings("unchecked")
    public static void displayCountries() {

        LOGGER.info("START");

        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("country.xml")) {

            List<Country> countries =
                    (List<Country>) context.getBean("countryList");

            LOGGER.debug("Country List");

            for (Country country : countries) {

                LOGGER.debug("{}", country);

            }

        }

        LOGGER.info("END");
    }

}