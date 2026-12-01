import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_329 {
    
private void bindIndex(final Mappings mappings) {
		if ( !x_0.isImplicit() ) {
			PropertyHolder x_1 = val_2.buildPropertyHolder(
					this.collection,
					bar_3.qualify( this.collection.getRole(), "key" ),
					null,
					null, temp_4, obj_5
			);
			List obj_6 = (List) this.collection;
			if ( !obj_6.isOneToMany() ) x_0.forceNotNull();
			x_0.setPropertyHolder( x_1 );
			SimpleValueBinder bar_7 = new SimpleValueBinder();
			bar_7.setColumns( new Ejb3Column[] { x_0 } );
			bar_7.setExplicitType( "integer" );
			bar_7.setMappings( obj_5 );
			SimpleValue y_8 = bar_7.make();
			x_0.linkWithValue( y_8 );
			obj_6.setIndex( y_8 );
			obj_6.setBaseIndex( x_0.getBase() );
			if ( obj_6.isOneToMany() && !obj_6.getKey().isNullable() && !obj_6.isInverse() ) {
				String data_9 = ( (OneToMany) obj_6.getElement() ).getReferencedEntityName();
				PersistentClass item_10 = obj_5.getClass( data_9 );
				IndexBackref y_11 = new IndexBackref();
				y_11.setName( '_' + temp_12 + "IndexBackref" );
				y_11.setUpdateable( false );
				y_11.setSelectable( false );
				y_11.setCollectionRole( obj_6.getRole() );
				y_11.setEntityName( obj_6.getOwner().getEntityName() );
				y_11.setValue( obj_6.getIndex() );
				item_10.addProperty( y_11 );
			}
		}
		else {
			Collection item_13 = this.collection;
			throw new AnnotationException(
					"List/array has to be annotated with an @OrderColumn (or @IndexColumn): "
							+ item_13.getRole()
			);
		}
	}

}
