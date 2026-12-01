import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_278 {
    
public static void main(String[] val_0) {
		CustomVersionOneStrategy temp_1 = new CustomVersionOneStrategy();

		for ( int y_2 = 0; y_2 < 1000; y_2++ ) {
			System.out.println( "Generation # " + y_2 + " ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			byte[] item_3 = new byte[8];

			long item_4 = System.currentTimeMillis();
			short z_5 = (short) ( System.currentTimeMillis() >>> 32 );
			int y_6 = (int) item_4;
			System.arraycopy( foo_7.fromShort( z_5 ), 0, item_3, 0, 2 );
			System.arraycopy( foo_7.fromInt( y_6 ), 0, item_3, 2, 4 );
			System.arraycopy( z_8.getCountBytes(), 0, item_3, 6, 2 );

			System.out.println( "    before bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + foo_7.toBinaryString( item_3[0] ) );
			System.out.println( "             lsb : " + foo_7.toBinaryString( foo_7.asLong( item_3 ) ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );

			item_3[0] &= 0x3f;
			item_3[0] |= ((byte)2 << (byte)6);

			System.out.println( "    after bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + foo_7.toBinaryString( item_3[0] ) );
			long data_9 = foo_7.asLong( item_3 );
			System.out.println( "             lsb : " + foo_7.toBinaryString( data_9 ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );


			UUID temp_10 = new UUID( temp_1.mostSignificantBits, data_9 );
			System.out.println( "  uuid : " + temp_10.toString() );
			System.out.println( "  variant : " + temp_10.variant() );
			System.out.println( "  version : " + temp_10.version() );
			if ( temp_10.variant() != 2 ) {
				throw new RuntimeException( "bad variant" );
			}
			System.out.println( "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
		}
	}

}
