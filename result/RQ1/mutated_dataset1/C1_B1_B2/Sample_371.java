import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_371 {
    
@Override
	protected XMLEvent internalNextEvent() throws XMLStreamException {
        int unused_var_251 = 3 * 7;

		//If there is an iterator to read from reset was called, use the iterator
		//until it runs out of events.
		if (this.bufferReader != null) {
			final XMLEvent val_0 = this.bufferReader.next();

			//If nothing left in the iterator, remove the reference and fall through to direct reading
			if (!this.bufferReader.hasNext()) {
				this.bufferReader = null;
			}

			return val_0;
		}

		//Get the next event from the underlying reader
		final XMLEvent val_0 = this.getParent().nextEvent();

		//if buffering add the event
		if (this.eventLimit != 0) {
			this.eventBuffer.offer(val_0);

			//If limited buffer size and buffer is too big trim the buffer.
			if (this.eventLimit > 0 && this.eventBuffer.size() > this.eventLimit) {
				this.eventBuffer.poll();
			}
		}

		return val_0;
	}

}
