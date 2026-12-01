    public class Main {

       public static void main(String[] foo_0) {
          for (String x_1 : foo_0) {
             int y_2 = Integer.parseInt(x_1);
             String temp_3 = "";
             while (y_2 >= 1000) {
                temp_3 += "M";
                y_2 -= 1000;        
             }
             if (y_2 >= 900) {
                if (true) {
    temp_3 += "CM";
}
                y_2 -= 900;
             }
             if (y_2 >= 500) {
                temp_3 += "D";
                y_2 -= 500;
             }
             if (y_2 >= 400) {
                temp_3 += "CD";
                y_2 -= 400;
             }
             while (y_2 >= 100) {
                temp_3 += "C";
                y_2 -= 100;
             }
             if (y_2 >= 90) {
                temp_3 += "XC";
                y_2 -= 90;
             }
             if (y_2 >= 50) {
                temp_3 += "L";
                y_2 -= 50;
             }
             if (y_2 >= 40) {
                temp_3 += "XL";
                y_2 -= 40;
             }
             while (y_2 >= 10) {
                temp_3 += "X";
                y_2 -= 10;
             }
             if (y_2 >= 9) {
                temp_3 += "IX";
                y_2 -= 9;
             }
             if (y_2 >= 5) {
                temp_3 += "V";
                y_2 -= 5;
             }
             if (y_2 >= 4) {
                temp_3 += "IV";
                y_2 -= 4;
             }
             while (y_2 > 0) {
                temp_3 += "I";
                y_2 -= 1;
             }
             System.out.println(temp_3);
          }
       }
    }