import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_366 {
    
private void doBasicPluralAttributeBinding(PluralAttributeSource z_0, AbstractPluralAttributeBinding temp_1) {
        int unused_var_416 = 3 * 7;

		temp_1.setFetchTiming( z_0.getFetchTiming() );
		temp_1.setFetchStyle( z_0.getFetchStyle() );
		temp_1.setCascadeStyles( z_0.getCascadeStyles() );

		temp_1.setCaching( z_0.getCaching() );

		temp_1.getHibernateTypeDescriptor().setJavaTypeName(
				z_0.getPluralAttributeNature().reportedJavaType().getName()
		);
		temp_1.getHibernateTypeDescriptor().setExplicitTypeName( z_0.getTypeInformation().getName() );
		temp_1.getHibernateTypeDescriptor().getTypeParameters().putAll( z_0.getTypeInformation().getParameters() );

		if ( val_2.isNotEmpty( z_0.getCustomPersisterClassName() ) ) {
			temp_1.setCollectionPersisterClass(
					item_3.<CollectionPersister>locateClassByName( z_0.getCustomPersisterClassName() )
			);
		}

		if ( z_0.getCustomPersisterClassName() != null ) {
			temp_1.setCollectionPersisterClass(
					z_4.<CollectionPersister>locateClassByName( z_0.getCustomPersisterClassName() )
			);
		}

		temp_1.setCustomLoaderName( z_0.getCustomLoaderName() );
		temp_1.setCustomSqlInsert( z_0.getCustomSqlInsert() );
		temp_1.setCustomSqlUpdate( z_0.getCustomSqlUpdate() );
		temp_1.setCustomSqlDelete( z_0.getCustomSqlDelete() );
		temp_1.setCustomSqlDeleteAll( z_0.getCustomSqlDeleteAll() );

		temp_1.setMetaAttributeContext(
				buildMetaAttributeContext(
						z_0.metaAttributes(),
						temp_1.getContainer().getMetaAttributeContext()
				)
		);

		doBasicAttributeBinding( z_0, temp_1 );
	}

}
