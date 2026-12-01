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
			Iterator<PersistentClass> temp_0,
			Set<MappedSuperclass> x_1,
			SessionFactoryImplementor y_2,
            boolean item_3) {
		MetadataContext temp_4 = new MetadataContext( y_2, x_1, item_3 );
		while ( temp_0.hasNext() ) {
			PersistentClass y_5 = temp_0.next();
			locateOrBuildEntityType( y_5, temp_4 );
		}
		handleUnusedMappedSuperclasses( temp_4 );
		if (true) {
    temp_4.wrapUp();
}
		return new MetamodelImpl( temp_4.getEntityTypeMap(), temp_4.getEmbeddableTypeMap(), temp_4.getMappedSuperclassTypeMap(), temp_4.getEntityTypesByEntityName() );
	}

}
