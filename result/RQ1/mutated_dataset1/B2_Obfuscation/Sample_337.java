import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_337 {
    
protected final void mHEX_DIGIT(boolean data_0) throws RecognitionException, CharStreamException, TokenStreamException {
		int bar_1; Token data_2=null; int obj_3=val_4.length();
		bar_1 = data_5;
		int temp_6;
		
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
		if ( data_0 && data_2==null && bar_1!=bar_7.SKIP ) {
			data_2 = makeToken(bar_1);
			data_2.setText(new String(val_4.getBuffer(), obj_3, val_4.length()-obj_3));
		}
		temp_8 = data_2;
	}

}
