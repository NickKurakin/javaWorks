package org.example.work4;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;


public class CommandController {
    private Command command;
    Model m = BModel.build();

    @FXML
    private Label commandLabel;
    @FXML
    private Label arg1Label;
    @FXML
    private Label arg2Label;

    @FXML
    private Button deleteButton;
    @FXML
    private Button upButton;
    @FXML
    private Button downButton;

    @FXML
    public void deleteCommand()
    {
        m.deleteCommand(command);
    }
    @FXML
    public void upCommand()
    {
        m.upCommand(command);
    }
    @FXML
    public void downCommand()
    {
        m.downCommand(command);
    }

    public void setCommand(Command c)
    {
        if (m.programmWorking) {
            deleteButton.setOpacity(0.5);
            upButton.setOpacity(0.5);
            downButton.setOpacity(0.5);
        }

        command = c;

        String[] commandText = {"","",""};
        String[] commandParts = c.getCommand();
        for (int i = 0; i < commandParts.length && i < commandText.length; i++)
        {
            commandText[i] = commandParts[i];
        }

        commandLabel.setText(commandText[0]);
        arg1Label.setText(commandText[1]);
        arg2Label.setText(commandText[2]);

        if(command.isDoing)
        {
            commandLabel.setTextFill(Color.RED);
            arg1Label.setTextFill(Color.RED);
            arg2Label.setTextFill(Color.RED);
        }
    }
}
