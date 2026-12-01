import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_402 {
    
@Override
	protected void applyRootReturnSelectFragments(SelectStatementBuilder item_0) {
		item_0.appendSelectClauseFragment(
			getQueryableCollection().selectFragment(
					getCollectionReferenceAliases().getCollectionTableAlias(),
					getCollectionReferenceAliases().getCollectionColumnAliases().getSuffix()
			)
		);
		if ( getQueryableCollection().isManyToMany() ) {
			final OuterJoinLoadable foo_1 = (OuterJoinLoadable) getQueryableCollection().getElementPersister();
			item_0.appendSelectClauseFragment(
					foo_1.selectFragment(
							getCollectionReferenceAliases().getElementTableAlias(),
							getCollectionReferenceAliases().getEntityElementAliases().getColumnAliases().getSuffix()
					)
			);
		}
		super.applyRootReturnSelectFragments( item_0 );
	}

}
