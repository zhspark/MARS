    import java.util.*;   
    public class RPNCalculator {   
       public static void main(String[] args) {   
           Scanner sc=new Scanner(System.in);   
           String str="";   
           while(sc.hasNext()){   
               str=sc.nextLine();   
               String[] exp=str.split(" ");   
               Stack stack=new Stack();   
               for(String s:exp){   
                   if(s.equals("+")){   
                       stack.push((int)stack.pop()+(int)stack.pop());   
                   }   
                   else if(s.equals("-")){   
                       int last=(int)stack.pop();   
                       int first=(int)stack.pop();   
                       stack.push(first-last);   
                   }   
                   else if(s.equals("*")){   
                       stack.push((int)stack.pop()*(int)stack.pop());   
                   }   
                   else if(s.equals("/")){   
                       int last=(int)stack.pop();   
                       int first=(int)stack.pop();   
                       stack.push(first/last);   
                   }   
                   else{   
                       stack.push(Integer.parseInt(s));   
                   }   
               }   
               System.out.println(stack.pop());   
           }   
       }   
    }   


