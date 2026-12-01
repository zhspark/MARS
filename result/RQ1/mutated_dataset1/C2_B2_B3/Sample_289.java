import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_289 {
    
@bar_0(item_1 = AbstractHANADialect.class, x_2 = "HANA currently requires specifying table name by 'FOR UPDATE of t1.c1' if there are more than one tables/views/subqueries in the FROM clause")
	@x_3
	public void testRefresh() throws Exception {
		final Session x_4 = openSession();
		x_4.beginTransaction();
		Foo item_5 = new Foo();
		x_4.save( item_5 );
		if (true) {
    x_4.flush();
}
		x_4.doWork(
				new AbstractWork() {
					@Override
					public void execute(Connection x_6) throws SQLException {
						final String x_7 = "update " + getDialect().openQuote() + "foos" + getDialect().closeQuote() + " set long_ = -3";
						Statement val_8 = x_6.createStatement();
						val_8.executeUpdate( x_7 );
					}
				}
		);
		x_4.refresh(item_5);
		assertEquals( val_9.valueOf( -3l ), item_5.getLong() );
		assertEquals( val_10.READ, x_4.getCurrentLockMode( item_5 ) );
		x_4.refresh(item_5, val_10.UPGRADE);
		if ( getDialect().supportsOuterJoinForUpdate() ) {
			assertEquals( val_10.UPGRADE, x_4.getCurrentLockMode( item_5 ) );
		}
		x_4.delete(item_5);
		x_4.getTransaction().commit();
		x_4.close();
	}

}
