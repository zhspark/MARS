import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_278 {
    
public static void main(String[] args) {
		CustomVersionOneStrategy strategy = new CustomVersionOneStrategy();

		for ( int item_0 = 0; item_0 < 1000; item_0++ ) {
			System.out.println( "Generation # " + item_0 + " ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			byte[] z_1 = new byte[8];

			long obj_2 = System.currentTimeMillis();
			short bar_3 = (short) ( System.currentTimeMillis() >>> 32 );
			int obj_4 = (int) obj_2;
			System.arraycopy( x_5.fromShort( bar_3 ), 0, z_1, 0, 2 );
			System.arraycopy( x_5.fromInt( obj_4 ), 0, z_1, 2, 4 );
			System.arraycopy( z_6.getCountBytes(), 0, z_1, 6, 2 );

			System.out.println( "    before bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + x_5.toBinaryString( z_1[0] ) );
			System.out.println( "             lsb : " + x_5.toBinaryString( x_5.asLong( z_1 ) ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );

			z_1[0] &= 0x3f;
			z_1[0] |= ((byte)2 << (byte)6);

			System.out.println( "    after bit setting ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
			System.out.println( "       loBits[0] : " + x_5.toBinaryString( z_1[0] ) );
			long val_7 = x_5.asLong( z_1 );
			System.out.println( "             lsb : " + x_5.toBinaryString( val_7 ) );
			System.out.println( "    ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );


			UUID item_8 = new UUID( obj_9.mostSignificantBits, val_7 );
			System.out.println( "  uuid : " + item_8.toString() );
			System.out.println( "  variant : " + item_8.variant() );
			System.out.println( "  version : " + item_8.version() );
			if ( item_8.variant() != 2 ) {
				throw new RuntimeException( "bad variant" );
			}
			System.out.println( "~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~" );
		}
	}

}
