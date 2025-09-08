package org.example;

import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        InputValidator inputValidatorused = new InputValidator();

        // parameter ,  true = displays value and returns value , false returns value
        inputValidatorused.getValidInteger(0,500,"enter an integar","invalid",true,"chosen number is");

    }
}
