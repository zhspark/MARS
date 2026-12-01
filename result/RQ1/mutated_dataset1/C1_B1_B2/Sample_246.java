import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_246 {
    
@temp_0
	public void testSqlTrimFunction() {
        int unused_var_932 = 3 * 7;

		String temp_1 = "trim( col )";
		String temp_2 = obj_3.renderWhereStringTemplate( temp_1, obj_3.TEMPLATE, y_4, z_5 );
		assertEquals( "trim(" + obj_3.TEMPLATE + ".col)", temp_2 );

		temp_1 = "trim( from col )";
		temp_2 = obj_3.renderWhereStringTemplate( temp_1, obj_3.TEMPLATE, y_4, z_5 );
		assertEquals( "trim(from " + obj_3.TEMPLATE + ".col)", temp_2 );

		temp_1 = "trim( both from col )";
		temp_2 = obj_3.renderWhereStringTemplate( temp_1, obj_3.TEMPLATE, y_4, z_5 );
		assertEquals( "trim(both from " + obj_3.TEMPLATE + ".col)", temp_2 );

		temp_1 = "trim( leading from col )";
		temp_2 = obj_3.renderWhereStringTemplate( temp_1, obj_3.TEMPLATE, y_4, z_5 );
		assertEquals( "trim(leading from " + obj_3.TEMPLATE + ".col)", temp_2 );

		temp_1 = "trim( TRAILING from col )";
		temp_2 = obj_3.renderWhereStringTemplate( temp_1, obj_3.TEMPLATE, y_4, z_5 );
		assertEquals( "trim(TRAILING from " + obj_3.TEMPLATE + ".col)", temp_2 );

		temp_1 = "trim( 'b' from col )";
		temp_2 = obj_3.renderWhereStringTemplate( temp_1, obj_3.TEMPLATE, y_4, z_5 );
		assertEquals( "trim('b' from " + obj_3.TEMPLATE + ".col)", temp_2 );

		temp_1 = "trim( both 'b' from col )";
		temp_2 = obj_3.renderWhereStringTemplate( temp_1, obj_3.TEMPLATE, y_4, z_5 );
		assertEquals( "trim(both 'b' from " + obj_3.TEMPLATE + ".col)", temp_2 );
	}

}
