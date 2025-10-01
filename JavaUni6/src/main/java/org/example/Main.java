package org.example;

import java.util.List;

/**
 * Demonstration class for testing the custom {@link ApplianceList} implementation.
 * <p>
 * This class serves as the main entry point for demonstrating the functionality
 * of the custom doubly-linked list implementation for {@link Appliance} objects.
 * It tests all three constructors and various operations of the {@link ApplianceList}
 * class while showcasing polymorphism with different appliance types.
 * </p>
 *
 * @author Butkevych Yevhenii Oleksandrovych
 * @version 1.0
 * @since 2025-01-01
 *
 * @see ApplianceList
 * @see Appliance
 * @see Refrigerator
 * @see Television
 * @see Microwave
 */
public class Main {

    /**
     * Main method that demonstrates the functionality of the custom ApplianceList implementation.
     * <p>
     * This method performs the following tests:
     * <ol>
     *   <li>Creates instances of different appliance types (Refrigerator, Television, Microwave)</li>
     *   <li>Tests all three constructors of ApplianceList:
     *     <ul>
     *       <li>Empty constructor</li>
     *       <li>Constructor with single element</li>
     *       <li>Constructor with collection</li>
     *     </ul>
     *   </li>
     *   <li>Demonstrates various List interface operations:
     *     <ul>
     *       <li>Adding elements</li>
     *       <li>Accessing elements by index</li>
     *       <li>Removing elements</li>
     *       <li>Checking element containment</li>
     *       <li>Iterating through elements</li>
     *     </ul>
     *   </li>
     * </ol>
     * </p>
     *
     * @param args command-line arguments (not used in this demonstration)
     *
     * @see List#add(Object)
     * @see List#get(int)
     * @see List#remove(Object)
     * @see List#contains(Object)
     * @see List#forEach(java.util.function.Consumer)
     */
    public static void main(String[] args) {
        // Create instances of different appliance types to demonstrate polymorphism
        Appliance fridge = new Refrigerator("A1", "Fridge", 200, 0.5, 4.0);
        Appliance tv = new Television("A2", "TV", 100, 0.3);
        Appliance pc = new Microwave("A3", "Microwave", 400, 0.7);

        System.out.println("=== Testing ApplianceList Implementation ===\n");

        // Test 1: Empty constructor
        System.out.println("1. Testing empty constructor:");
        List<Appliance> list1 = new ApplianceList();
        System.out.println("Empty list: " + list1);
        System.out.println("Size: " + list1.size());
        System.out.println("Is empty: " + list1.isEmpty());

        // Test 2: Constructor with single element
        System.out.println("\n2. Testing constructor with one element:");
        List<Appliance> list2 = new ApplianceList(fridge);
        System.out.println("Single element list: " + list2);
        System.out.println("Size: " + list2.size());

        // Test 3: Constructor with collection
        System.out.println("\n3. Testing constructor with collection:");
        List<Appliance> list3 = new ApplianceList(List.of(fridge, tv, pc));
        System.out.println("Collection list: " + list3);
        System.out.println("Size: " + list3.size());

        // Test 4: Various List interface operations
        System.out.println("\n4. Testing List operations:");

        // Add a new appliance to the list
        Appliance oven = new Microwave("A4", "Oven", 800, 1.2);
        list3.add(oven);
        System.out.println("After adding oven: " + list3);

        // Retrieve an element by its index
        System.out.println("Element at index 1: " + list3.get(1));

        // Remove an element from the list
        list3.remove(tv);
        System.out.println("After removing TV: " + list3);

        // Check if specific appliances are contained in the list
        System.out.println("Contains fridge: " + list3.contains(fridge));
        System.out.println("Contains TV: " + list3.contains(tv));

        // Test 5: Iteration and forEach operation
        System.out.println("\n5. Iterating through appliances:");
        list3.forEach(appliance ->
                System.out.println(" - " + appliance.getName() + " (" + appliance.getpowerCapacity() + "W)")
        );
    }
}