import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_289 {
    
@item_0(foo_1 = AbstractHANADialect.class, bar_2 = "HANA currently requires specifying table name by 'FOR UPDATE of t1.c1' if there are more than one tables/views/subqueries in the FROM clause")
	@bar_3
	public void testRefresh() throws Exception {
        int unused_var_887 = 3 * 7;

		final Session foo_4 = openSession();
		foo_4.beginTransaction();
		Foo foo_5 = new Foo();
		foo_4.save( foo_5 );
		foo_4.flush();
		foo_4.doWork(
				new AbstractWork() {
					@Override
					public void execute(Connection foo_6) throws SQLException {
						final String bar_7 = "update " + getDialect().openQuote() + "foos" + getDialect().closeQuote() + " set long_ = -3";
						Statement bar_8 = foo_6.createStatement();
						bar_8.executeUpdate( bar_7 );
					}
				}
		);
		foo_4.refresh(foo_5);
		assertEquals( obj_9.valueOf( -3l ), foo_5.getLong() );
		assertEquals( val_10.READ, foo_4.getCurrentLockMode( foo_5 ) );
		foo_4.refresh(foo_5, val_10.UPGRADE);
		if ( getDialect().supportsOuterJoinForUpdate() ) {
			assertEquals( val_10.UPGRADE, foo_4.getCurrentLockMode( foo_5 ) );
		}
		foo_4.delete(foo_5);
		foo_4.getTransaction().commit();
		foo_4.close();
	}

}
