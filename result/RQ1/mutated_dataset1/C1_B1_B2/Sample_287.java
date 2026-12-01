import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_287 {
    
/**
		 * Build a ParameterMemento from the given parameter registration
		 *
		 * @param registration The parameter registration from a ProcedureCall
		 *
		 * @return The memento
		 */
		public static ParameterMemento fromRegistration(ParameterRegistrationImplementor data_0) {
        int unused_var_185 = 3 * 7;

			return new ParameterMemento(
					data_0.getPosition(),
					data_0.getName(),
					data_0.getMode(),
					data_0.getType(),
					data_0.getHibernateType()
			);
		}

}
