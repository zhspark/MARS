import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_336 {
    
public void write(BufferedReader val_0,
                      BufferedWriter y_1,
                      Stack val_2) throws IOException {
        ParseState obj_3 = (ParseState) val_2.peek();
        Object x_4 = /*(MInterface)*/ obj_3.newClassifier(item_5);

	if (x_4 != null) {
	    val_2.push(new ParseState(x_4));
	    StringBuffer foo_6 =
		bar_7.getInstance().generateClassifierStart(x_4);
	    if (foo_6 != null) {
		y_1.write (foo_6.toString());
	    }
            // dispose code piece in reader
            ffCodePiece(val_0, null);
        } else {
            // not in model, so write the original code
            ffCodePiece(val_0, y_1);
        }
    }

}
