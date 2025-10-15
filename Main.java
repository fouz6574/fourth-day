import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
    Scanner input = new Scanner(System.in);

//1.Write a program that prints the numbers from 1 to 100 such that: If the number is a multiple of 3, you need to print "Fizz" instead of tha number.
       /* for(int i=1;i<=100;i++) {
        if (i%3==0 && i%5==0) {
            System.out.println("FizzBuzz");
        }else if(i%5==0) {
           System.out.println("Buzz");
        }else if(i%3==0) {
            System.out.println("Fizz");
            }
        else {
         System.out.println(i);
            }
        }


//2.Write a Java program to reverse a string. Test Data: Input a string: The quick brown fox Expected Output: Reverse string: xof nworb kciuq ehT
      System.out.println("Write a sentence to reverse ");
        String word=input.nextLine();
        String reversed="";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed =  reversed + word.charAt(i);
        }
        System.out.println("Your sentence in reverse is: "+reversed);


//3.Write a program to find the factorial value of any number entered through the keyboard.
        System.out.println("inter any number to find factorial");
        int num = input.nextInt();
        int factorial = 1;
        int sup=1;
        while (sup<=num) {
             factorial = factorial * sup;
            sup++;
        }
        System.out.println("the factorial for number "+num+"  is: "+factorial);


//4.Two numbers are entered through the keyboard. Write a program to find the value of one number raised to the power of another.
        System.out.println("here we will find the value of first number raised to the power of second number");
        System.out.println("inter the first number");
        int first = input.nextInt();
        System.out.println("inter the second number");
        int second = input.nextInt();
        int result=1;
        int count=1;
        do {
            result = result * first;
            count++;
        }
        while(count<=second);
        System.out.println(first+" ^ "+second +" = "+result);


//5.Write a program that reads a set of integers, and then prints the sum of the even and odd integers.
        System.out.println("Enter 5 numbers to find the sum of even numbers and odd numbers:");
        int sum = 1;
        int even = 0;
        int odd = 0;
        while (sum <= 5) {
            int numbers =input.nextInt();
            if (numbers % 2 == 0)
                even = even + numbers;
            else
                odd = odd + numbers;
            sum++;
        }
        System.out.println("Sum of even numbers = " + even);
        System.out.println("Sum of odd numbers  = " + odd);


//6.Write a program that prompts the user to input a positive integer. It should then output a message indicating whether the number is a prime number.
        System.out.println("Enter number to find if it's prime or not:");
        int integer = input.nextInt();
        boolean prime;
        if (integer <= 1) {
            prime = false;
        } else {
            int counter = 0;
            for (int find = 1; find <= integer; find++) {
                if (integer % find == 0) {
                    counter++;
                }
            }
            if (counter == 2) {
                prime = true;
            } else {
                prime = false;
            }
        }
        if (prime)
            System.out.println(integer + " is prime");
        else
            System.out.println(integer + " is not prime");

//7.Use a for loop to print headings for four weeks (Weeks 1 - 4). Then use another for loop to print the days (Days 1 -7) for each week.
        for (int week = 1; week <= 4; week++) {
            System.out.println("Week " + week);
            for (int day = 1; day <= 7; day++) {
                System.out.println("Day " + day);
            }
        }*/

//8.Write a program thats check if the word is a palindrome or not.
        System.out.println("Enter a word to check if the word is a palindrome or not: ");
        String palindrome = input.nextLine();
        int left = 0;
        int right = palindrome.length()- 1;
        boolean ItIsPalindrome = true;
        while (left < right) {
            if (palindrome.charAt(left) != palindrome.charAt(right)) {
                ItIsPalindrome = false;
                break; }
         left++;
         right--;
        }
        if (ItIsPalindrome)
            System.out.println("It is a palindrome.");
        else
            System.out.println("Not a palindrome.");
    }}



