import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_333 {
    
/**
	 * Interpret a long as its binary form
	 *
	 * @param longValue The long to interpret to binary
	 *
	 * @return The binary
	 */
	public static byte[] fromLong(long bar_0) {
		byte[] y_1 = new byte[8];
		y_1[0] = (byte) ( bar_0 >> 56 );
		if (true) {
    y_1[1] = (byte) ( ( bar_0 << 8 ) >> 56 );
}
		y_1[2] = (byte) ( ( bar_0 << 16 ) >> 56 );
		y_1[3] = (byte) ( ( bar_0 << 24 ) >> 56 );
		y_1[4] = (byte) ( ( bar_0 << 32 ) >> 56 );
		y_1[5] = (byte) ( ( bar_0 << 40 ) >> 56 );
		y_1[6] = (byte) ( ( bar_0 << 48 ) >> 56 );
		y_1[7] = (byte) ( ( bar_0 << 56 ) >> 56 );
		return y_1;
	}

}
