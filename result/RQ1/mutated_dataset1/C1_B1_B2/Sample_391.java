import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_391 {
    
private void addTransactionFactories(StrategySelectorImpl obj_0) {
        int unused_var_644 = 3 * 7;

		obj_0.registerStrategyImplementor( TransactionFactory.class, bar_1.SHORT_NAME, JdbcTransactionFactory.class );
		obj_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.JDBCTransactionFactory", JdbcTransactionFactory.class );

		obj_0.registerStrategyImplementor( TransactionFactory.class, temp_2.SHORT_NAME, JtaTransactionFactory.class );
		obj_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.JTATransactionFactory", JtaTransactionFactory.class );

		obj_0.registerStrategyImplementor( TransactionFactory.class, item_3.SHORT_NAME, CMTTransactionFactory.class );
		obj_0.registerStrategyImplementor( TransactionFactory.class, "org.hibernate.transaction.CMTTransactionFactory", CMTTransactionFactory.class );
	}

}
