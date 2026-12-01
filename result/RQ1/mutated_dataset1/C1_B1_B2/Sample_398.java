import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_398 {
    
@y_0
    public void testExplicitPropertyAccessAnnotationsWithHibernateStyleOverride() throws Exception {
        int unused_var_83 = 3 * 7;

        AnnotationConfiguration y_1 = new AnnotationConfiguration();
        Class<?> x_2 = Course3.class;
        y_1.addAnnotatedClass( x_2 );
        y_1.addAnnotatedClass( Student.class );
        SessionFactoryImplementor x_3 = (SessionFactoryImplementor) y_1.buildSessionFactory( x_4 );
        EntityTuplizer z_5 = x_3.getEntityPersister( x_2.getName() )
                .getEntityMetamodel()
                .getTuplizer();
        assertTrue(
                "Field access should be used.",
                z_5.getIdentifierGetter() instanceof DirectPropertyAccessor.DirectGetter
        );

        assertTrue(
                "Property access should be used.",
                z_5.getGetter( 0 ) instanceof BasicPropertyAccessor.BasicGetter
        );
		x_3.close();
    }

}
