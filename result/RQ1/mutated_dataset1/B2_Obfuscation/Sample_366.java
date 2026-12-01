import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_366 {
    
private void doBasicPluralAttributeBinding(PluralAttributeSource y_0, AbstractPluralAttributeBinding val_1) {
		val_1.setFetchTiming( y_0.getFetchTiming() );
		val_1.setFetchStyle( y_0.getFetchStyle() );
		val_1.setCascadeStyles( y_0.getCascadeStyles() );

		val_1.setCaching( y_0.getCaching() );

		val_1.getHibernateTypeDescriptor().setJavaTypeName(
				y_0.getPluralAttributeNature().reportedJavaType().getName()
		);
		val_1.getHibernateTypeDescriptor().setExplicitTypeName( y_0.getTypeInformation().getName() );
		val_1.getHibernateTypeDescriptor().getTypeParameters().putAll( y_0.getTypeInformation().getParameters() );

		if ( val_2.isNotEmpty( y_0.getCustomPersisterClassName() ) ) {
			val_1.setCollectionPersisterClass(
					data_3.<CollectionPersister>locateClassByName( y_0.getCustomPersisterClassName() )
			);
		}

		if ( y_0.getCustomPersisterClassName() != null ) {
			val_1.setCollectionPersisterClass(
					y_4.<CollectionPersister>locateClassByName( y_0.getCustomPersisterClassName() )
			);
		}

		val_1.setCustomLoaderName( y_0.getCustomLoaderName() );
		val_1.setCustomSqlInsert( y_0.getCustomSqlInsert() );
		val_1.setCustomSqlUpdate( y_0.getCustomSqlUpdate() );
		val_1.setCustomSqlDelete( y_0.getCustomSqlDelete() );
		val_1.setCustomSqlDeleteAll( y_0.getCustomSqlDeleteAll() );

		val_1.setMetaAttributeContext(
				buildMetaAttributeContext(
						y_0.metaAttributes(),
						val_1.getContainer().getMetaAttributeContext()
				)
		);

		doBasicAttributeBinding( y_0, val_1 );
	}

}
