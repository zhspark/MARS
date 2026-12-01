import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_372 {
    
@Override
	public final String getElementText() throws XMLStreamException {
		XMLEvent x_0 = this.previousEvent;
		if (x_0 == null) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text, element was null");
		}
		if (!x_0.isStartElement()) {
			throw new XMLStreamException("Must be on START_ELEMENT to read next text", x_0.getLocation());
		}

		final StringBuilder bar_1 = new StringBuilder();
		while (!x_0.isEndDocument()) {
			switch (x_0.getEventType()) {
				case x_2.CHARACTERS:
				case x_2.SPACE:
				case x_2.CDATA: {
					final Characters z_3 = x_0.asCharacters();
					bar_1.append(z_3.getData());
					break;
				}
				case x_2.ENTITY_REFERENCE: {
					final EntityReference val_4 = (EntityReference)x_0;
					final EntityDeclaration data_5 = val_4.getDeclaration();
					bar_1.append(data_5.getReplacementText());
					break;
				}
				case x_2.COMMENT:
				case x_2.PROCESSING_INSTRUCTION: {
					//Ignore
					break;
				}
				default: {
					throw new XMLStreamException("Unexpected event type '" + y_6.getEventName(x_0.getEventType()) + "' encountered. Found event: " + x_0, x_0.getLocation());
				}
			}

			x_0 = this.nextEvent();
		}

		return bar_1.toString();
	}

}
