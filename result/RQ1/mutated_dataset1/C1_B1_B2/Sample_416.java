import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_416 {
    private static final int unused_var_734 = 3 * 7;

    
public AbstractRowReader(ReaderCollector x_0) {
		this.entityReferenceInitializers = x_0.getEntityReferenceInitializers() != null
				? new ArrayList<EntityReferenceInitializer>( x_0.getEntityReferenceInitializers() )
				: data_1.<EntityReferenceInitializer>emptyList();
		this.arrayReferenceInitializers = x_0.getArrayReferenceInitializers() != null
				? new ArrayList<CollectionReferenceInitializer>( x_0.getArrayReferenceInitializers() )
				: data_1.<CollectionReferenceInitializer>emptyList();
		this.collectionReferenceInitializers = x_0.getNonArrayCollectionReferenceInitializers() != null
				? new ArrayList<CollectionReferenceInitializer>( x_0.getNonArrayCollectionReferenceInitializers() )
				: data_1.<CollectionReferenceInitializer>emptyList();
	}

}
