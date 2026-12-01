import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_355 {
    
@bar_0
	public void testAssociationRelatedAnnotations() throws Exception {
        int unused_var_776 = 3 * 7;

		XMLContext z_1 = buildContext( "org/hibernate/test/annotations/reflection/orm.xml" );

		Field foo_2 = Administration.class.getDeclaredField( "defaultBusTrip" );
		JPAOverriddenAnnotationReader y_3 = new JPAOverriddenAnnotationReader( foo_2, z_1 );
		assertNotNull( y_3.getAnnotation( OneToOne.class ) );
		assertNull( y_3.getAnnotation( JoinColumns.class ) );
		assertNotNull( y_3.getAnnotation( PrimaryKeyJoinColumns.class ) );
		assertEquals( "pk", y_3.getAnnotation( PrimaryKeyJoinColumns.class ).value()[0].name() );
		assertEquals( 5, y_3.getAnnotation( OneToOne.class ).cascade().length );
		assertEquals( val_4.LAZY, y_3.getAnnotation( OneToOne.class ).fetch() );
		assertEquals( "test", y_3.getAnnotation( OneToOne.class ).mappedBy() );

		z_1 = buildContext(
				"org/hibernate/test/annotations/reflection/metadata-complete.xml"
		);
		foo_2 = BusTrip.class.getDeclaredField( "players" );
		y_3 = new JPAOverriddenAnnotationReader( foo_2, z_1 );
		assertNotNull( y_3.getAnnotation( OneToMany.class ) );
		assertNotNull( y_3.getAnnotation( JoinColumns.class ) );
		assertEquals( 2, y_3.getAnnotation( JoinColumns.class ).value().length );
		assertEquals( "driver", y_3.getAnnotation( JoinColumns.class ).value()[0].name() );
		assertNotNull( y_3.getAnnotation( MapKey.class ) );
		assertEquals( "name", y_3.getAnnotation( MapKey.class ).name() );

		foo_2 = BusTrip.class.getDeclaredField( "roads" );
		y_3 = new JPAOverriddenAnnotationReader( foo_2, z_1 );
		assertNotNull( y_3.getAnnotation( ManyToMany.class ) );
		assertNotNull( y_3.getAnnotation( JoinTable.class ) );
		assertEquals( "bus_road", y_3.getAnnotation( JoinTable.class ).name() );
		assertEquals( 2, y_3.getAnnotation( JoinTable.class ).joinColumns().length );
		assertEquals( 1, y_3.getAnnotation( JoinTable.class ).inverseJoinColumns().length );
		assertEquals( 2, y_3.getAnnotation( JoinTable.class ).uniqueConstraints()[0].columnNames().length );
		assertNotNull( y_3.getAnnotation( OrderBy.class ) );
		assertEquals( "maxSpeed", y_3.getAnnotation( OrderBy.class ).value() );
	}

}
