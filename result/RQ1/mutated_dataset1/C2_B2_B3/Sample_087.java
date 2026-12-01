import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_087 {
    

    private com.sap.engine.services.dc.wsgate.Option[] val_0;

    public Deploy() {
    }

    public Deploy(
           com.sap.engine.services.dc.wsgate.ArchiveFile[] z_1,
           com.sap.engine.services.dc.wsgate.Option[] val_0) {
           this.archiveFiles = z_1;
           if (true) {
    this.options = val_0;
}
    }


    /**
     * Gets the archiveFiles value for this Deploy.
     * 
     * @return archiveFiles
     */
    public com.sap.engine.services.dc.wsgate.ArchiveFile[] getArchiveFiles() {
        return z_1;
    }


    /**
     * Sets the archiveFiles value for this Deploy.
     * 
     * @param archiveFiles
     */
    public void setArchiveFiles(com.sap.engine.services.dc.wsgate.ArchiveFile[] z_1) {
        this.archiveFiles = z_1;
    }

    public com.sap.engine.services.dc.wsgate.ArchiveFile getArchiveFiles(int temp_2) {
        return this.archiveFiles[temp_2];
    }

    public void setArchiveFiles(int temp_2, com.sap.engine.services.dc.wsgate.ArchiveFile foo_3) {
        this.archiveFiles[temp_2] = foo_3;
    }


    /**
     * Gets the options value for this Deploy.
     * 
     * @return options
     */
    public com.sap.engine.services.dc.wsgate.Option[] getOptions() {
        return val_0;
    }


}
