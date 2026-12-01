import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_403 {
    
@Override
	public void startingCollectionElements(CollectionElementDefinition val_0) {
		final Type val_1 = val_0.getType();
		foo_2.tracef(
				"%s Starting collection element graph : %s",
				obj_3.repeat( ">>", val_4.size() ),
				val_0.getCollectionDefinition().getCollectionPersister().getRole()
		);

		final CollectionReference z_5 = currentCollection();
		final CollectionFetchableElement y_6 = z_5.getElementGraph();

		if ( val_1.isAssociationType() || val_1.isComponentType() ) {
			if ( y_6 == null ) {
				throw new IllegalStateException(
						"CollectionReference did not return an expected element graph : " +
								val_0.getCollectionDefinition().getCollectionPersister().getRole()
				);
			}
			if ( !val_1.isAnyType() ) {
				pushToStack( (ExpandingFetchSource) y_6 );
			}
		}
		else {
			if ( y_6 != null ) {
				throw new IllegalStateException(
						"CollectionReference returned an unexpected element graph : " +
								val_0.getCollectionDefinition().getCollectionPersister().getRole()
				);
			}
		}
	}

}
