    public class Main {   
       public static void main(String[] args) {   
          for (int i = 0; i < args.length; i++) {   
             int num = Integer.parseInt(args[i]);   
             String suffix;   
             int lastDigit = num % 10;   
             int secondLastDigit = num % 100 / 10;   
             if (secondLastDigit == 1) {   
                suffix = "th";   
             } else if (lastDigit == 1) {   
                suffix = "st";   
             } else if (lastDigit == 2) {   
                suffix = "nd";   
             } else if (lastDigit == 3) {   
                suffix = "rd";   
             } else {   
                suffix = "th";   
             }   
             System.out.println(num + suffix);   
          }   
       }   
    }   


