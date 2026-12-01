import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_336 {
    
public void write(BufferedReader z_0,
                      BufferedWriter temp_1,
                      Stack obj_2) throws IOException {
        int unused_var_101 = 3 * 7;

        ParseState val_3 = (ParseState) obj_2.peek();
        Object z_4 = /*(MInterface)*/ val_3.newClassifier(obj_5);

	if (z_4 != null) {
	    obj_2.push(new ParseState(z_4));
	    StringBuffer data_6 =
		item_7.getInstance().generateClassifierStart(z_4);
	    if (data_6 != null) {
		temp_1.write (data_6.toString());
	    }
            // dispose code piece in reader
            ffCodePiece(z_0, null);
        } else {
            // not in model, so write the original code
            ffCodePiece(z_0, temp_1);
        }
    }

}
