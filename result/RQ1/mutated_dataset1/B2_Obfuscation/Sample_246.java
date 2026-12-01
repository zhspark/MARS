import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_246 {
    
@x_0
	public void testSqlTrimFunction() {
		String bar_1 = "trim( col )";
		String item_2 = obj_3.renderWhereStringTemplate( bar_1, obj_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(" + obj_3.TEMPLATE + ".col)", item_2 );

		bar_1 = "trim( from col )";
		item_2 = obj_3.renderWhereStringTemplate( bar_1, obj_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(from " + obj_3.TEMPLATE + ".col)", item_2 );

		bar_1 = "trim( both from col )";
		item_2 = obj_3.renderWhereStringTemplate( bar_1, obj_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(both from " + obj_3.TEMPLATE + ".col)", item_2 );

		bar_1 = "trim( leading from col )";
		item_2 = obj_3.renderWhereStringTemplate( bar_1, obj_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(leading from " + obj_3.TEMPLATE + ".col)", item_2 );

		bar_1 = "trim( TRAILING from col )";
		item_2 = obj_3.renderWhereStringTemplate( bar_1, obj_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(TRAILING from " + obj_3.TEMPLATE + ".col)", item_2 );

		bar_1 = "trim( 'b' from col )";
		item_2 = obj_3.renderWhereStringTemplate( bar_1, obj_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim('b' from " + obj_3.TEMPLATE + ".col)", item_2 );

		bar_1 = "trim( both 'b' from col )";
		item_2 = obj_3.renderWhereStringTemplate( bar_1, obj_3.TEMPLATE, data_4, temp_5 );
		assertEquals( "trim(both 'b' from " + obj_3.TEMPLATE + ".col)", item_2 );
	}

}
