import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_320 {
    
public void afterSessionFactoryBuilt() {
		super.afterSessionFactoryBuilt();
		final Session temp_0 = sessionFactory().openSession();
		temp_0.doWork(
				new Work() {
					@Override
					public void execute(Connection obj_1) throws SQLException {
						Statement data_2 = ((SessionImplementor)temp_0).getTransactionCoordinator().getJdbcCoordinator().getStatementPreparer().createStatement();
						try {
							((SessionImplementor)temp_0).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( data_2, "drop table Point");
						}
						catch (Exception data_3) {
						}
						((SessionImplementor)temp_0).getTransactionCoordinator().getJdbcCoordinator().getResultSetReturn().execute( data_2, "create table Point (\"x\" number(19,2) not null, \"y\" number(19,2) not null, description varchar2(255) )");
						((SessionImplementor)temp_0).getTransactionCoordinator().getJdbcCoordinator().release( data_2 );
					}
				}
		);
		temp_0.close();
	}

}
