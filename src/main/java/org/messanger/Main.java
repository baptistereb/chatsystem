package org.messanger;
import org.messanger.Discovery.DiscoverNetwork;
import org.messanger.Interface.CommandInterface;


public class Main {
    public static void main(String[] args){
        try {
            CommandInterface commandInterface = new CommandInterface();
            commandInterface.start();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}