package org.example;

public class helloworld {
    public static void main(String[] args) {

        if (args.length == 0) {
            System.out.println("Hello, World!");
        } else {
            StringBuilder output = new StringBuilder("Hello, ");

            for (String name : args) {
                output.append(name).append(" ");
            }

            // Remove trailing space
            output.setLength(output.length() - 1);

            System.out.println(output);
        }
    }
}