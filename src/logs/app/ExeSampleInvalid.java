package logs.app;
import java.util.ArrayList;

import logs.model.LogEntry;
import logs.parsing.LogParser;

public class ExeSampleInvalid{

    public static void main(String[] args){
        LogParser parser = new LogParser();
        ArrayList<LogEntry> entries = parser.parseFile("src/sample.log");

        for(LogEntry line : entries){
            System.out.println(line + "\n");
        }
        int lines = entries.size() + parser.getInvalidLines();
        System.out.println(lines);
        
    }

}