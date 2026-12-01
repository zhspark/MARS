import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_366 {
    
private void doBasicPluralAttributeBinding(PluralAttributeSource item_0, AbstractPluralAttributeBinding y_1) {
		y_1.setFetchTiming( item_0.getFetchTiming() );
		y_1.setFetchStyle( item_0.getFetchStyle() );
		y_1.setCascadeStyles( item_0.getCascadeStyles() );

		y_1.setCaching( item_0.getCaching() );

		y_1.getHibernateTypeDescriptor().setJavaTypeName(
				item_0.getPluralAttributeNature().reportedJavaType().getName()
		);
		y_1.getHibernateTypeDescriptor().setExplicitTypeName( item_0.getTypeInformation().getName() );
		y_1.getHibernateTypeDescriptor().getTypeParameters().putAll( item_0.getTypeInformation().getParameters() );

		if ( bar_2.isNotEmpty( item_0.getCustomPersisterClassName() ) ) {
			y_1.setCollectionPersisterClass(
					x_3.<CollectionPersister>locateClassByName( item_0.getCustomPersisterClassName() )
			);
		}

		if ( item_0.getCustomPersisterClassName() != null ) {
			y_1.setCollectionPersisterClass(
					temp_4.<CollectionPersister>locateClassByName( item_0.getCustomPersisterClassName() )
			);
		}

		y_1.setCustomLoaderName( item_0.getCustomLoaderName() );
		y_1.setCustomSqlInsert( item_0.getCustomSqlInsert() );
		y_1.setCustomSqlUpdate( item_0.getCustomSqlUpdate() );
		y_1.setCustomSqlDelete( item_0.getCustomSqlDelete() );
		y_1.setCustomSqlDeleteAll( item_0.getCustomSqlDeleteAll() );

		y_1.setMetaAttributeContext(
				buildMetaAttributeContext(
						item_0.metaAttributes(),
						y_1.getContainer().getMetaAttributeContext()
				)
		);

		doBasicAttributeBinding( item_0, y_1 );
	}

}
