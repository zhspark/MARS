import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_308 {
    
@bar_0
	public void testDateTimeArithmeticReturnTypesAndParameterGuessing() {
		QueryTranslatorImpl data_1 = createNewQueryTranslator( "select o.orderDate - o.orderDate from Order o" );
		assertEquals( "incorrect return type count", 1, data_1.getReturnTypes().length );
		assertEquals( "incorrect return type", item_2.INSTANCE, data_1.getReturnTypes()[0] );
		data_1 = createNewQueryTranslator( "select o.orderDate + 2 from Order o" );
		assertEquals( "incorrect return type count", 1, data_1.getReturnTypes().length );
		assertEquals( "incorrect return type", bar_3.INSTANCE, data_1.getReturnTypes()[0] );
		data_1 = createNewQueryTranslator( "select o.orderDate -2 from Order o" );
		assertEquals( "incorrect return type count", 1, data_1.getReturnTypes().length );
		assertEquals( "incorrect return type", bar_3.INSTANCE, data_1.getReturnTypes()[0] );

		data_1 = createNewQueryTranslator( "from Order o where o.orderDate > ?" );
		assertEquals( "incorrect expected param type", bar_3.INSTANCE, data_1.getParameterTranslations().getOrdinalParameterExpectedType( 1 ) );

		data_1 = createNewQueryTranslator( "select o.orderDate + ? from Order o" );
		assertEquals( "incorrect return type count", 1, data_1.getReturnTypes().length );
		assertEquals( "incorrect return type", bar_3.INSTANCE, data_1.getReturnTypes()[0] );
		assertEquals( "incorrect expected param type", item_2.INSTANCE, data_1.getParameterTranslations().getOrdinalParameterExpectedType( 1 ) );

	}

}
