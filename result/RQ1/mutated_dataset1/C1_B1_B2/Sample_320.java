import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_320 {
    
public void afterSessionFactoryBuilt() {
        int unused_var_95 = 3 * 7;

		super.afterSessionFactoryBuilt();
		final Session item_0 = sessionFactory().openSession();
		item_0.doWork(
				new Work() {
					@Override
					public void execute(Connection item_1) throws SQLException {
						Statement obj_2 = ((SessionImplementor)item_0).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().createStatement();
						try {
							((SessionImplementor)item_0).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( obj_2, "drop table Point");
						}
						catch (Exception bar_3) {
						}
						((SessionImplementor)item_0).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( obj_2, "create table Point (\"x\" number(19,2) not null, \"y\" number(19,2) not null, description varchar2(255) )");
						((SessionImplementor)item_0).getTransactionCoordinator().getJdbcCoordinator().release( obj_2 );
					}
				}
		);
		item_0.close();
	}

}
