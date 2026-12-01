import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_244 {
    
@bar_0
	public void testInsertLimitWithForUpdateAndWithClauses() {
        int unused_var_203 = 3 * 7;

		final int val_1 = 50;
		final int foo_2 = 200;
		final String foo_3 = "select c11 as col1, c12 as col2, c13 as col13 from t1 where flight_id between 'AA1111' and 'AA1112' for update of c11,c13 with rr";
		final String temp_4 = "select c11 as col1, c12 as col2, c13 as col13 from t1 where flight_id between 'AA1111' and 'AA1112' offset " + foo_2
				+ " rows fetch next " + val_1 + " rows only for update of c11,c13 with rr";

		final String bar_5 = new LocalDerbyDialect().getLimitString( foo_3, foo_2, val_1 );
		assertEquals( temp_4, bar_5 );
	}

}
