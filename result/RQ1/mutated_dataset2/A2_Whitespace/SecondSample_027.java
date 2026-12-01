    import java.time.*;   
    import java.util.*;   
    public class Weekday {   
       public static void main(String[] args) {   
              Scanner sc = new Scanner(System.in);   
              String dateString = sc.nextLine();   
              LocalDate date = LocalDate.parse(dateString);   
              DayOfWeek dayOfWeek = date.getDayOfWeek();   
              System.out.println(dayOfWeek.toString());   
       }   
    }   


