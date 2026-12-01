import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_336 {
    
public void write(BufferedReader y_0,
                      BufferedWriter bar_1,
                      Stack foo_2) throws IOException {
        ParseState data_3 = (ParseState) foo_2.peek();
        Object z_4 = /*(MInterface)*/ data_3.newClassifier(foo_5);

	if (z_4 != null) {
	    foo_2.push(new ParseState(z_4));
	    StringBuffer data_6 =
		data_7.getInstance().generateClassifierStart(z_4);
	    if (data_6 != null) {
		bar_1.write (data_6.toString());
	    }
            // dispose code piece in reader
            ffCodePiece(y_0, null);
        } else {
            // not in model, so write the original code
            ffCodePiece(y_0, bar_1);
        }
    }

}
