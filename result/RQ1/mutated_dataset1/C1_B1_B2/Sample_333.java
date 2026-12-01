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
	public static byte[] fromLong(long foo_0) {
        int unused_var_710 = 3 * 7;

		byte[] obj_1 = new byte[8];
		obj_1[0] = (byte) ( foo_0 >> 56 );
		obj_1[1] = (byte) ( ( foo_0 << 8 ) >> 56 );
		obj_1[2] = (byte) ( ( foo_0 << 16 ) >> 56 );
		obj_1[3] = (byte) ( ( foo_0 << 24 ) >> 56 );
		obj_1[4] = (byte) ( ( foo_0 << 32 ) >> 56 );
		obj_1[5] = (byte) ( ( foo_0 << 40 ) >> 56 );
		obj_1[6] = (byte) ( ( foo_0 << 48 ) >> 56 );
		obj_1[7] = (byte) ( ( foo_0 << 56 ) >> 56 );
		return obj_1;
	}

}
