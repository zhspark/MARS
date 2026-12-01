import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_329 {
    
private void bindIndex(final Mappings z_0) {
		if ( !val_1.isImplicit() ) {
			PropertyHolder x_2 = y_3.buildPropertyHolder(
					this.collection,
					val_4.qualify( this.collection.getRole(), "key" ),
					null,
					null, bar_5, z_0
			);
			List foo_6 = (List) this.collection;
			if ( !foo_6.isOneToMany() ) val_1.forceNotNull();
			val_1.setPropertyHolder( x_2 );
			SimpleValueBinder item_7 = new SimpleValueBinder();
			item_7.setColumns( new Ejb3Column[] { val_1 } );
			item_7.setExplicitType( "integer" );
			item_7.setMappings( z_0 );
			SimpleValue bar_8 = item_7.make();
			val_1.linkWithValue( bar_8 );
			foo_6.setIndex( bar_8 );
			foo_6.setBaseIndex( val_1.getBase() );
			if ( foo_6.isOneToMany() && !foo_6.getKey().isNullable() && !foo_6.isInverse() ) {
				String z_9 = ( (OneToMany) foo_6.getElement() ).getReferencedEntityName();
				PersistentClass data_10 = z_0.getClass( z_9 );
				IndexBackref foo_11 = new IndexBackref();
				foo_11.setName( '_' + z_12 + "IndexBackref" );
				foo_11.setUpdateable( false );
				foo_11.setSelectable( false );
				foo_11.setCollectionRole( foo_6.getRole() );
				foo_11.setEntityName( foo_6.getOwner().getEntityName() );
				foo_11.setValue( foo_6.getIndex() );
				data_10.addProperty( foo_11 );
			}
		}
		else {
			Collection foo_13 = this.collection;
			throw new AnnotationException(
					"List/array has to be annotated with an @OrderColumn (or @IndexColumn): "
							+ foo_13.getRole()
			);
		}
	}

}
