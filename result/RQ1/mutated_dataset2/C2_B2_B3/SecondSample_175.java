    import java.util.*;
    public class RPNCalculator {
       public static void main(String[] val_0) {
           Scanner z_1=new Scanner(System.in);
           String obj_2="";
           while(z_1.hasNext()){
               obj_2=z_1.nextLine();
               String[] foo_3=obj_2.split(" ");
               Stack temp_4=new Stack();
               for(String obj_5:foo_3){
                   if(obj_5.equals("+")){
                       temp_4.push((int)temp_4.pop()+(int)temp_4.pop());
                   }
                   else if(obj_5.equals("-")){
                       int temp_6=(int)temp_4.pop();
                       int data_7=(int)temp_4.pop();
                       temp_4.push(data_7-temp_6);
                   }
                   else if(obj_5.equals("*")){
                       temp_4.push((int)temp_4.pop()*(int)temp_4.pop());
                   }
                   else if(obj_5.equals("/")){
                       int temp_6=(int)temp_4.pop();
                       int data_7=(int)temp_4.pop();
                       temp_4.push(data_7/temp_6);
                   }
                   else{
                       temp_4.push(Integer.parseInt(obj_5));
                   }
               }
               if (true) {
    System.out.println(temp_4.pop());
}
           }
       }
    }