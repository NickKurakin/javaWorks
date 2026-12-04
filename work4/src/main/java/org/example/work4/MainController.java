package org.example.work4;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MainController implements IObserver {
    Model m = BModel.build();

    @FXML
    public void initialize() {
        m.addObserver(this);
        updateMem();
    }

    @FXML
    private Label valA;
    @FXML
    private Label valB;
    @FXML
    private Label valC;
    @FXML
    private Label valD;
    @FXML
    private Label popularCommand;
    @FXML
    private Label range;

    @FXML
    private GridPane allCommands;
    @FXML
    private GridPane memGrid;
    @FXML
    private GridPane instructionFrequency;
    @FXML
    private GridPane registerCommands;

    @FXML
    private VBox commandLists;

    @FXML
    private TextField inputCommand;
    @FXML
    private TextField findedRegisterField;

    @FXML
    private Button addCommandButton;

    @FXML
    public void addCommand()
    {
        m.addCommand(inputCommand.getText());
        inputCommand.clear();
    }
    @FXML
    public void doNextCommand()
    {
        m.doNextCommand();
    }
    @FXML
    public void clearProgram()
    {
        m.clearProgram();
        updateMem();
    }
    @FXML
    public void findRegister()
    {
        m.setFindedRegister(findedRegisterField.getText());
    }

    void updateMem()
    {
        memGrid.getChildren().clear();
        int[] mem = m.getMemory();
        for (int i = 0; i < mem.length; i++) {
            Label l = new Label();
            l.setText(String.format("%d:%d", i + 1, mem[i]));
            memGrid.add(l, i % 4, i / 4);
        }
    }

    @Override
    public void event(Model m) {
        if (m.programmWorking) {addCommandButton.setOpacity(0.5);}
        else { addCommandButton.setOpacity(1); }

        allCommands.getChildren().clear();
        for (Command c : m.getProgram()) {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    MainController.class.getResource("ViewCommand.fxml"));
            try {
                AnchorPane pane = fxmlLoader.load();
                CommandController CC = fxmlLoader.getController();
                CC.setCommand(c);
                allCommands.addColumn(0, pane);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        Map<String, String> reg = m.getRegisters();
        valA.setText(reg.get("a"));
        valB.setText(reg.get("b"));
        valC.setText(reg.get("c"));
        valD.setText(reg.get("d"));

        if (m.programmWorking) {
            updateMem();
        }

        popularCommand.setText(m.getProgram().mostPopularInstruction());

        instructionFrequency.getChildren().clear();
        for(String c : m.getProgram().getCommandsList())
        {
            Label l = new Label();
            Label l2 = new Label();
            l.setText(c);
            l2.setText(String.valueOf(m.getProgram().comandPopulation(c)));
            instructionFrequency.addColumn(0,l);
            instructionFrequency.addColumn(1,l2);
        }

        range.setText(m.getProgram().getMemoryAddressRange().toString());

        commandLists.getChildren().clear();
        Map<String, List<Command>> cl = m.getProgram().getCommandsMap();
        for (String k : cl.keySet()) {
            FXMLLoader fxmlLoader = new FXMLLoader(
                    MainController.class.getResource("CommandList.fxml"));
            try {
                AnchorPane pane = fxmlLoader.load();
                CommandListController CLC = fxmlLoader.getController();
                CLC.setCommandList(k, cl.get(k));
                commandLists.getChildren().add(pane);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        registerCommands.getChildren().clear();
        for(Command c : m.getProgram().getCommandsUsedRegister(m.findedRegister))
        {
            Label l = new Label();
            l.setText(c.toString());
            registerCommands.addColumn(0,l);
        }
    }
}