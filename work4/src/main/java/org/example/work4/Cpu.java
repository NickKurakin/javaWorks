package org.example.work4;

import java.util.Map;
import java.util.HashMap;

public class Cpu implements ICpu {
    private int[] memory;
    private Map<String, Integer> registers = new HashMap<>();
    private IsHandler nextProcess;
    /*(
            Map.of("a", null,
                    "b", null,
                    "c", null,
                    "d", null)
    );*/
    public Cpu()
    {
        memory = new int[1024];
        for (int i = 0; i < 1024; i++)
            memory[i] = 0;
        registers.put("a", null);
        registers.put("b", null);
        registers.put("c", null);
        registers.put("d", null);
    }
    @Override
    public IsHandler addNext(IsHandler handler)
    {
        if (nextProcess == null) nextProcess = handler;
        else nextProcess.addNext(handler);
        return nextProcess;
    }

    @Override
    public void clearCpu() {
        for (int i = 0; i < 1024; i++)
            memory[i] = 0;
        registers.put("a", null);
        registers.put("b", null);
        registers.put("c", null);
        registers.put("d", null);
    }

    @Override
    public Map<String, String> getRegisters() {
        Map<String, String> result = new HashMap<>();
        registers.forEach((key, val) -> result.put(key, val  == null ? "*" : val.toString()));
        return result;
    }

    @Override
    public int[] getMemory() {
        return memory;
    }

    @Override
    public void doCommand(String[] command) {
        if (nextProcess != null) nextProcess.work(command,memory,registers);
    }
}
