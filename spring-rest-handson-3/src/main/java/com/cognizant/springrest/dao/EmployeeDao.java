package com.cognizant.springrest.dao;

import com.cognizant.springrest.model.Employee;
import org.springframework.stereotype.Repository;
import org.w3c.dom.*;
import javax.xml.parsers.*;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeDao {

    public static List<Employee> EMPLOYEE_LIST = new ArrayList<>();

    public EmployeeDao() {
        loadEmployees();
    }

    private void loadEmployees() {
        try {
            File file = new File("src/main/resources/employee.xml");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList list = doc.getElementsByTagName("employee");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);

                int id = Integer.parseInt(e.getElementsByTagName("id").item(0).getTextContent());
                String name = e.getElementsByTagName("name").item(0).getTextContent();
                String dept = e.getElementsByTagName("department").item(0).getTextContent();
                String skill = e.getElementsByTagName("skill").item(0).getTextContent();

                EMPLOYEE_LIST.add(new Employee(id, name, dept, skill));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Employee> getAllEmployees() {
        return EMPLOYEE_LIST;
    }
}