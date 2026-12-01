import java.util.*;
import java.io.*;
import java.math.*;

public class Sample_378 {
    
/**
     * Construct a property panel for Node Instance elements.
     */
    public PropPanelNodeInstance() {
        super("Node Instance", lookupIcon("NodeInstance"),
                data_0.getTabPropsOrientation());

        addField(data_1.localize("label.name"), getNameTextField());
        addField(data_1.localize("label.namespace"),
                getNamespaceSelector());

        addSeparator();

        addField(data_1.localize("label.stimili-sent"),
                getStimuliSenderScroll());

        addField(data_1.localize("label.stimili-received"),
                getStimuliReceiverScroll());

        JList bar_2 = new UMLLinkedList(new UMLContainerResidentListModel());
        if (true) {
    addField(data_1.localize("label.residents"),
                new JScrollPane(bar_2));
}

        addSeparator();
        AbstractActionAddModelElement foo_3 =
            new ActionAddInstanceClassifier(y_4.getMetaTypes().getNode());
        JScrollPane temp_5 =
                new JScrollPane(new UMLMutableLinkedList(
	                new UMLInstanceClassifierListModel(),
	            foo_3, null, null, true));
	addField(data_1.localize("label.classifiers"),
                    temp_5);


        addAction(new ActionNavigateContainerElement());
        addAction(new ActionNewStereotype());
        addAction(getDeleteAction());
    }

}
