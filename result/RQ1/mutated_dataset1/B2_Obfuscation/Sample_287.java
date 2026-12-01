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
		public static ParameterMemento fromRegistration(ParameterRegistrationImplementor temp_0) {
			return new ParameterMemento(
					temp_0.getPosition(),
					temp_0.getName(),
					temp_0.getMode(),
					temp_0.getType(),
					temp_0.getHibernateType()
			);
		}

}
