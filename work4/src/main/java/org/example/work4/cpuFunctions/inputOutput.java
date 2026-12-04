package org.example.work4.cpuFunctions;

import org.example.work4.Command;
import org.example.work4.IsHandler;

import java.util.Map;
import java.util.Objects;

public class inputOutput implements IsHandler {
    private IsHandler next = null;

    @Override
    public IsHandler addNext(IsHandler handler) {
        if (next == null) next = handler;
        else next.addNext(handler);
        return next;
    }

    @Override
    public void work(String[] command, int[] memory, Map<String, Integer> registers) {
        switch (command[0])
        {
            case "print": for (String key : registers.keySet())
            {
                if(registers.get(key) == null) System.out.print("* ");
                else System.out.printf("%d ",registers.get(key));
            }
                System.out.println(); break;
            default: if (next != null) next.work(command,memory,registers); break;
        }
    }

    public static boolean findRegister(Command c, String a)
    {
        String[] command = c.getCommand();
        switch (command[0])
        {
            case "print": return Objects.equals(a, "a") || Objects.equals(a, "b") || Objects.equals(a, "c") || Objects.equals(a, "d");
            default: return false;
        }
    }

}
