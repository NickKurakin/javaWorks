package org.example.work4;

import org.example.work4.cpuFunctions.Math;
import org.example.work4.cpuFunctions.Memory;
import org.example.work4.cpuFunctions.inputOutput;

public class BCpu {
    public static ICpu build()
    {
        ICpu newCPU = new Cpu();
        newCPU.addNext(new Memory());
        newCPU.addNext(new Math());
        newCPU.addNext(new inputOutput());
        return newCPU;
    }

    public static boolean findRegister(Command c, String a)
    {
        return Memory.findRegister(c, a) ||
                Math.findRegister(c, a) ||
                inputOutput.findRegister(c, a);
    }
}