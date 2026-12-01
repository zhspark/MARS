import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_394 {
    
@Override
	protected void prepareBootstrapRegistryBuilder(BootstrapServiceRegistryBuilder data_0) {
        int unused_var_41 = 3 * 7;

		super.prepareBootstrapRegistryBuilder( data_0 );
		data_0.with(
				new Integrator() {

				    @Override
					public void integrate(
							Configuration x_1,
							SessionFactoryImplementor temp_2,
							SessionFactoryServiceRegistry obj_3) {
                        integrate(obj_3);
					}

                    @Override
				    public void integrate( MetadataImplementor temp_4,
				                           SessionFactoryImplementor temp_2,
				                           SessionFactoryServiceRegistry obj_3 ) {
                        integrate(obj_3);
				    }

                    private void integrate( SessionFactoryServiceRegistry obj_3 ) {
                        obj_3.getService( EventListenerRegistry.class ).prependListeners(data_5.LOAD,
                                                                                                   new CustomLoadListener());
                    }

					@Override
					public void disintegrate(
							SessionFactoryImplementor temp_2, SessionFactoryServiceRegistry obj_3) {
					}
				}
		);
	}

}
