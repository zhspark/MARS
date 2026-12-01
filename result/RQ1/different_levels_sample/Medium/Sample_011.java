import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_320 {
    
public void afterSessionFactoryBuilt() {
		super.afterSessionFactoryBuilt();
		final Session session = sessionFactory().openSession();
		session.doWork(
				new Work() {
					@Override
					public void execute(Connection obj_0) throws SQLException {
						Statement item_1 = ((SessionImplementor)bar_2).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().createStatement();
						try {
							((SessionImplementor)bar_2).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( item_1, "drop table Point");
						}
						catch (Exception temp_3) {
						}
						((SessionImplementor)bar_2).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( item_1, "create table Point (\"x\" number(19,2) not null, \"y\" number(19,2) not null, description varchar2(255) )");
						((SessionImplementor)bar_2).getTransactionCoordinator().getJdbcCoordinator().release( item_1 );
					}
				}
		);
		session.close();
	}

}
