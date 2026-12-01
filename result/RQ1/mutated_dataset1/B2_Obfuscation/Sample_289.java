import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_289 {
    
@y_0(val_1 = AbstractHANADialect.class, temp_2 = "HANA currently requires specifying table name by 'FOR UPDATE of t1.c1' if there are more than one tables/views/subqueries in the FROM clause")
	@x_3
	public void testRefresh() throws Exception {
		final Session x_4 = openSession();
		x_4.beginTransaction();
		Foo bar_5 = new Foo();
		x_4.save( bar_5 );
		x_4.flush();
		x_4.doWork(
				new AbstractWork() {
					@Override
					public void execute(Connection x_6) throws SQLException {
						final String val_7 = "update " + getDialect().openQuote() + "foos" + getDialect().closeQuote() + " set long_ = -3";
						Statement data_8 = x_6.createStatement();
						data_8.executeUpdate( val_7 );
					}
				}
		);
		x_4.refresh(bar_5);
		assertEquals( item_9.valueOf( -3l ), bar_5.getLong() );
		assertEquals( foo_10.READ, x_4.getCurrentLockMode( bar_5 ) );
		x_4.refresh(bar_5, foo_10.UPGRADE);
		if ( getDialect().supportsOuterJoinForUpdate() ) {
			assertEquals( foo_10.UPGRADE, x_4.getCurrentLockMode( bar_5 ) );
		}
		x_4.delete(bar_5);
		x_4.getTransaction().commit();
		x_4.close();
	}

}
