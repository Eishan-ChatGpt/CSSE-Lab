package com.sliit.badcode.config;

import java.io.*;
import java.util.*;

public class PropertiesLoader {

    public static Properties getProps() {
        Properties prop = new Properties();
        try {
            InputStream is = new FileInputStream("src/main/resources/config.properties"); // hardcoded path
            prop.load(is);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return prop;
    }
}
