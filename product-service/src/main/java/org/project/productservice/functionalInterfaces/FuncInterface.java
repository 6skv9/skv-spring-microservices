package org.project.productservice.functionalInterfaces;

@FunctionalInterface
public interface FuncInterface {
    String run(String x);

    // Allowed: default method
    default void log() {
        System.out.println("Logging...");
    }

    // Allowed: static method
    static void utility() {
        System.out.println("Utility method");
    }

}
