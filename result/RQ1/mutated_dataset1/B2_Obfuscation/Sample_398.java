import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_398 {
    
@bar_0
    public void testExplicitPropertyAccessAnnotationsWithHibernateStyleOverride() throws Exception {
        AnnotationConfiguration val_1 = new AnnotationConfiguration();
        Class<?> val_2 = Course3.class;
        val_1.addAnnotatedClass( val_2 );
        val_1.addAnnotatedClass( Student.class );
        SessionFactoryImplementor foo_3 = (SessionFactoryImplementor) val_1.buildSessionFactory( item_4 );
        EntityTuplizer item_5 = foo_3.getEntityPersister( val_2.getName() )
                .getEntityMetamodel()
                .getTuplizer();
        assertTrue(
                "Field access should be used.",
                item_5.getIdentifierGetter() instanceof DirectPropertyAccessor.DirectGetter
        );

        assertTrue(
                "Property access should be used.",
                item_5.getGetter( 0 ) instanceof BasicPropertyAccessor.BasicGetter
        );
		foo_3.close();
    }

}
