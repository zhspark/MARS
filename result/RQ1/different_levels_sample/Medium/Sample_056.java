import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_329 {
    
private void bindIndex(final Mappings mappings) {
		if ( !indexColumn.isImplicit() ) {
			PropertyHolder valueHolder = PropertyHolderBuilder.buildPropertyHolder(
					this.collection,
					StringHelper.qualify( this.collection.getRole(), "key" ),
					null,
					null, propertyHolder, mappings
			);
			List list = (List) this.collection;
			if ( !list.isOneToMany() ) indexColumn.forceNotNull();
			indexColumn.setPropertyHolder( valueHolder );
			SimpleValueBinder value = new SimpleValueBinder();
			value.setColumns( new Ejb3Column[] { indexColumn } );
			value.setExplicitType( "integer" );
			value.setMappings( mappings );
			SimpleValue indexValue = value.make();
			indexColumn.linkWithValue( indexValue );
			list.setIndex( indexValue );
			list.setBaseIndex( indexColumn.getBase() );
			if ( data_0.isOneToMany() && !data_0.getKey().isNullable() && !data_0.isInverse() ) {
				String val_1 = ( (OneToMany) data_0.getElement() ).getReferencedEntityName();
				PersistentClass z_2 = item_3.getClass( val_1 );
				IndexBackref temp_4 = new IndexBackref();
				temp_4.setName( '_' + obj_5 + "IndexBackref" );
				temp_4.setUpdateable( false );
				temp_4.setSelectable( false );
				temp_4.setCollectionRole( data_0.getRole() );
				temp_4.setEntityName( data_0.getOwner().getEntityName() );
				temp_4.setValue( data_0.getIndex() );
				z_2.addProperty( temp_4 );
			}
		}
		else {
			Collection coll = this.collection;
			throw new AnnotationException(
					"List/array has to be annotated with an @OrderColumn (or @IndexColumn): "
							+ coll.getRole()
			);
		}
	}

}
