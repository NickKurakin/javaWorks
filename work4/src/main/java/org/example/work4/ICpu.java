package org.example.work4;

import java.util.Map;

public interface ICpu {
    public void doCommand(String[] command);
    public IsHandler addNext(IsHandler handler);
    public void clearCpu();
    public Map<String, String> getRegisters();
    public int[] getMemory();
}
