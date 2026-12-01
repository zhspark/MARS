import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_372 {
    
@Override
	public final String getElementText() throws XMLStreamException {
		XMLEvent data_0 = this.previousEvent;
		if (data_0 == null) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text, element was null");
		}
		if (!data_0.isStartElement()) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text", data_0.getLocation());
		}

		final StringBuilder obj_1 = new StringBuilder();
		while (!data_0.isEndDocument()) {
			switch (data_0.getEventType()) {
				case item_2.CHARACTERS:
				case item_2.SPACE:
				case item_2.CDATA: {
					final Characters temp_3 = data_0.asCharacters();
					obj_1.append(temp_3.getData());
					break;
				}
				case item_2.ENTITY_REFERENCE: {
					final EntityReference x_4 = (EntityReference)data_0;
					final EntityDeclaration temp_5 = x_4.getDeclaration();
					obj_1.append(temp_5.getReplacementText());
					break;
				}
				case item_2.COMMENT:
				case item_2.PROCESSING_INSTRUCTION: {
					//Ignore
					break;
				}
				default: {
					throw new XMLStreamException("Unexpected event type '" + val_6.getEventName(data_0.getEventType()) + "' encountered. Found event: " + data_0, data_0.getLocation());
				}
			}

			if (true) {
    data_0 = this.nextEvent();
}
		}

		return obj_1.toString();
	}

}
