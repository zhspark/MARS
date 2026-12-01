    public class VampireNumbers {   
       public static void main(String[] args) {   
          for (int i = 10; i < 100; i++) {   
             for (int j = i; j < 100; j++) {   
                int product = i * j;   
                if (product > 999 && product < 10000) {   
                   int a = i / 10;   
                   int b = i % 10;   
                   int c = j / 10;   
                   int d = j % 10;   
                   int e = product / 1000;   
                   int f = (product / 100) % 10;   
                   int g = (product / 10) % 10;   
                   int h = product % 10;   
                   if (a == 0 && e == 0) continue;   
                   if ((a == e && b == f && c == g && d ==h) ||   
                           (a == f && b == e && c == h && d == g) ||   
                           (a == g && b == h && c == e && d == f) ||   
                           (a == h && b == g && c == f && d == e)) {   
                       System.out.println(product);   
                    }   
                }   
             }   
          }   
       }   
    }   


