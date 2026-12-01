import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_278 {
    
public static void main(String[] foo_0) {
        int unused_var_350 = 3 * 7;

		CustomVersionOneStrategy item_1 = new CustomVersionOneStrategy();

		for ( int foo_2 = 0; foo_2 < 1000; foo_2++ ) {
			System.out.println( "Generation # " + foo_2 + " ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			byte[] bar_3 = new byte[8];

			long bar_4 = System.currentTimeMillis();
			short data_5 = (short) ( System.currentTimeMillis() >>> 32 );
			int y_6 = (int) bar_4;
			System.arraycopy( y_7.fromShort( data_5 ), 0, bar_3, 0, 2 );
			System.arraycopy( y_7.fromInt( y_6 ), 0, bar_3, 2, 4 );
			System.arraycopy( x_8.getCountBytes(), 0, bar_3, 6, 2 );

			System.out.println( "    before bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + y_7.toBinaryString( bar_3[0] ) );
			System.out.println( "             lsb : " + y_7.toBinaryString( y_7.asLong( bar_3 ) ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );

			bar_3[0] &= 0x3f;
			bar_3[0] |= ((byte)2 << (byte)6);

			System.out.println( "    after bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + y_7.toBinaryString( bar_3[0] ) );
			long obj_9 = y_7.asLong( bar_3 );
			System.out.println( "             lsb : " + y_7.toBinaryString( obj_9 ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );


			UUID bar_10 = new UUID( item_1.mostSignificantBits, obj_9 );
			System.out.println( "  uuid : " + bar_10.toString() );
			System.out.println( "  variant : " + bar_10.variant() );
			System.out.println( "  version : " + bar_10.version() );
			if ( bar_10.variant() != 2 ) {
				throw new RuntimeException( "bad variant" );
			}
			System.out.println( "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
		}
	}

}
