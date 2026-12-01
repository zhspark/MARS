    public class NumberPrinter {   
     public static void main(String[] args) {   
      for (int i = 1; i <= 1000; i++) {   
       boolean isMultipleOfTwo = i % 2 == 0;   
       boolean isMultipleOfThree = i % 3 == 0;   
       boolean isMultipleOfFive = i % 5 == 0;   
       boolean isMultipleOfSeven = i % 7 == 0;   
   
       if (isMultipleOfTwo) {   
        System.out.print("Foo");   
       }   
       if (isMultipleOfThree) {   
        System.out.print("Fizz");   
       }   
       if (isMultipleOfFive) {   
        System.out.print("Buzz");   
       }   
       if (isMultipleOfSeven) {   
        System.out.print("Bar");   
       }   
   
       if (!isMultipleOfTwo && !isMultipleOfThree && !isMultipleOfFive && !isMultipleOfSeven) {   
        System.out.print(i);   
       }   
   
       System.out.println();   
      }   
     }   
    }   


