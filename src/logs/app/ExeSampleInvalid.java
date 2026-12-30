package logs.app;
import java.util.ArrayList;

import logs.model.LogEntry;
import logs.parsing.LogParser;
import logs.detection.BruteForceDetector;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import logs.detection.TimeWindowDetector;
import java.time.LocalDateTime;

public class ExeSampleInvalid{

    public static void main(String[] args){
        LogParser parser = new LogParser();
        //ArrayList<LogEntry> entries = parser.parseFile("src/sample.log"); j'ai changé pour que le chemin du fichier à parser ne soit pas entree en dure
        ArrayList<LogEntry> entries = parser.parseFile(args[0]);

        //for(LogEntry line : entries){
          //  System.out.println(line + "\n");
        //}

        System.out.println("--- nombre de ligne lue ------ ");
        int lines = entries.size() + parser.getInvalidLines();
        System.out.println(lines);
        

        // cette partie teste le detecteur sans fenetre de temps
       // BruteForceDetector detecteur = new BruteForceDetector(5); j'ai changé aussi cette ligne pour que le seuil ne soit pas entré en dure
        System.out.println("---------------TEST DETECTEUR SANS FENETRE DE TEMPS--------------------");
        BruteForceDetector detecteurSansFenetre = new BruteForceDetector(Integer.parseInt(args[1]));


        HashMap<String, Integer> echecs1 = detecteurSansFenetre.countFailures(entries);
        HashSet<String> ipSuspects = detecteurSansFenetre.suspiciousIps(entries);
        System.out.println("-----Voici les ips et le nombre de fois ou ils ont tenté de se connecté sans success----------");
        for (Map.Entry<String, Integer> ips : echecs1.entrySet()){
            System.out.println(ips.getKey() + ", [" + ips.getValue() + "] \n");
        }

        System.out.println("----------------Voici les IPs suspectes 1-----------------");
        for (String ip : ipSuspects){
          System.out.println(ip + "\n");  
        }
        
        System.out.println("-------------Voici pour chaque Ip ses Users---------------");
        HashMap<String, HashSet<String>> userSuspects = detecteurSansFenetre.usernamesTried(entries);
        for(Map.Entry<String, HashSet<String>> ipsUsers : userSuspects.entrySet()){
            System.out.println(ipsUsers + "\n");
        }
        
        // Cette partie test le detecteur avec fenetre de temps
        System.out.println("---------------TEST DETECTEUR AVEC FENETRE DE TEMPS--------------------");

        TimeWindowDetector detecteurAvecFenetre = new TimeWindowDetector(Integer.parseInt(args[1]), Integer.parseInt(args[2]));
        HashMap<String, ArrayList<LocalDateTime>> dateOfTryConnection = detecteurAvecFenetre.failureTimes(entries);
        HashSet<String> ipSuspects2 = detecteurAvecFenetre.suspiciousIps(entries);

        System.out.println("-------------Voici les ips et leurs date de tentative de connection--------");
        for(Map.Entry<String, ArrayList<LocalDateTime>> ips : dateOfTryConnection.entrySet()){
            System.out.println(ips.getKey() + ", " + ips.getValue() + "\n");
        }

        System.out.println("-------------Voici les ips suspectes 2------------");

        
        for (String ip : ipSuspects2){
          System.out.println(ip + "\n");  
        }


        
    }

}