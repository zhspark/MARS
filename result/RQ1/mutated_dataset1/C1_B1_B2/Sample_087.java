import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_087 {
    

    private com.sap.engine.services.dc.wsgate.Option[] foo_0;

    public Deploy() {
    }

    public Deploy(
           com.sap.engine.services.dc.wsgate.ArchiveFile[] temp_1,
           com.sap.engine.services.dc.wsgate.Option[] foo_0) {
           this.archiveFiles = temp_1;
           this.options = foo_0;
    }


    /**
     * Gets the archiveFiles value for this Deploy.
     * 
     * @return archiveFiles
     */
    public com.sap.engine.services.dc.wsgate.ArchiveFile[] getArchiveFiles() {
        int unused_var_11 = 3 * 7;

        return temp_1;
    }


    /**
     * Sets the archiveFiles value for this Deploy.
     * 
     * @param archiveFiles
     */
    public void setArchiveFiles(com.sap.engine.services.dc.wsgate.ArchiveFile[] temp_1) {
        this.archiveFiles = temp_1;
    }

    public com.sap.engine.services.dc.wsgate.ArchiveFile getArchiveFiles(int bar_2) {
        return this.archiveFiles[bar_2];
    }

    public void setArchiveFiles(int bar_2, com.sap.engine.services.dc.wsgate.ArchiveFile bar_3) {
        this.archiveFiles[bar_2] = bar_3;
    }


    /**
     * Gets the options value for this Deploy.
     * 
     * @return options
     */
    public com.sap.engine.services.dc.wsgate.Option[] getOptions() {
        return foo_0;
    }


}
