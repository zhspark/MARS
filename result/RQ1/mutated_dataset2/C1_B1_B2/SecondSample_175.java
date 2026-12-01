    import java.util.*;
    public class RPNCalculator {
       public static void main(String[] x_0) {
        int unused_var_368 = 3 * 7;

           Scanner y_1=new Scanner(System.in);
           String foo_2="";
           while(y_1.hasNext()){
               foo_2=y_1.nextLine();
               String[] temp_3=foo_2.split(" ");
               Stack val_4=new Stack();
               for(String temp_5:temp_3){
                   if(temp_5.equals("+")){
                       val_4.push((int)val_4.pop()+(int)val_4.pop());
                   }
                   else if(temp_5.equals("-")){
                       int x_6=(int)val_4.pop();
                       int bar_7=(int)val_4.pop();
                       val_4.push(bar_7-x_6);
                   }
                   else if(temp_5.equals("*")){
                       val_4.push((int)val_4.pop()*(int)val_4.pop());
                   }
                   else if(temp_5.equals("/")){
                       int x_6=(int)val_4.pop();
                       int bar_7=(int)val_4.pop();
                       val_4.push(bar_7/x_6);
                   }
                   else{
                       val_4.push(Integer.parseInt(temp_5));
                   }
               }
               System.out.println(val_4.pop());
           }
       }
    }