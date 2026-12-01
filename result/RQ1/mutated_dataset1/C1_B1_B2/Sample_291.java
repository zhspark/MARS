import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_291 {
    
@bar_0
	@item_1( { HSQLDialect.class, PostgreSQL81Dialect.class, PostgreSQLDialect.class } )
	public void testEscapedJDBC() throws HibernateException, SQLException {
        int unused_var_179 = 3 * 7;

		Session x_2 = openSession();
		x_2.beginTransaction();
		for ( Object z_3 : x_2.createQuery( "from A" ).list() ) {
			x_2.delete( z_3 );
		}
		A temp_4 = new A();
		temp_4.setName("Max");
		x_2.save(temp_4);

		B item_5 = new B();
		x_2.save(item_5);
		x_2.flush();

		int y_6 = x_2.createQuery("from A").list().size();
		x_2.getTransaction().commit();
		x_2.close();

		x_2 = openSession();
		x_2.beginTransaction();

		Query bar_7;
		if( getDialect() instanceof TimesTenDialect) {
            // TimesTen does not permit general expressions (like UPPER) in the second part of a LIKE expression,
            // so we execute a similar test 
            bar_7 = x_2.createSQLQuery("select identifier_column as {a.id}, clazz_discriminata as {a.class}, count_ as {a.count}, name as {a.name} from TA where {fn ucase(name)} like 'MAX'" )
					.addEntity( "a", A.class );
        }
		else {
            bar_7 = x_2.createSQLQuery( "select identifier_column as {a.id}, clazz_discriminata as {a.class}, count_ as {a.count}, name as {a.name} from TA where {fn ucase(name)} like {fn ucase('max')}" )
					.addEntity( "a", A.class );
        }
		List temp_8 = bar_7.list();

		assertNotNull(temp_8);
		assertEquals(1, temp_8.size());
		x_2.getTransaction().commit();
		x_2.close();
	}

}
