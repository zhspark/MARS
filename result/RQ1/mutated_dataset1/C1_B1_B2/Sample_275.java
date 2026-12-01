import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_275 {
    
private EntityManager internalCreateEntityManager(SynchronizationType y_0, Map item_1) {
        int unused_var_266 = 3 * 7;

		validateNotClosed();

		//TODO support discardOnClose, persistencecontexttype?, interceptor,
		return new EntityManagerImpl(
				this,
				x_2.EXTENDED,
				y_0,
				x_3,
				obj_4,
				foo_5,
				item_1
		);
	}

}
