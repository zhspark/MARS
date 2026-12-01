import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_275 {
    
private EntityManager internalCreateEntityManager(SynchronizationType z_0, Map z_1) {
		validateNotClosed();

		//TODO support discardOnClose, persistencecontexttype?, interceptor,
		return new EntityManagerImpl(
				this,
				val_2.EXTENDED,
				z_0,
				val_3,
				data_4,
				data_5,
				z_1
		);
	}

}
