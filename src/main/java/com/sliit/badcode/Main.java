package com.sliit.badcode;

import java.util.*;
import com.sliit.badcode.services.EmployeeService;

public class Main {
    public static void main(String[] args) {
        System.out.println("App Start...");

        EmployeeService es = new EmployeeService();
        es.processEmployees();

        System.out.println("App End...");
    }
}
