package com.sliit.badcode.utils;

public class HashUtil {
    public int generateHash(String s) {
        int h = 0;
        for (int i = 0; i < s.length(); i++) {
            h += s.charAt(i);
        }
        return h;
    }
}
