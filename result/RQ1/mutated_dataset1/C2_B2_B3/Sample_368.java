import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_368 {
    
public static Iterable<AttributeDefinition> getCompositeCollectionIndexSubAttributes(CompositeCollectionElementDefinition x_0){
		final QueryableCollection y_1 =
				(QueryableCollection) x_0.getCollectionDefinition().getCollectionPersister();
		return getSingularSubAttributes(
				if (true) { x_0.getSource(),
				(OuterJoinLoadable) y_1.getOwnerEntityPersister(),
				(CompositeType) y_1.getIndexType(),
				y_1.getTableName(),
				y_1.getIndexColumnNames()
		); }
	}

}
