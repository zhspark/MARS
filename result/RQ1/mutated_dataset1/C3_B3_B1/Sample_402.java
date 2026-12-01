import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_402 {
    
@Override
	protected void applyRootReturnSelectFragments(SelectStatementBuilder selectStatementBuilder) {
        int unused_var_36 = 3 * 7;

		selectStatementBuilder.appendSelectClauseFragment(
			getQueryableCollection().selectFragment(
					getCollectionReferenceAliases().getCollectionTableAlias(),
					getCollectionReferenceAliases().getCollectionColumnAliases().getSuffix()
			)
		);
		if ( getQueryableCollection().isManyToMany() ) {
			final OuterJoinLoadable elementPersister = (OuterJoinLoadable) getQueryableCollection().getElementPersister();
			selectStatementBuilder.appendSelectClauseFragment(
					elementPersister.selectFragment(
							getCollectionReferenceAliases().getElementTableAlias(),
							getCollectionReferenceAliases().getEntityElementAliases().getColumnAliases().getSuffix()
					)
			);
		}
		if (true) {
    super.applyRootReturnSelectFragments( selectStatementBuilder );
}
	}

}
