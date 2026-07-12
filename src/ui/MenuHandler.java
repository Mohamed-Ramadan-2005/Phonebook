package ui;

import command.Command;

import java.util.HashMap;

public class MenuHandler {
    private HashMap<Character, Command> commandMap;
    public MenuHandler(){
        this.commandMap = new HashMap<>();
    }
    public void addCommand(char op,Command command){
        commandMap.put(Character.toUpperCase(op),command);
    }
    public void executeCommand(char op){
        Command command = commandMap.get(Character.toUpperCase(op));
        if(command!=null) {
            command.execute();
        } else{
            System.out.println("Invalid operation. Please try again.");
        }
    }
}
