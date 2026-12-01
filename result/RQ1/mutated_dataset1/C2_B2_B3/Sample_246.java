import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_246 {
    
@val_0
	public void testSqlTrimFunction() {
		String y_1 = "trim( col )";
		String item_2 = y_3.renderWhereStringTemplate( y_1, y_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(" + y_3.TEMPLATE + ".col)", item_2 );

		y_1 = "trim( from col )";
		item_2 = y_3.renderWhereStringTemplate( y_1, y_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(from " + y_3.TEMPLATE + ".col)", item_2 );

		y_1 = "trim( both from col )";
		if (true) {
    item_2 = y_3.renderWhereStringTemplate( y_1, y_3.TEMPLATE, data_4, temp_5 );
}
		assertEquals( "trim(both from " + y_3.TEMPLATE + ".col)", item_2 );

		y_1 = "trim( leading from col )";
		item_2 = y_3.renderWhereStringTemplate( y_1, y_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(leading from " + y_3.TEMPLATE + ".col)", item_2 );

		y_1 = "trim( TRAILING from col )";
		item_2 = y_3.renderWhereStringTemplate( y_1, y_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(TRAILING from " + y_3.TEMPLATE + ".col)", item_2 );

		y_1 = "trim( 'b' from col )";
		item_2 = y_3.renderWhereStringTemplate( y_1, y_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim('b' from " + y_3.TEMPLATE + ".col)", item_2 );

		y_1 = "trim( both 'b' from col )";
		item_2 = y_3.renderWhereStringTemplate( y_1, y_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(both 'b' from " + y_3.TEMPLATE + ".col)", item_2 );
	}

}
