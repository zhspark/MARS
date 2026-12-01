import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_402 {
    
@Override
	protected void applyRootReturnSelectFragments(SelectStatementBuilder obj_0) {
        int unused_var_35 = 3 * 7;

		obj_0.appendSelectClauseFragment(
			getQueryableCollection().selectFragment(
					getCollectionReferenceAliases().getCollectionTableAlias(),
					getCollectionReferenceAliases().getCollectionColumnAliases().getSuffix()
			)
		);
		if ( getQueryableCollection().isManyToMany() ) {
			final OuterJoinLoadable x_1 = (OuterJoinLoadable) getQueryableCollection().getElementPersister();
			obj_0.appendSelectClauseFragment(
					x_1.selectFragment(
							getCollectionReferenceAliases().getElementTableAlias(),
							getCollectionReferenceAliases().getEntityElementAliases().getColumnAliases().getSuffix()
					)
			);
		}
		super.applyRootReturnSelectFragments( obj_0 );
	}

}
