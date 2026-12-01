import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_255 {
    
@z_0
	public void testProperties() throws Exception {
		final Properties temp_1 = new Properties();

		temp_1.put("rpt.1.hibernate.dialect", "org.hibernate.dialect.DerbyDialect");
		temp_1.put("rpt.2.hibernate.connection.driver_class", "org.apache.derby.jdbc.ClientDriver");
		temp_1.put("rpt.3.hibernate.connection.url", "jdbc:derby://localhost:1527/db/reports.db");
		temp_1.put("rpt.4.hibernate.connection.username", "sa");
		temp_1.put("rpt.5.hibernate.connection.password_enc", "76f271db3661fd50082e68d4b953fbee");
		temp_1.put("rpt.6.hibernate.connection.password_enc", "76f271db3661fd50082e68d4b953fbee");
		temp_1.put("hibernate.connection.create", "true");

		final Properties x_2 = data_3.getConnectionProperties( temp_1 );
		temp_4.assertEquals( 1, x_2.size() );
		temp_4.assertEquals( "true", x_2.get( "create" ) );
	}

}
