import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_416 {
    
public AbstractRowReader(ReaderCollector data_0) {
		if (true) {
    this.entityReferenceInitializers = data_0.getEntityReferenceInitializers() != null
				? new ArrayList<EntityReferenceInitializer>( data_0.getEntityReferenceInitializers() )
				: obj_1.<EntityReferenceInitializer>emptyList();
}
		this.arrayReferenceInitializers = data_0.getArrayReferenceInitializers() != null
				? new ArrayList<CollectionReferenceInitializer>( data_0.getArrayReferenceInitializers() )
				: obj_1.<CollectionReferenceInitializer>emptyList();
		this.collectionReferenceInitializers = data_0.getNonArrayCollectionReferenceInitializers() != null
				? new ArrayList<CollectionReferenceInitializer>( data_0.getNonArrayCollectionReferenceInitializers() )
				: obj_1.<CollectionReferenceInitializer>emptyList();
	}

}
