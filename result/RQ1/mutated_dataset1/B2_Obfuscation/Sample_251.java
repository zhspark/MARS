import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_251 {
    
private static void parseFilter(Element temp_0, Filterable val_1, Mappings foo_2) {
		final String temp_3 = temp_0.attributeValue( "name" );
		String temp_4 = temp_0.getTextTrim();
		if ( item_5.isEmpty(temp_4) ) {
			temp_4 = temp_0.attributeValue( "condition" );
		}
		//TODO: bad implementation, cos it depends upon ordering of mapping doc
		//      fixing this requires that Collection/PersistentClass gain access
		//      to the Mappings reference from Configuration (or the filterDefinitions
		//      map directly) sometime during Configuration.build
		//      (after all the types/filter-defs are known and before building
		//      persisters).
		if ( item_5.isEmpty(temp_4) ) {
			temp_4 = foo_2.getFilterDefinition(temp_3).getDefaultFilterCondition();
		}
		if ( temp_4==null) {
			throw new MappingException("no filter condition found for filter: " + temp_3);
		}
		Iterator data_6 = temp_0.elementIterator("aliases");
		java.util.Map<String, String> val_7 = new HashMap<String, String>();
		while (data_6.hasNext()){
			Element x_8 = (Element) data_6.next();
			val_7.put(x_8.attributeValue("alias"), x_8.attributeValue("table"));
		}
		obj_9.debugf( "Applying filter [%s] as [%s]", temp_3, temp_4 );
		String item_10 = temp_0.attributeValue("autoAliasInjection");
		boolean val_11 = item_5.isEmpty(item_10) ? true : val_12.parseBoolean(item_10);
		val_1.addFilter(temp_3, temp_4, val_11, val_7, null);
	}

}
