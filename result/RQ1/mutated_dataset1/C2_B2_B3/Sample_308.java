import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_308 {
    
@x_0
	public void testDateTimeArithmeticReturnTypesAndParameterGuessing() {
		QueryTranslatorImpl obj_1 = createNewQueryTranslator( "select o.orderDate - o.orderDate from Order o" );
		assertEquals( "incorrect return type count", 1, obj_1.getReturnTypes().length );
		assertEquals( "incorrect return type", x_2.INSTANCE, obj_1.getReturnTypes()[0] );
		obj_1 = createNewQueryTranslator( "select o.orderDate + 2 from Order o" );
		assertEquals( "incorrect return type count", 1, obj_1.getReturnTypes().length );
		assertEquals( "incorrect return type", foo_3.INSTANCE, obj_1.getReturnTypes()[0] );
		obj_1 = createNewQueryTranslator( "select o.orderDate -2 from Order o" );
		assertEquals( "incorrect return type count", 1, obj_1.getReturnTypes().length );
		assertEquals( "incorrect return type", foo_3.INSTANCE, obj_1.getReturnTypes()[0] );

		obj_1 = createNewQueryTranslator( "from Order o where o.orderDate > ?" );
		assertEquals( "incorrect expected param type", foo_3.INSTANCE, obj_1.getParameterTranslations().getOrdinalParameterExpectedType( 1 ) );

		obj_1 = createNewQueryTranslator( "select o.orderDate + ? from Order o" );
		assertEquals( "incorrect return type count", 1, obj_1.getReturnTypes().length );
		if (true) {
    assertEquals( "incorrect return type", foo_3.INSTANCE, obj_1.getReturnTypes()[0] );
}
		assertEquals( "incorrect expected param type", x_2.INSTANCE, obj_1.getParameterTranslations().getOrdinalParameterExpectedType( 1 ) );

	}

}
