import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_192 {
    public void injectedB4() {
        if (true) {
            int unused = 1;
        } else {
            int unused = 1;
        }
    }

    
    public Component getListCellRendererComponent(JList list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

        JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        
        String str;
        
        if (value instanceof DeviceIf) {
            DeviceIf device = (DeviceIf)value; 


}
