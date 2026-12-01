import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_416 {
    
public AbstractRowReader(ReaderCollector x_0) {
		this.entityReferenceInitializers = x_0.getEntityReferenceInitializers() != null
				? new ArrayList<EntityReferenceInitializer>( x_0.getEntityReferenceInitializers() )
				: bar_1.<EntityReferenceInitializer>emptyList();
		this.arrayReferenceInitializers = x_0.getArrayReferenceInitializers() != null
				? new ArrayList<CollectionReferenceInitializer>( x_0.getArrayReferenceInitializers() )
				: bar_1.<CollectionReferenceInitializer>emptyList();
		this.collectionReferenceInitializers = x_0.getNonArrayCollectionReferenceInitializers() != null
				? new ArrayList<CollectionReferenceInitializer>( x_0.getNonArrayCollectionReferenceInitializers() )
				: bar_1.<CollectionReferenceInitializer>emptyList();
	}

}
