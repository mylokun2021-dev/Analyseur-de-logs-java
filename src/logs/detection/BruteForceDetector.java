package logs.detection;
import java.util.ArrayList;
import java.util.HashMap;
import logs.model.*;

public class BruteForceDetector{
    private final int MINIMUMAUTORISEE ;

    public BruteForceDetector(int minimumAutorisee){
        if(minimumAutorisee < 0){
        throw new IllegalArgumentException("la valeur doit etre positive");
        }
        this.MINIMUMAUTORISEE = minimumAutorisee;
    }


    public int getMINIMUMAUTORISEE(){
        return this.MINIMUMAUTORISEE;
    }

    public HashMap<String, Integer> countFailures(ArrayList<LogEntry> entries ){
        HashMap<String, Integer> IpDictionnary = new HashMap<String, Integer>();
        for(LogEntry entrie : entries){
            try{
            if(entrie.getStatus() == Status.FAILED){
                if (IpDictionnary.containsKey(entrie.getIp())){
                    IpDictionnary.merge(entrie.getIp(), 1, Integer::sum);
                }else{
                    IpDictionnary.put(entrie.getIp(),1);
                }

            }
        
        return IpDictionnary;}catch(IllegalArgumentException e){
            throw new IllegalArgumentException("Erreur l'adresse n'est pas valide !!!!!");
        }

    }

}