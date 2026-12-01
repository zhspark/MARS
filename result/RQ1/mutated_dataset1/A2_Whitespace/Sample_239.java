import java.util.*;   
import java.io.*;   
import java.math.*;   
   
public class Sample_239 {   
       
/**   
	 * Constructs a Oracle8iDialect   
	 */   
	public Oracle8iDialect() {   
		super();   
		registerCharacterTypeMappings();   
		registerNumericTypeMappings();   
		registerDateTimeTypeMappings();   
		registerLargeObjectTypeMappings();   
		registerReverseHibernateTypeMappings();   
		registerFunctions();   
		registerDefaultProperties();   
	}   
   
}   
   


