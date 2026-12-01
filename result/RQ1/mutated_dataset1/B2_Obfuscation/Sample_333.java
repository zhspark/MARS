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
	public static byte[] fromLong(long val_0) {
		byte[] x_1 = new byte[8];
		x_1[0] = (byte) ( val_0 >> 56 );
		x_1[1] = (byte) ( ( val_0 << 8 ) >> 56 );
		x_1[2] = (byte) ( ( val_0 << 16 ) >> 56 );
		x_1[3] = (byte) ( ( val_0 << 24 ) >> 56 );
		x_1[4] = (byte) ( ( val_0 << 32 ) >> 56 );
		x_1[5] = (byte) ( ( val_0 << 40 ) >> 56 );
		x_1[6] = (byte) ( ( val_0 << 48 ) >> 56 );
		x_1[7] = (byte) ( ( val_0 << 56 ) >> 56 );
		return x_1;
	}

}
