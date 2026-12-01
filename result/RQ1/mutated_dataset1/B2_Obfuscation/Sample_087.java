import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_087 {
    

    private com.sap.engine.services.dc.wsgate.Option[] bar_0;

    public Deploy() {
    }

    public Deploy(
           com.sap.engine.services.dc.wsgate.ArchiveFile[] y_1,
           com.sap.engine.services.dc.wsgate.Option[] bar_0) {
           this.archiveFiles = y_1;
           this.options = bar_0;
    }


    /**
     * Gets the archiveFiles value for this Deploy.
     * 
     * @return archiveFiles
     */
    public com.sap.engine.services.dc.wsgate.ArchiveFile[] getArchiveFiles() {
        return y_1;
    }


    /**
     * Sets the archiveFiles value for this Deploy.
     * 
     * @param archiveFiles
     */
    public void setArchiveFiles(com.sap.engine.services.dc.wsgate.ArchiveFile[] y_1) {
        this.archiveFiles = y_1;
    }

    public com.sap.engine.services.dc.wsgate.ArchiveFile getArchiveFiles(int item_2) {
        return this.archiveFiles[item_2];
    }

    public void setArchiveFiles(int item_2, com.sap.engine.services.dc.wsgate.ArchiveFile z_3) {
        this.archiveFiles[item_2] = z_3;
    }


    /**
     * Gets the options value for this Deploy.
     * 
     * @return options
     */
    public com.sap.engine.services.dc.wsgate.Option[] getOptions() {
        return bar_0;
    }


}
