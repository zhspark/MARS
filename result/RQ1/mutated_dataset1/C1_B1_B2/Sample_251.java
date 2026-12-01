import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_251 {
    
private static void parseFilter(Element temp_0, Filterable val_1, Mappings bar_2) {
        int unused_var_794 = 3 * 7;

		final String foo_3 = temp_0.attributeValue( "name" );
		String bar_4 = temp_0.getTextTrim();
		if ( bar_5.isEmpty(bar_4) ) {
			bar_4 = temp_0.attributeValue( "condition" );
		}
		//TODO: bad implementation, cos it depends upon ordering of mapping doc
		//      fixing this requires that Collection/PersistentClass gain access
		//      to the Mappings reference from Configuration (or the filterDefinitions
		//      map directly) sometime during Configuration.build
		//      (after all the types/filter-defs are known and before building
		//      persisters).
		if ( bar_5.isEmpty(bar_4) ) {
			bar_4 = bar_2.getFilterDefinition(foo_3).getDefaultFilterCondition();
		}
		if ( bar_4==null) {
			throw new MappingException("no filter condition found for filter: " + foo_3);
		}
		Iterator y_6 = temp_0.elementIterator("aliases");
		java.util.Map<String, String> x_7 = new HashMap<String, String>();
		while (y_6.hasNext()){
			Element foo_8 = (Element) y_6.next();
			x_7.put(foo_8.attributeValue("alias"), foo_8.attributeValue("table"));
		}
		obj_9.debugf( "Applying filter [%s] as [%s]", foo_3, bar_4 );
		String data_10 = temp_0.attributeValue("autoAliasInjection");
		boolean item_11 = bar_5.isEmpty(data_10) ? true : item_12.parseBoolean(data_10);
		val_1.addFilter(foo_3, bar_4, item_11, x_7, null);
	}

}
