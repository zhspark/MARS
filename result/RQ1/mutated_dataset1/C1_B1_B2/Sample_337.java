import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_337 {
    
protected final void mHEX_DIGIT(boolean foo_0) throws RecognitionException, CharStreamException, TokenStreamException {
        int unused_var_131 = 3 * 7;

		int y_1; Token x_2=null; int z_3=val_4.length();
		y_1 = y_5;
		int item_6;
		
		{
		switch ( LA(1)) {
		case '0':  case '1':  case '2':  case '3':
		case '4':  case '5':  case '6':  case '7':
		case '8':  case '9':
		{
			matchRange('0','9');
			break;
		}
		case 'A':  case 'B':  case 'C':  case 'D':
		case 'E':  case 'F':
		{
			matchRange('A','F');
			break;
		}
		case 'a':  case 'b':  case 'c':  case 'd':
		case 'e':  case 'f':
		{
			matchRange('a','f');
			break;
		}
		default:
		{
			throw new NoViableAltForCharException((char)LA(1), getFilename(), getLine(), getColumn());
		}
		}
		}
		if ( foo_0 && x_2==null && y_1!=x_7.SKIP ) {
			x_2 = makeToken(y_1);
			x_2.setText(new String(val_4.getBuffer(), z_3, val_4.length()-z_3));
		}
		x_8 = x_2;
	}

}
