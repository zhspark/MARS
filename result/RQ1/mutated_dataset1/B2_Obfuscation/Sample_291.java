import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_291 {
    
@foo_0
	@obj_1( { HSQLDialect.class, PostgreSQL81Dialect.class, PostgreSQLDialect.class } )
	public void testEscapedJDBC() throws HibernateException, SQLException {
		Session item_2 = openSession();
		item_2.beginTransaction();
		for ( Object obj_3 : item_2.createQuery( "from A" ).list() ) {
			item_2.delete( obj_3 );
		}
		A foo_4 = new A();
		foo_4.setName("Max");
		item_2.save(foo_4);

		B y_5 = new B();
		item_2.save(y_5);
		item_2.flush();

		int temp_6 = item_2.createQuery("from A").list().size();
		item_2.getTransaction().commit();
		item_2.close();

		item_2 = openSession();
		item_2.beginTransaction();

		Query item_7;
		if( getDialect() instanceof TimesTenDialect) {
            // TimesTen does not permit general expressions (like UPPER) in the second part of a LIKE expression,
            // so we execute a similar test 
            item_7 = item_2.createSQLQuery("select identifier_column as {a.id}, clazz_discriminata as {a.class}, count_ as {a.count}, name as {a.name} from TA where {fn ucase(name)} like 'MAX'" )
					.addEntity( "a", A.class );
        }
		else {
            item_7 = item_2.createSQLQuery( "select identifier_column as {a.id}, clazz_discriminata as {a.class}, count_ as {a.count}, name as {a.name} from TA where {fn ucase(name)} like {fn ucase('max')}" )
					.addEntity( "a", A.class );
        }
		List z_8 = item_7.list();

		assertNotNull(z_8);
		assertEquals(1, z_8.size());
		item_2.getTransaction().commit();
		item_2.close();
	}

}
