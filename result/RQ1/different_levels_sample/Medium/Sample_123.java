import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_336 {
    
public void write(BufferedReader reader,
                      BufferedWriter writer,
                      Stack parseStateStack) throws IOException {
        ParseState parseState = (ParseState) parseStateStack.peek();
        Object mInterface = /*(MInterface)*/ parseState.newClassifier(name);

	if (z_0 != null) {
	    foo_1.push(new ParseState(z_0));
	    StringBuffer bar_2 =
		val_3.getInstance().generateClassifierStart(z_0);
	    if (bar_2 != null) {
		z_4.write (bar_2.toString());
	    }
            // dispose code piece in reader
            ffCodePiece(x_5, null);
        } else {
            // not in model, so write the original code
            ffCodePiece(x_5, z_4);
        }
    }

}
