import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_391 {
    
private void addTransactionFactories(StrategySelectorImpl x_0) {
		x_0.registerStrategyImplementor( TransactionFactory.class, foo_1.SHORT_NAME, JdbcTransactionFactory.class );
		x_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.JDBCTransactionFactory", JdbcTransactionFactory.class );

		x_0.registerStrategyImplementor( TransactionFactory.class, temp_2.SHORT_NAME, JtaTransactionFactory.class );
		x_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.JTATransactionFactory", JtaTransactionFactory.class );

		x_0.registerStrategyImplementor( TransactionFactory.class, val_3.SHORT_NAME, CMTTransactionFactory.class );
		x_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.CMTTransactionFactory", CMTTransactionFactory.class );
	}

}
