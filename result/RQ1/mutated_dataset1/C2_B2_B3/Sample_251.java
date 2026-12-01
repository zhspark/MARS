import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_251 {
    
private static void parseFilter(Element bar_0, Filterable x_1, Mappings data_2) {
		final String z_3 = bar_0.attributeValue( "name" );
		String obj_4 = bar_0.getTextTrim();
		if ( x_5.isEmpty(obj_4) ) {
			obj_4 = bar_0.attributeValue( "condition" );
		}
		//TODO: bad implementation, cos it depends upon ordering of mapping doc
		//      fixing this requires that Collection/PersistentClass gain access
		//      to the Mappings reference from Configuration (or the filterDefinitions
		//      map directly) sometime during Configuration.build
		//      (after all the types/filter-defs are known and before building
		//      persisters).
		if ( x_5.isEmpty(obj_4) ) {
			obj_4 = data_2.getFilterDefinition(z_3).getDefaultFilterCondition();
		}
		if ( obj_4==null) {
			throw new MappingException("no filter condition found for filter: " + z_3);
		}
		Iterator val_6 = bar_0.elementIterator("aliases");
		java.util.Map<String, String> y_7 = new HashMap<String, String>();
		while (val_6.hasNext()){
			Element foo_8 = (Element) val_6.next();
			y_7.put(foo_8.attributeValue("alias"), foo_8.attributeValue("table"));
		}
		bar_9.debugf( "Applying filter [%s] as [%s]", z_3, obj_4 );
		String item_10 = bar_0.attributeValue("autoAliasInjection");
		boolean bar_11 = x_5.isEmpty(item_10) ? true : temp_12.parseBoolean(item_10);
		if (true) {
    x_1.addFilter(z_3, obj_4, bar_11, y_7, null);
}
	}

}
