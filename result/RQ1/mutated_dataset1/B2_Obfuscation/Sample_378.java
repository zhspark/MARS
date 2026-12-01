import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_378 {
    
/**
     * Construct a property panel for Node Instance elements.
     */
    public PropPanelNodeInstance() {
        super("Node Instance", lookupIcon("NodeInstance"),
                item_0.getTabPropsOrientation());

        addField(z_1.localize("label.name"), getNameTextField());
        addField(z_1.localize("label.namespace"),
                getNamespaceSelector());

        addSeparator();

        addField(z_1.localize("label.stimili-sent"),
                getStimuliSenderScroll());

        addField(z_1.localize("label.stimili-received"),
                getStimuliReceiverScroll());

        JList y_2 = new UMLLinkedList(new UMLContainerResidentListModel());
        addField(z_1.localize("label.residents"),
                new JScrollPane(y_2));

        addSeparator();
        AbstractActionAddModelElement obj_3 =
            new ActionAddInstanceClassifier(temp_4.getMetaTypes().getNode());
        JScrollPane foo_5 =
                new JScrollPane(new UMLMutableLinkedList(
	                new UMLInstanceClassifierListModel(),
	            obj_3, null, null, true));
	addField(z_1.localize("label.classifiers"),
                    foo_5);


        addAction(new ActionNavigateContainerElement());
        addAction(new ActionNewStereotype());
        addAction(getDeleteAction());
    }

}
