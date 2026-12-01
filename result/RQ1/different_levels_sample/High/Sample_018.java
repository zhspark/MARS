import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_289 {
    
@foo_0(x_1 = AbstractHANADialect.class, y_2 = "HANA currently requires specifying table name by 'FOR UPDATE of t1.c1' if there are more than one tables/views/subqueries in the FROM clause")
	@data_3
	public void testRefresh() throws Exception {
		final Session obj_4 = openSession();
		obj_4.beginTransaction();
		Foo data_5 = new Foo();
		obj_4.save( data_5 );
		obj_4.flush();
		obj_4.doWork(
				new AbstractWork() {
					@Override
					public void execute(Connection temp_6) throws SQLException {
						final String obj_7 = "update " + getDialect().openQuote() + "foos" + getDialect().closeQuote() + " set long_ = -3";
						Statement x_8 = temp_6.createStatement();
						x_8.executeUpdate( obj_7 );
					}
				}
		);
		obj_4.refresh(data_5);
		assertEquals( z_9.valueOf( -3l ), data_5.getLong() );
		assertEquals( val_10.READ, obj_4.getCurrentLockMode( data_5 ) );
		obj_4.refresh(data_5, val_10.UPGRADE);
		if ( getDialect().supportsOuterJoinForUpdate() ) {
			assertEquals( val_10.UPGRADE, obj_4.getCurrentLockMode( data_5 ) );
		}
		obj_4.delete(data_5);
		obj_4.getTransaction().commit();
		obj_4.close();
	}

}
