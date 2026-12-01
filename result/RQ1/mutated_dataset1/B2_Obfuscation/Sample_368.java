import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_368 {
    
public static Iterable<AttributeDefinition> getCompositeCollectionIndexSubAttributes(CompositeCollectionElementDefinition y_0){
		final QueryableCollection data_1 =
				(QueryableCollection) y_0.getCollectionDefinition().getCollectionPersister();
		return getSingularSubAttributes(
				y_0.getSource(),
				(OuterJoinLoadable) data_1.getOwnerEntityPersister(),
				(CompositeType) data_1.getIndexType(),
				data_1.getTableName(),
				data_1.getIndexColumnNames()
		);
	}

}
