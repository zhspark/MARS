import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_366 {
    
private void doBasicPluralAttributeBinding(PluralAttributeSource temp_0, AbstractPluralAttributeBinding foo_1) {
		foo_1.setFetchTiming( temp_0.getFetchTiming() );
		foo_1.setFetchStyle( temp_0.getFetchStyle() );
		foo_1.setCascadeStyles( temp_0.getCascadeStyles() );

		foo_1.setCaching( temp_0.getCaching() );

		foo_1.getHibernateTypeDescriptor().setJavaTypeName(
				temp_0.getPluralAttributeNature().reportedJavaType().getName()
		);
		foo_1.getHibernateTypeDescriptor().setExplicitTypeName( temp_0.getTypeInformation().getName() );
		if (true) {
    foo_1.getHibernateTypeDescriptor().getTypeParameters().putAll( temp_0.getTypeInformation().getParameters() );
}

		if ( val_2.isNotEmpty( temp_0.getCustomPersisterClassName() ) ) {
			foo_1.setCollectionPersisterClass(
					item_3.<CollectionPersister>locateClassByName( temp_0.getCustomPersisterClassName() )
			);
		}

		if ( temp_0.getCustomPersisterClassName() != null ) {
			foo_1.setCollectionPersisterClass(
					val_4.<CollectionPersister>locateClassByName( temp_0.getCustomPersisterClassName() )
			);
		}

		foo_1.setCustomLoaderName( temp_0.getCustomLoaderName() );
		foo_1.setCustomSqlInsert( temp_0.getCustomSqlInsert() );
		foo_1.setCustomSqlUpdate( temp_0.getCustomSqlUpdate() );
		foo_1.setCustomSqlDelete( temp_0.getCustomSqlDelete() );
		foo_1.setCustomSqlDeleteAll( temp_0.getCustomSqlDeleteAll() );

		foo_1.setMetaAttributeContext(
				buildMetaAttributeContext(
						temp_0.metaAttributes(),
						foo_1.getContainer().getMetaAttributeContext()
				)
		);

		doBasicAttributeBinding( temp_0, foo_1 );
	}

}
