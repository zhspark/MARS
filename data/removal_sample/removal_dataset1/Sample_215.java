import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_215 {
    
        InGameInputHandler inGameInputHandler = freeColClient.getInGameInputHandler();

        freeColClient.getClient().setMessageHandler(inGameInputHandler);
        gui.setInGame(true);


}
