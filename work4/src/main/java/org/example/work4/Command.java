package org.example.work4;

public class Command {
    private String[] commandParts;
    public boolean isDoing = false;
    public Command(String str){
        commandParts = str.split(" ");
    }
//    public Command(String str,String str2){
//        this(str + " " + str2);
//
//    }

    public Command(String ... arr){
        commandParts = arr;
    }

//    public Command(String str,String str2,String str3){
//        this(str + " " + str2 + " " + str3);
//    }
    public String[] getCommand()
    {
        return commandParts;
    }

    @Override
    public String toString()
    {
        return "Command: " + String.join(" ", commandParts);
    }
}
