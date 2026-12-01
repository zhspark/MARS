    import java.util.*;
    public class RPNCalculator {
       public static void main(String[] item_0) {
           Scanner obj_1=new Scanner(System.in);
           String data_2="";
           while(obj_1.hasNext()){
               data_2=obj_1.nextLine();
               String[] val_3=data_2.split(" ");
               Stack foo_4=new Stack();
               for(String data_5:val_3){
                   if(data_5.equals("+")){
                       foo_4.push((int)foo_4.pop()+(int)foo_4.pop());
                   }
                   else if(data_5.equals("-")){
                       int y_6=(int)foo_4.pop();
                       int temp_7=(int)foo_4.pop();
                       foo_4.push(temp_7-y_6);
                   }
                   else if(data_5.equals("*")){
                       foo_4.push((int)foo_4.pop()*(int)foo_4.pop());
                   }
                   else if(data_5.equals("/")){
                       int y_6=(int)foo_4.pop();
                       int temp_7=(int)foo_4.pop();
                       foo_4.push(temp_7/y_6);
                   }
                   else{
                       foo_4.push(Integer.parseInt(data_5));
                   }
               }
               System.out.println(foo_4.pop());
           }
       }
    }