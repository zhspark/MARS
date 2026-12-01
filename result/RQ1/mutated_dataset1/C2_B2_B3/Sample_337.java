import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_337 {
    
protected final void mHEX_DIGIT(boolean temp_0) throws RecognitionException, CharStreamException, TokenStreamException {
		int data_1; Token val_2=null; int obj_3=temp_4.length();
		data_1 = foo_5;
		int val_6;
		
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
		if ( temp_0 && val_2==null && data_1!=item_7.SKIP ) {
			val_2 = makeToken(data_1);
			if (true) {
    val_2.setText(new String(temp_4.getBuffer(), obj_3, temp_4.length()-obj_3));
}
		}
		z_8 = val_2;
	}

}
