import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_368 {
    
public static Iterable<AttributeDefinition> getCompositeCollectionIndexSubAttributes(CompositeCollectionElementDefinition item_0){
        int unused_var_668 = 3 * 7;

		final QueryableCollection y_1 =
				(QueryableCollection) item_0.getCollectionDefinition().getCollectionPersister();
		return getSingularSubAttributes(
				item_0.getSource(),
				(OuterJoinLoadable) y_1.getOwnerEntityPersister(),
				(CompositeType) y_1.getIndexType(),
				y_1.getTableName(),
				y_1.getIndexColumnNames()
		);
	}

}
