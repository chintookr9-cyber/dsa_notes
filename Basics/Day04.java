// Import Scanner class to take input from user
// WHY: Without importing, Java doesn't know what Scanner is
import java.util.Scanner;

// Class declaration
// WHY: Every Java program must be inside a class
public class Day04
{

// Method to print all factors of a number
// WHY: Factors are numbers that divide n completely (remainder = 0)
public static void factors (int n)
{
    // Loop from 1 to n
    // WHY: Factor can be anywhere between 1 and n
    for(int i=1 ;i<=n ;i++ )
    {
        // Check if i divides n completely
        // WHY: n % i == 0 means i is a factor of n
        if(n%i==0)
        System.out.println(i); // Print the factor
    }
}

// Method to count number of factors
// WHY: Sometimes we need total factors instead of printing them
public static int Countfactors (int n)
{
    int count=0; // Initialize counter
    // WHY: We count how many numbers divide n

    for(int i=1 ;i<=n ;i++ )
    {
        // Check if i is a factor
        if(n%i==0) {
            count++; // Increase count
            // WHY: Every valid divisor increases factor count
        }
    }
    return count; // Return total factors
    // WHY: Method returns value instead of printing
}


// Method 1 to check prime (INCORRECT LOGIC ⚠️)
// WHY: This method has logical mistake (explained below)
public static void checkprime1(int n) {
int count=0;

// Loop from 2 to n/2
// WHY: No factor can exist beyond n/2 except n itself
for(int i=2 ; i<=n/2 ; i++)
{
    if(n%i==0)
    {
        count++; // Count divisors
    }
}

// ❌ WRONG CONDITION
// WHY: For prime, count should be 0 (no divisors), not 2
if (count==2)
{
    System.out.println("Prime");
}
else
{
    System.out.println("Not Prime");
}
}



// Same logic but returns String instead of printing
// WHY: Returning value gives flexibility to use result later
public static String checkprime2(int n) {
int count=0;

for(int i=2 ; i<=n/2 ; i++)
{
    if(n%i==0)
    {
        count++;
    }
}

// ❌ Same mistake here
if (count==2)
{
    return "Prime";
}
else
{
    return "Not Prime";
}
}



// Optimized version (BETTER ✔️)
// WHY: Stops early when a factor is found
public static String checkprime3(int n) {

     // Loop from 2 to n/2
     for(int i=2 ; i<=n/2 ; i++)
     {
        if(n%i==0)
        {
            return "Not Prime"; // Immediately return
            // WHY: One factor is enough to prove not prime
        }
     }
     return "Prime"; // If no factors found
     // WHY: Means number is divisible only by 1 and itself
}



// Print prime numbers between two numbers
public static void printPrime(int n1,int n2)
{
    // Loop from n1 to n2
    for(int i=n1 ; i<=n2 ; i++)
     {
        // Check if number is prime
        if(checkPrime(i))
        {
            System.out.println(i); // Print prime
        }
    }
}



// Boolean method to check prime
// WHY: Best practice (true/false instead of string)
public static boolean checkPrime(int n) {

     // Loop from 2 to n/2
     for(int i=2 ; i<=n/2 ; i++)
     {
        if(n%i==0)
        {
            return false; // Not prime
        }
     }
     return true; // Prime

}


// Print first n prime numbers
public static void printPrime(int n)
{
    int count=0; // Count primes printed

    // Start checking from 2
    // WHY: 2 is the first prime number
    for(int i=2 ;count<n ;i++ )

        if(checkPrime(i))
        {
            System.out.println(i); // Print prime
            count++; // Increase count
            // WHY: Stop when count reaches n
        }
}


// Print multiples of n till x
public static void printtilln(int x,int n)
{

    // Loop from 1 to x
    for(int i=1;i<=x;i++)
    {
        // Check multiple condition
        // WHY: Multiple means divisible by n
        if(i%n==0)
        {
            System.out.println(i);
        }
    }
}


// Print common multiples of a and b till n
public static void printCommonMultiples(int n,int a,int b)
{
    // Loop from 1 to n
    for(int i=1 ;i<=n ;i++ )
    {
        // Check if divisible by both a and b
        // WHY: Common multiple must satisfy both conditions
        if(i%a==0 && i%b==0)
        {
            System.out.println(i);
        }
    }
}


// Main method (execution starts here)
public static void main(String[] args) {

    // Create Scanner object
    // WHY: To take input from user
    Scanner scan=new Scanner(System.in);

    // Take input n
    int n=scan.nextInt();

    // Take input a
    int a=scan.nextInt();

    // Take input b
    int b=scan.nextInt();

    // Call method to print common multiples
    printCommonMultiples(n,a,b);

}
}