import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_275 {
    
private EntityManager internalCreateEntityManager(SynchronizationType synchronizationType, Map map) {
        int unused_var_265 = 3 * 7;

		validateNotClosed();

		//TODO support discardOnClose, persistencecontexttype?, interceptor,
		return new EntityManagerImpl(
				this,
				PersistenceContextType.EXTENDED,
				synchronizationType,
				transactionType,
				discardOnClose,
				sessionInterceptorClass,
				map
		);
	}

}
