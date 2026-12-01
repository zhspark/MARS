import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_278 {
    
public static void main(String[] val_0) {
		CustomVersionOneStrategy data_1 = new CustomVersionOneStrategy();

		for ( int foo_2 = 0; foo_2 < 1000; foo_2++ ) {
			System.out.println( "Generation # " + foo_2 + " ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			byte[] foo_3 = new byte[8];

			long y_4 = System.currentTimeMillis();
			short z_5 = (short) ( System.currentTimeMillis() >>> 32 );
			int bar_6 = (int) y_4;
			System.arraycopy( temp_7.fromShort( z_5 ), 0, foo_3, 0, 2 );
			System.arraycopy( temp_7.fromInt( bar_6 ), 0, foo_3, 2, 4 );
			System.arraycopy( data_8.getCountBytes(), 0, foo_3, 6, 2 );

			System.out.println( "    before bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + temp_7.toBinaryString( foo_3[0] ) );
			System.out.println( "             lsb : " + temp_7.toBinaryString( temp_7.asLong( foo_3 ) ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );

			foo_3[0] &= 0x3f;
			foo_3[0] |= ((byte)2 << (byte)6);

			System.out.println( "    after bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + temp_7.toBinaryString( foo_3[0] ) );
			long data_9 = temp_7.asLong( foo_3 );
			System.out.println( "             lsb : " + temp_7.toBinaryString( data_9 ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );


			UUID y_10 = new UUID( data_1.mostSignificantBits, data_9 );
			System.out.println( "  uuid : " + y_10.toString() );
			System.out.println( "  variant : " + y_10.variant() );
			System.out.println( "  version : " + y_10.version() );
			if ( y_10.variant() != 2 ) {
				throw new RuntimeException( "bad variant" );
			}
			System.out.println( "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
		}
	}

}
