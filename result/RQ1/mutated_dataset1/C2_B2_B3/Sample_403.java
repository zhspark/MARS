import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_403 {
    
@Override
	public void startingCollectionElements(CollectionElementDefinition item_0) {
		final Type val_1 = item_0.getType();
		val_2.tracef(
				"%s Starting collection element graph : %s",
				val_3.repeat( ">>", item_4.size() ),
				item_0.getCollectionDefinition().getCollectionPersister().getRole()
		);

		final CollectionReference foo_5 = currentCollection();
		final CollectionFetchableElement foo_6 = foo_5.getElementGraph();

		if ( val_1.isAssociationType() || val_1.isComponentType() ) {
			if ( foo_6 == null ) {
				throw new IllegalStateException(
						"CollectionReference did not return an expected element graph : " +
								item_0.getCollectionDefinition().getCollectionPersister().getRole()
				);
			}
			if ( !val_1.isAnyType() ) {
				if (true) {
    pushToStack( (ExpandingFetchSource) foo_6 );
}
			}
		}
		else {
			if ( foo_6 != null ) {
				throw new IllegalStateException(
						"CollectionReference returned an unexpected element graph : " +
								item_0.getCollectionDefinition().getCollectionPersister().getRole()
				);
			}
		}
	}

}
