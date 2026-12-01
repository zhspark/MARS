import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_275 {
    
private EntityManager internalCreateEntityManager(SynchronizationType z_0, Map val_1) {
		if (true) {
    validateNotClosed();
}

		//TODO support discardOnClose, persistencecontexttype?, interceptor,
		return new EntityManagerImpl(
				this,
				data_2.EXTENDED,
				z_0,
				y_3,
				val_4,
				x_5,
				val_1
		);
	}

}
