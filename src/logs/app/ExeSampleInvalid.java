package logs.app;
import java.util.ArrayList;

import logs.model.LogEntry;
import logs.parsing.LogParser;
import logs.detection.BruteForceDetector;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class ExeSampleInvalid{

    public static void main(String[] args){
        LogParser parser = new LogParser();
        //ArrayList<LogEntry> entries = parser.parseFile("src/sample.log"); j'ai changé pour que le chemin du fichier à parser ne soit pas entree en dure
        ArrayList<LogEntry> entries = parser.parseFile(args[0]);

        for(LogEntry line : entries){
            System.out.println(line + "\n");
        }
        int lines = entries.size() + parser.getInvalidLines();
        System.out.println(lines);

       // BruteForceDetector detecteur = new BruteForceDetector(5); j'ai changé aussi cette ligne pour que le seuil ne soit pas entré en dure
        BruteForceDetector detecteur = new BruteForceDetector(Integer.parseInt(args[1]));


        HashMap<String, Integer> echecs = detecteur.countFailures(entries);
        HashSet<String> ipSuspects = detecteur.suspiciousIps(entries);
        System.out.println("Voici les ips et le nombre de fois ou ils ont tenté de se connecté sans success");
        for (Map.Entry<String, Integer> ips : echecs.entrySet()){
            System.out.println(ips.getKey() + "," + ips.getValue() + "\n");
        }

        System.out.println("Voici les IPs suspectes");
        for (String ip : ipSuspects){
          System.out.println(ip + "\n");  
        }
        
        System.out.println("Voici pour chaque Ip ses Users");
        HashMap<String, HashSet<String>> userSuspects = detecteur.usernamesTried(entries);
        for(Map.Entry<String, HashSet<String>> ipsUsers : userSuspects.entrySet()){
            System.out.println(ipsUsers + "\n");
        }
        

        
    }

}