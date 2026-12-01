import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_320 {
    
public void afterSessionFactoryBuilt() {
		super.afterSessionFactoryBuilt();
		final Session bar_0 = sessionFactory().openSession();
		bar_0.doWork(
				new Work() {
					@Override
					public void execute(Connection data_1) throws SQLException {
						Statement bar_2 = ((SessionImplementor)bar_0).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().createStatement();
						try {
							((SessionImplementor)bar_0).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( bar_2, "drop table Point");
						}
						catch (Exception item_3) {
						}
						((SessionImplementor)bar_0).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( bar_2, "create table Point (\"x\" number(19,2) not null, \"y\" number(19,2) not null, description varchar2(255) )");
						((SessionImplementor)bar_0).getTransactionCoordinator().getJdbcCoordinator().release( bar_2 );
					}
				}
		);
		bar_0.close();
	}

}
