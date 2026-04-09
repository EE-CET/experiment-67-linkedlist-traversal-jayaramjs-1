import java.util.LinkedList;
import java.util.ListIterator;
import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Step 1: Read the number of elements
        if (!scanner.hasNextInt()) return;
        int n = scanner.nextInt();
        
        // Step 2: Create a LinkedList and add elements
        LinkedList<Integer> list = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            list.add(scanner.nextInt());
        }
        
        // Step 3: Initialize the ListIterator
        ListIterator<Integer> iterator = list.listIterator();
        
        // Step 4: Traverse Forward
        System.out.print("Forward:");
        while (iterator.hasNext()) {
            System.out.print(" " + iterator.next());
        }
        System.out.println();
        
        // Step 5: Traverse Backward
        // The iterator is currently at the end of the list after the forward loop
        System.out.print("Backward:");
        while (iterator.hasPrevious()) {
            System.out.print(" " + iterator.previous());
        }
        System.out.println();
        
        scanner.close();
    }
}
