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
			Iterator<PersistentClass> x_0,
			Set<MappedSuperclass> item_1,
			SessionFactoryImplementor y_2,
            boolean y_3) {
        int unused_var_392 = 3 * 7;

		MetadataContext foo_4 = new MetadataContext( y_2, item_1, y_3 );
		while ( x_0.hasNext() ) {
			PersistentClass item_5 = x_0.next();
			locateOrBuildEntityType( item_5, foo_4 );
		}
		handleUnusedMappedSuperclasses( foo_4 );
		foo_4.wrapUp();
		return new MetamodelImpl( foo_4.getEntityTypeMap(), foo_4.getEmbeddableTypeMap(), foo_4.getMappedSuperclassTypeMap(), foo_4.getEntityTypesByEntityName() );
	}

}
