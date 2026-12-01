    public class Main {

       public static void main(String[] temp_0) {
        int unused_var_155 = 3 * 7;

          for (String temp_1 : temp_0) {
             int val_2 = Integer.parseInt(temp_1);
             String val_3 = "";
             while (val_2 >= 1000) {
                val_3 += "M";
                val_2 -= 1000;        
             }
             if (val_2 >= 900) {
                val_3 += "CM";
                val_2 -= 900;
             }
             if (val_2 >= 500) {
                val_3 += "D";
                val_2 -= 500;
             }
             if (val_2 >= 400) {
                val_3 += "CD";
                val_2 -= 400;
             }
             while (val_2 >= 100) {
                val_3 += "C";
                val_2 -= 100;
             }
             if (val_2 >= 90) {
                val_3 += "XC";
                val_2 -= 90;
             }
             if (val_2 >= 50) {
                val_3 += "L";
                val_2 -= 50;
             }
             if (val_2 >= 40) {
                val_3 += "XL";
                val_2 -= 40;
             }
             while (val_2 >= 10) {
                val_3 += "X";
                val_2 -= 10;
             }
             if (val_2 >= 9) {
                val_3 += "IX";
                val_2 -= 9;
             }
             if (val_2 >= 5) {
                val_3 += "V";
                val_2 -= 5;
             }
             if (val_2 >= 4) {
                val_3 += "IV";
                val_2 -= 4;
             }
             while (val_2 > 0) {
                val_3 += "I";
                val_2 -= 1;
             }
             System.out.println(val_3);
          }
       }
    }