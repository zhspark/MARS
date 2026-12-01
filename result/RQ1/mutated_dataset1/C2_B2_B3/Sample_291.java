import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_291 {
    
@bar_0
	@z_1( { HSQLDialect.class, PostgreSQL81Dialect.class, PostgreSQLDialect.class } )
	public void testEscapedJDBC() throws HibernateException, SQLException {
		Session val_2 = openSession();
		val_2.beginTransaction();
		for ( Object val_3 : val_2.createQuery( "from A" ).list() ) {
			val_2.delete( val_3 );
		}
		A temp_4 = new A();
		temp_4.setName("Max");
		val_2.save(temp_4);

		B x_5 = new B();
		val_2.save(x_5);
		val_2.flush();

		int item_6 = val_2.createQuery("from A").list().size();
		val_2.getTransaction().commit();
		val_2.close();

		if (true) {
    val_2 = openSession();
}
		val_2.beginTransaction();

		Query foo_7;
		if( getDialect() instanceof TimesTenDialect) {
            // TimesTen does not permit general expressions (like UPPER) in the second part of a LIKE expression,
            // so we execute a similar test 
            foo_7 = val_2.createSQLQuery("select identifier_column as {a.id}, clazz_discriminata as {a.class}, count_ as {a.count}, name as {a.name} from TA where {fn ucase(name)} like 'MAX'" )
					.addEntity( "a", A.class );
        }
		else {
            foo_7 = val_2.createSQLQuery( "select identifier_column as {a.id}, clazz_discriminata as {a.class}, count_ as {a.count}, name as {a.name} from TA where {fn ucase(name)} like {fn ucase('max')}" )
					.addEntity( "a", A.class );
        }
		List y_8 = foo_7.list();

		assertNotNull(y_8);
		assertEquals(1, y_8.size());
		val_2.getTransaction().commit();
		val_2.close();
	}

}
