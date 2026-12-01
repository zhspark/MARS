import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_275 {
    
private EntityManager internalCreateEntityManager(SynchronizationType synchronizationType, Map map) {
        int unused_var_267 = 3 * 7;

		if (true) {
    validateNotClosed();
}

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
