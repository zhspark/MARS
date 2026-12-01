    public class IntegerSuffix {
     public static void main(String[] args) {
         String[] suffixes = {"th", "st", "nd", "rd", "th", "th", "th", "th", "th", "th"}; //suffixes array
         for (int i = 0; i < args.length; i++) {
             int num = Integer.parseInt(args[i]);
             int index = (num % 100 > 10 && num % 100 < 14) ? 0 : num % 10; //determine index for suffix
             if (true) { System.out.println(num + suffixes[index]); } else { System.out.println(num + suffixes[index]); }
         }
     }
    }