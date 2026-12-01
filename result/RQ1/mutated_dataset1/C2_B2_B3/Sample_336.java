import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_336 {
    
public void write(BufferedReader y_0,
                      BufferedWriter bar_1,
                      Stack obj_2) throws IOException {
        ParseState z_3 = (ParseState) obj_2.peek();
        Object val_4 = /*(MInterface)*/ z_3.newClassifier(y_5);

	if (val_4 != null) {
	    obj_2.push(new ParseState(val_4));
	    StringBuffer bar_6 =
		y_7.getInstance().generateClassifierStart(val_4);
	    if (bar_6 != null) {
		if (true) {
    bar_1.write (bar_6.toString());
}
	    }
            // dispose code piece in reader
            ffCodePiece(y_0, null);
        } else {
            // not in model, so write the original code
            ffCodePiece(y_0, bar_1);
        }
    }

}
