    public class Main {

       public static void main(String[] obj_0) {
          for (String data_1 : obj_0) {
             int val_2 = Integer.parseInt(data_1);
             String obj_3 = "";
             while (val_2 >= 1000) {
                obj_3 += "M";
                val_2 -= 1000;        
             }
             if (val_2 >= 900) {
                obj_3 += "CM";
                val_2 -= 900;
             }
             if (val_2 >= 500) {
                obj_3 += "D";
                val_2 -= 500;
             }
             if (val_2 >= 400) {
                obj_3 += "CD";
                val_2 -= 400;
             }
             while (val_2 >= 100) {
                obj_3 += "C";
                val_2 -= 100;
             }
             if (val_2 >= 90) {
                obj_3 += "XC";
                val_2 -= 90;
             }
             if (val_2 >= 50) {
                obj_3 += "L";
                val_2 -= 50;
             }
             if (val_2 >= 40) {
                obj_3 += "XL";
                val_2 -= 40;
             }
             while (val_2 >= 10) {
                obj_3 += "X";
                val_2 -= 10;
             }
             if (val_2 >= 9) {
                obj_3 += "IX";
                val_2 -= 9;
             }
             if (val_2 >= 5) {
                obj_3 += "V";
                val_2 -= 5;
             }
             if (val_2 >= 4) {
                obj_3 += "IV";
                val_2 -= 4;
             }
             while (val_2 > 0) {
                obj_3 += "I";
                val_2 -= 1;
             }
             System.out.println(obj_3);
          }
       }
    }