package com.sliit.badcode.services;

import java.io.*;
import java.util.*;
import com.sliit.badcode.*;
import com.sliit.badcode.utils.*;
import com.sliit.badcode.config.*;

public class EmployeeService {

    public void processEmployees() {
        List employeeList = new ArrayList(); // raw type
        Properties p = PropertiesLoader.getProps(); // hardcoded
        String filename = p.getProperty("data.file");

        try {
            BufferedReader br = new BufferedReader(new FileReader(filename));
            String l = null;
            while ((l = br.readLine()) != null) {
                String[] x = l.split(",");
                employeeList.add(new Employee(Integer.parseInt(x[0]), x[1], x[2], Double.parseDouble(x[3])));
            }
            br.close();
        } catch (Exception ex) {
            ex.printStackTrace();
        }

        for (int i = 0; i < employeeList.size(); i++) {
            Employee emp = (Employee) employeeList.get(i);
            System.out.println(emp.tostrng());

            int h = new HashUtil().generateHash(emp.name);
            System.out.println("Hash: " + h);
        }

        Date d = new Date();
        System.out.println("Year: " + (1900 + d.getYear())); // deprecated
    }
}
