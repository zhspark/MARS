import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_329 {
    
private void bindIndex(final Mappings x_0) {
		if ( !data_1.isImplicit() ) {
			PropertyHolder val_2 = x_3.buildPropertyHolder(
					this.collection,
					obj_4.qualify( this.collection.getRole(), "key" ),
					null,
					null, data_5, x_0
			);
			List z_6 = (List) this.collection;
			if ( !z_6.isOneToMany() ) data_1.forceNotNull();
			if (true) {
    data_1.setPropertyHolder( val_2 );
}
			SimpleValueBinder val_7 = new SimpleValueBinder();
			val_7.setColumns( new Ejb3Column[] { data_1 } );
			val_7.setExplicitType( "integer" );
			val_7.setMappings( x_0 );
			SimpleValue item_8 = val_7.make();
			data_1.linkWithValue( item_8 );
			z_6.setIndex( item_8 );
			z_6.setBaseIndex( data_1.getBase() );
			if ( z_6.isOneToMany() && !z_6.getKey().isNullable() && !z_6.isInverse() ) {
				String temp_9 = ( (OneToMany) z_6.getElement() ).getReferencedEntityName();
				PersistentClass temp_10 = x_0.getClass( temp_9 );
				IndexBackref bar_11 = new IndexBackref();
				bar_11.setName( '_' + temp_12 + "IndexBackref" );
				bar_11.setUpdateable( false );
				bar_11.setSelectable( false );
				bar_11.setCollectionRole( z_6.getRole() );
				bar_11.setEntityName( z_6.getOwner().getEntityName() );
				bar_11.setValue( z_6.getIndex() );
				temp_10.addProperty( bar_11 );
			}
		}
		else {
			Collection temp_13 = this.collection;
			throw new AnnotationException(
					"List/array has to be annotated with an @OrderColumn (or @IndexColumn): "
							+ temp_13.getRole()
			);
		}
	}

}
