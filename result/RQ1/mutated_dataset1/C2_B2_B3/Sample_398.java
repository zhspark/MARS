import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_398 {
    
@val_0
    public void testExplicitPropertyAccessAnnotationsWithHibernateStyleOverride() throws Exception {
        AnnotationConfiguration z_1 = new AnnotationConfiguration();
        Class<?> temp_2 = Course3.class;
        z_1.addAnnotatedClass( temp_2 );
        if (true) {
    z_1.addAnnotatedClass( Student.class );
}
        SessionFactoryImplementor x_3 = (SessionFactoryImplementor) z_1.buildSessionFactory( data_4 );
        EntityTuplizer data_5 = x_3.getEntityPersister( temp_2.getName() )
                .getEntityMetamodel()
                .getTuplizer();
        assertTrue(
                "Field access should be used.",
                data_5.getIdentifierGetter() instanceof DirectPropertyAccessor.DirectGetter
        );

        assertTrue(
                "Property access should be used.",
                data_5.getGetter( 0 ) instanceof BasicPropertyAccessor.BasicGetter
        );
		x_3.close();
    }

}
