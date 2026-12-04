package org.example.work4;

import org.example.work4.ICpu;
import org.example.work4.Program;

public class Executer {
    private int doingCommandIndex = -1;
    ICpu cpu;

    public Executer(ICpu c)
    {
        cpu = c;
    }
    public void run(Command[] commands)
    {
        for (Command command : commands)
        {
            cpu.doCommand(command.getCommand());
        }
    }
    public void run(Program prog)
    {
        for (Command command : prog)
        {
            cpu.doCommand(command.getCommand());
        }
    }

    public void doNextCommand(Program prog)
    {
        if (doingCommandIndex >= 0) prog.getCommand(doingCommandIndex).isDoing = false;
        if (doingCommandIndex + 1 < prog.size())
        {
            doingCommandIndex++;
            cpu.doCommand(prog.getCommand(doingCommandIndex).getCommand());
        }
        prog.getCommand(doingCommandIndex).isDoing = true;
    }
    public void clearDoingCommand(Program prog)
    {
        if (doingCommandIndex >= 0) prog.getCommand(doingCommandIndex).isDoing = false;
        doingCommandIndex = -1;
    }

    public void printCommand(Command[] commands)
    {
        for (Command command : commands)
        {
            System.out.println(command);
        }
    }
    public void printCommand(Program prog)
    {
        for (Command command : prog)
        {
            System.out.println(command);
        }
    }
}
