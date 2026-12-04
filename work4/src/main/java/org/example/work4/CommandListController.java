package org.example.work4;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import java.util.List;

public class CommandListController {
    Model m = BModel.build();

    @FXML
    private Label command;

    @FXML
    private GridPane commandList;

    public void setCommandList(String s, List<Command> cs)
    {
        command.setText(s);

        for(Command c : cs)
        {
            Label l = new Label();
            l.setText(c.toString());
            commandList.addColumn(0,l);
        }
    }
}
