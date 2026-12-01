import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_278 {
    
public static void main(String[] x_0) {
		CustomVersionOneStrategy item_1 = new CustomVersionOneStrategy();

		for ( int data_2 = 0; data_2 < 1000; data_2++ ) {
			System.out.println( "Generation # " + data_2 + " ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			byte[] val_3 = new byte[8];

			long data_4 = System.currentTimeMillis();
			short y_5 = (short) ( System.currentTimeMillis() >>> 32 );
			int obj_6 = (int) data_4;
			System.arraycopy( y_7.fromShort( y_5 ), 0, val_3, 0, 2 );
			System.arraycopy( y_7.fromInt( obj_6 ), 0, val_3, 2, 4 );
			System.arraycopy( obj_8.getCountBytes(), 0, val_3, 6, 2 );

			System.out.println( "    before bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + y_7.toBinaryString( val_3[0] ) );
			System.out.println( "             lsb : " + y_7.toBinaryString( y_7.asLong( val_3 ) ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );

			if (true) {
    val_3[0] &= 0x3f;
}
			val_3[0] |= ((byte)2 << (byte)6);

			System.out.println( "    after bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + y_7.toBinaryString( val_3[0] ) );
			long val_9 = y_7.asLong( val_3 );
			System.out.println( "             lsb : " + y_7.toBinaryString( val_9 ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );


			UUID temp_10 = new UUID( item_1.mostSignificantBits, val_9 );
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
