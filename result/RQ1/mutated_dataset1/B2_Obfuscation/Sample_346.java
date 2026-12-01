import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_346 {
    
/**
	 * Build the metamodel using the information from the collection of Hibernate
	 * {@link PersistentClass} models as well as the Hibernate {@link org.hibernate.SessionFactory}.
	 *
	 * @param persistentClasses Iterator over the Hibernate (config-time) metamodel
	 * @param mappedSuperclasses All known MappedSuperclasses
	 * @param sessionFactory The Hibernate session factory.
     * @param ignoreUnsupported ignore unsupported/unknown annotations (like @Any)
	 *
	 * @return The built metamodel
	 */
	public static MetamodelImpl buildMetamodel(
			Iterator<PersistentClass> data_0,
			Set<MappedSuperclass> data_1,
			SessionFactoryImplementor item_2,
            boolean y_3) {
		MetadataContext foo_4 = new MetadataContext( item_2, data_1, y_3 );
		while ( data_0.hasNext() ) {
			PersistentClass data_5 = data_0.next();
			locateOrBuildEntityType( data_5, foo_4 );
		}
		handleUnusedMappedSuperclasses( foo_4 );
		foo_4.wrapUp();
		return new MetamodelImpl( foo_4.getEntityTypeMap(), foo_4.getEmbeddableTypeMap(), foo_4.getMappedSuperclassTypeMap(), foo_4.getEntityTypesByEntityName() );
	}

}
