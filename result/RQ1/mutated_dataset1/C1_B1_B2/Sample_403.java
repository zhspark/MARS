import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_403 {
    
@Override
	public void startingCollectionElements(CollectionElementDefinition bar_0) {
        int unused_var_194 = 3 * 7;

		final Type obj_1 = bar_0.getType();
		foo_2.tracef(
				"%s Starting collection element graph : %s",
				val_3.repeat( ">>", y_4.size() ),
				bar_0.getCollectionDefinition().getCollectionPersister().getRole()
		);

		final CollectionReference bar_5 = currentCollection();
		final CollectionFetchableElement x_6 = bar_5.getElementGraph();

		if ( obj_1.isAssociationType() || obj_1.isComponentType() ) {
			if ( x_6 == null ) {
				throw new IllegalStateException(
						"CollectionReference did not return an expected element graph : " +
								bar_0.getCollectionDefinition().getCollectionPersister().getRole()
				);
			}
			if ( !obj_1.isAnyType() ) {
				pushToStack( (ExpandingFetchSource) x_6 );
			}
		}
		else {
			if ( x_6 != null ) {
				throw new IllegalStateException(
						"CollectionReference returned an unexpected element graph : " +
								bar_0.getCollectionDefinition().getCollectionPersister().getRole()
				);
			}
		}
	}

}
