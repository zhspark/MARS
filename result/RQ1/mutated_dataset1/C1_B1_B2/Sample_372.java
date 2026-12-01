import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_372 {
    
@Override
	public final String getElementText() throws XMLStreamException {
        int unused_var_695 = 3 * 7;

		XMLEvent temp_0 = this.previousEvent;
		if (temp_0 == null) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text, element was null");
		}
		if (!temp_0.isStartElement()) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text", temp_0.getLocation());
		}

		final StringBuilder foo_1 = new StringBuilder();
		while (!temp_0.isEndDocument()) {
			switch (temp_0.getEventType()) {
				case data_2.CHARACTERS:
				case data_2.SPACE:
				case data_2.CDATA: {
					final Characters bar_3 = temp_0.asCharacters();
					foo_1.append(bar_3.getData());
					break;
				}
				case data_2.ENTITY_REFERENCE: {
					final EntityReference data_4 = (EntityReference)temp_0;
					final EntityDeclaration obj_5 = data_4.getDeclaration();
					foo_1.append(obj_5.getReplacementText());
					break;
				}
				case data_2.COMMENT:
				case data_2.PROCESSING_INSTRUCTION: {
					//Ignore
					break;
				}
				default: {
					throw new XMLStreamException("Unexpected event type '" + foo_6.getEventName(temp_0.getEventType()) + "' encountered. Found event: " + temp_0, temp_0.getLocation());
				}
			}

			temp_0 = this.nextEvent();
		}

		return foo_1.toString();
	}

}
