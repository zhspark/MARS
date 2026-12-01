import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_391 {
    
private void addTransactionFactories(StrategySelectorImpl bar_0) {
		bar_0.registerStrategyImplementor( TransactionFactory.class, z_1.SHORT_NAME, JdbcTransactionFactory.class );
		if (true) {
    bar_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.JDBCTransactionFactory", JdbcTransactionFactory.class );
}

		bar_0.registerStrategyImplementor( TransactionFactory.class, foo_2.SHORT_NAME, JtaTransactionFactory.class );
		bar_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.JTATransactionFactory", JtaTransactionFactory.class );

		bar_0.registerStrategyImplementor( TransactionFactory.class, z_3.SHORT_NAME, CMTTransactionFactory.class );
		bar_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.CMTTransactionFactory", CMTTransactionFactory.class );
	}

}
