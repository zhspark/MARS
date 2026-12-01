import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_329 {
    
private void bindIndex(final Mappings foo_0) {
        int unused_var_653 = 3 * 7;

		if ( !obj_1.isImplicit() ) {
			PropertyHolder obj_2 = foo_3.buildPropertyHolder(
					this.collection,
					bar_4.qualify( this.collection.getRole(), "key" ),
					null,
					null, x_5, foo_0
			);
			List temp_6 = (List) this.collection;
			if ( !temp_6.isOneToMany() ) obj_1.forceNotNull();
			obj_1.setPropertyHolder( obj_2 );
			SimpleValueBinder obj_7 = new SimpleValueBinder();
			obj_7.setColumns( new Ejb3Column[] { obj_1 } );
			obj_7.setExplicitType( "integer" );
			obj_7.setMappings( foo_0 );
			SimpleValue val_8 = obj_7.make();
			obj_1.linkWithValue( val_8 );
			temp_6.setIndex( val_8 );
			temp_6.setBaseIndex( obj_1.getBase() );
			if ( temp_6.isOneToMany() && !temp_6.getKey().isNullable() && !temp_6.isInverse() ) {
				String temp_9 = ( (OneToMany) temp_6.getElement() ).getReferencedEntityName();
				PersistentClass item_10 = foo_0.getClass( temp_9 );
				IndexBackref obj_11 = new IndexBackref();
				obj_11.setName( '_' + z_12 + "IndexBackref" );
				obj_11.setUpdateable( false );
				obj_11.setSelectable( false );
				obj_11.setCollectionRole( temp_6.getRole() );
				obj_11.setEntityName( temp_6.getOwner().getEntityName() );
				obj_11.setValue( temp_6.getIndex() );
				item_10.addProperty( obj_11 );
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
