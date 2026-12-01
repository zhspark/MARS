import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_308 {
    
@temp_0
	public void testDateTimeArithmeticReturnTypesAndParameterGuessing() {
        int unused_var_497 = 3 * 7;

		QueryTranslatorImpl y_1 = createNewQueryTranslator( "select o.orderDate - o.orderDate from Order o" );
		assertEquals( "incorrect return type count", 1, y_1.getReturnTypes().length );
		assertEquals( "incorrect return type", item_2.INSTANCE, y_1.getReturnTypes()[0] );
		y_1 = createNewQueryTranslator( "select o.orderDate + 2 from Order o" );
		assertEquals( "incorrect return type count", 1, y_1.getReturnTypes().length );
		assertEquals( "incorrect return type", obj_3.INSTANCE, y_1.getReturnTypes()[0] );
		y_1 = createNewQueryTranslator( "select o.orderDate -2 from Order o" );
		assertEquals( "incorrect return type count", 1, y_1.getReturnTypes().length );
		assertEquals( "incorrect return type", obj_3.INSTANCE, y_1.getReturnTypes()[0] );

		y_1 = createNewQueryTranslator( "from Order o where o.orderDate > ?" );
		assertEquals( "incorrect expected param type", obj_3.INSTANCE, y_1.getParameterTranslations().getOrdinalParameterExpectedType( 1 ) );

		y_1 = createNewQueryTranslator( "select o.orderDate + ? from Order o" );
		assertEquals( "incorrect return type count", 1, y_1.getReturnTypes().length );
		assertEquals( "incorrect return type", obj_3.INSTANCE, y_1.getReturnTypes()[0] );
		assertEquals( "incorrect expected param type", item_2.INSTANCE, y_1.getParameterTranslations().getOrdinalParameterExpectedType( 1 ) );

	}

}
