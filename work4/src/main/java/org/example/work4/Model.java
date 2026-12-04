package org.example.work4;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

public class Model {
    private ICpu cpu = BCpu.build();
    private Program prog = new Program();
    private Executer exec = new Executer(cpu);
    private ArrayList<IObserver> AllObservers = new ArrayList<>();

    public boolean programmWorking = false;
    public String findedRegister;

    public Model()
    {
        prog.add(new Command("init 10 20"));
        prog.add(new Command("init", "11", "25"));
        prog.add(new Command("ld", "a", "10"));
        prog.add(new Command("ld", "b", "11"));
        prog.add(new Command("add"));
        prog.add(new Command("mv a d"));
        prog.add(new Command("add"));
        prog.add(new Command("print"));
    }

    public void update()
    {
        AllObservers.forEach(action->action.event(this));
    }
    public Program getProgram() { return prog; }

    public Map<String, String> getRegisters() { return cpu.getRegisters(); }
    public int[] getMemory() { return cpu.getMemory(); }

    void addObserver(IObserver obj){
        AllObservers.add(obj);
        update();
    }

    void setFindedRegister(String s)
    {
        findedRegister = s;
        update();
    }

    void addCommand(String s)
    {
        if (!programmWorking && !s.isEmpty()) {
            prog.add(new Command(s));
            update();
        }
    }
    void deleteCommand(Command c)
    {
        if (!programmWorking) {
            prog.delete(c);
            update();
        }
    }
    void upCommand(Command c)
    {
        if (!programmWorking) {
            prog.upCommand(c);
            update();
        }
    }
    void downCommand(Command c)
    {
        if (!programmWorking) {
            prog.downCommand(c);
            update();
        }
    }

    public void doNextCommand()
    {
        programmWorking = true;
        exec.doNextCommand(prog);
        update();
    }

    public void clearProgram() {
        exec.clearDoingCommand(prog);
        cpu.clearCpu();
        programmWorking = false;
        update();
    }
}
