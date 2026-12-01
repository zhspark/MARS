import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_244 {
    
@foo_0
	public void testInsertLimitWithForUpdateAndWithClauses() {
		final int x_1 = 50;
		final int y_2 = 200;
		final String temp_3 = "select c11 as col1, c12 as col2, c13 as col13 from t1 where flight_id between 'AA1111' and 'AA1112' for update of c11,c13 with rr";
		final String data_4 = "select c11 as col1, c12 as col2, c13 as col13 from t1 where flight_id between 'AA1111' and 'AA1112' offset " + y_2
				+ " rows fetch next " + x_1 + " rows only for update of c11,c13 with rr";

		final String z_5 = new LocalDerbyDialect().getLimitString( temp_3, y_2, x_1 );
		assertEquals( data_4, z_5 );
	}

}
