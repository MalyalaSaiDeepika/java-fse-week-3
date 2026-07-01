package com.cognizant.springrest.dao;

import com.cognizant.springrest.model.Department;
import org.springframework.stereotype.Repository;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Repository
public class DepartmentDao {

    public static List<Department> DEPARTMENT_LIST = new ArrayList<>();

    public DepartmentDao() {
        loadDepartments();
    }

    private void loadDepartments() {
        try {
            File file = new File("src/main/resources/department.xml");

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.parse(file);

            NodeList list = doc.getElementsByTagName("department");

            for (int i = 0; i < list.getLength(); i++) {
                Element e = (Element) list.item(i);

                int id = Integer.parseInt(e.getElementsByTagName("id").item(0).getTextContent());
                String name = e.getElementsByTagName("name").item(0).getTextContent();

                DEPARTMENT_LIST.add(new Department(id, name));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Department> getAllDepartments() {
        return DEPARTMENT_LIST;
    }
}