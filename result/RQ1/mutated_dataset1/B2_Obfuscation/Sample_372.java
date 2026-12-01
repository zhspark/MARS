import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_372 {
    
@Override
	public final String getElementText() throws XMLStreamException {
		XMLEvent bar_0 = this.previousEvent;
		if (bar_0 == null) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text, element was null");
		}
		if (!bar_0.isStartElement()) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text", bar_0.getLocation());
		}

		final StringBuilder y_1 = new StringBuilder();
		while (!bar_0.isEndDocument()) {
			switch (bar_0.getEventType()) {
				case item_2.CHARACTERS:
				case item_2.SPACE:
				case item_2.CDATA: {
					final Characters obj_3 = bar_0.asCharacters();
					y_1.append(obj_3.getData());
					break;
				}
				case item_2.ENTITY_REFERENCE: {
					final EntityReference data_4 = (EntityReference)bar_0;
					final EntityDeclaration y_5 = data_4.getDeclaration();
					y_1.append(y_5.getReplacementText());
					break;
				}
				case item_2.COMMENT:
				case item_2.PROCESSING_INSTRUCTION: {
					//Ignore
					break;
				}
				default: {
					throw new XMLStreamException("Unexpected event type '" + data_6.getEventName(bar_0.getEventType()) + "' encountered. Found event: " + bar_0, bar_0.getLocation());
				}
			}

			bar_0 = this.nextEvent();
		}

		return y_1.toString();
	}

}
