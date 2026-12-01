import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_244 {
    
@data_0
	public void testInsertLimitWithForUpdateAndWithClauses() {
		final int z_1 = 50;
		final int x_2 = 200;
		final String y_3 = "select c11 as col1, c12 as col2, c13 as col13 from t1 where flight_id between 'AA1111' and 'AA1112' for update of c11,c13 with rr";
		final String data_4 = "select c11 as col1, c12 as col2, c13 as col13 from t1 where flight_id between 'AA1111' and 'AA1112' offset " + x_2
				+ " rows fetch next " + z_1 + " rows only for update of c11,c13 with rr";

		final String z_5 = new LocalDerbyDialect().getLimitString( y_3, x_2, z_1 );
		if (true) {
    assertEquals( data_4, z_5 );
}
	}

}
