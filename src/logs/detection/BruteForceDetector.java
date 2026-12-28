package logs.detection;
import java.util.ArrayList;
import java.util.HashMap;
import logs.model.*;

public class BruteForceDetector{
    private final int MINIMUMAUTORISEE ;// le nombre à partir du quel on considère que c'est une intrusion

    public BruteForceDetector(int minimumAutorisee){
        if(minimumAutorisee < 0){
        throw new IllegalArgumentException("la valeur doit etre positive");
        }
        this.MINIMUMAUTORISEE = minimumAutorisee;
    }

    /**
     * @return l'attribut 
    */
    public int getMINIMUMAUTORISEE(){
        return this.MINIMUMAUTORISEE;
    }

    /**
     * @param une une liste de LogEntry
     * @return une Map representant pour chaque IP son nombre d'echec d'un LogEntry 
    */
    public HashMap<String, Integer> countFailures(ArrayList<LogEntry> entries ){
        HashMap<String, Integer> IpDictionnary = new HashMap<String, Integer>();
        for(LogEntry entrie : entries){
            if(entrie.getStatus() == Status.FAILED){
                IpDictionnary.merge(entrie.getIp(), 1, Integer::sum);
            }
        }
        return IpDictionnary;

    }

}