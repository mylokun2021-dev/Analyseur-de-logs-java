package logs.detection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import logs.model.*;

public class BruteForceDetector{
    private final int MINIMUMAUTORISEE ;// le nombre à partir du quel on considère que c'est une intrusion

    public BruteForceDetector(int minimumAutorisee){
        if(minimumAutorisee <= 0){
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

    /**
     * @param une une liste de LogEntry
     * @return une Set d'adresse Ip suspect qui ont depassé le seuil autorisee
    */
    public HashSet<String> suspiciousIps(ArrayList<LogEntry> entries){
        HashSet<String> ipSuspects = new HashSet<>();
        Map<String, Integer> dict = this.countFailures(entries);
        for(Map.Entry<String, Integer> failIp : dict.entrySet()){
            if(failIp.getValue() >= this.MINIMUMAUTORISEE){
                ipSuspects.add(failIp.getKey());
            }
        }
        return ipSuspects;
    }

    /**
     * @param une liste de LogEntry
     * @return une Map sous forme HashMap<String, HashSet<String>> qui represente pour chaque ip les utilisateur 
     * differents utilise par l'Ip
    */
    public HashMap<String, HashSet<String>> usernamesTried(ArrayList<LogEntry> entries){
        HashMap<String, HashSet<String>> dict  = new HashMap<>();
        for(LogEntry entrie : entries){
            if(dict.containsKey(entrie.getIp())){
                dict.get(entrie.getIp()).add(entrie.getUserName());// tres compliqué 
                // dict.get(entrie.getIp()) retourne le set qui est creer dans le else quand l'ip n'est pas encore dans la map
                // et .add(entrie.getUserName()) ajoute au set l'user de cette iteration (si deja dans le set ne compte pas)
                
            }else{
                HashSet<String> set = new HashSet<>();
                set.add(entrie.getUserName());
                dict.put(entrie.getIp(), set);

            }
        }

        return dict;
    }

}