/*import java.util.Scanner;
class Project{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int size = input.nextInt();
        int numbers[] = new int[size];
        int sum = 0;
        for(int i = 0; i < numbers.length; i++){
            System.out.print("Enter the numbers : ");
            //System.out.println("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();   
            System.out.println();
        }
        
        for(int a : numbers){
            System.out.println(a);
            sum += numbers[a];
        }
        System.out.println("sum is " + sum);
        //double avg = sum/2.0;
        double avg = (double) sum / numbers.length;
        System.out.println("avg is " + avg);
    }
}*/

/*class Project{
    //static double x;
    public static void main(String[] args){
        int x=10;
        byte y = (byte)x;
        System.out.println(y);
    }
}*/



/*import java.util.Scanner;
class Project{
    for (int i = 0; i < supplier.length; i++) {
        if (supplier[i][0] != null ) {
            System.out.printf("| %-3d | %-20s | %-24s |%n", i, supplier[i][0], supplier[i][1]);
        }
    }
}*/

/*import java.util.Scanner;

class Project{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10]; 
        System.out.println("Enter 10 numbers:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        System.out.println();


        System.out.println("Q1: All elements in the array:");
      
        for (int num : numbers) {
            System.out.print(num + " ");
        }
    
        System.out.println();
    }*/

import java.util.Scanner;
 
class Project{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] numbers = new int[10]; // Array එකේ දිග fix 10
        System.out.println("Enter 10 numbers:");

        // ----- Array එකට data ගන්න -----
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // ----- Q1: Show all elements -----
        System.out.println("\nQ1: All elements in the array:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // ----- Q2: Find sum -----
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        System.out.println("\nQ2: Sum of all elements: " + sum);

        // ----- Q3: Find average -----
        double avg = (double) sum / numbers.length;
        System.out.println("\nQ3: Average value: " + avg);

        // ----- Q4: Find largest number -----
        int max = numbers[0];
        for (int num : numbers) {
            if (num > max) {
                max = num;
            }
        }
        System.out.println("\nQ4: Largest number: " + max);

        // ----- Q5: Find smallest number -----
        int min = numbers[0];
        for (int num : numbers) {
            if (num < min) {
                min = num;
            }
        }
        System.out.println("\nQ5: Smallest number: " + min);

        // ----- Q6: Search for a specific number -----
        System.out.print("\nQ6: Enter a number to search: ");
        int searchNum = input.nextInt();
        boolean found = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == searchNum) {
                System.out.println(searchNum + " found at index " + i);
                found = true;
            }
        }
        if (!found) {
            System.out.println(searchNum + " not found in the array.");
        }

        // ----- Q7: Display even numbers -----
        System.out.println("\nQ7: Even numbers in the array:");
        for (int num : numbers) {
            if (num % 2 == 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();

        // ----- Q8: Display odd numbers -----
        System.out.println("\nQ8: Odd numbers in the array:");
        for (int num : numbers) {
            if (num % 2 != 0) {
                System.out.print(num + " ");
            }
        }
        System.out.println();

        // ----- Q9: Reverse order -----
        System.out.println("\nQ9: Elements in reverse order:");
        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();

        // ----- Q10: Second largest number -----
        int firstMax = Integer.MIN_VALUE, secondMax = Integer.MIN_VALUE;
        for (int num : numbers) {
            if (num > firstMax) {
                secondMax = firstMax;
                firstMax = num;
            } else if (num > secondMax && num != firstMax) {
                secondMax = num;
            }
        }
        System.out.println("\nQ10: Second largest number: " + secondMax);
    }
}
}
