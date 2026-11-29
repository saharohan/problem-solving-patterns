
import java.util.*;

class TimeMap {

     
     Map<String, List<Data>> map;

     class Data {
     int timestamp;
     String value;

     Data(int timestamp, String value)
     {
        this.timestamp = timestamp;
        this.value = value;

     }

     }

    public TimeMap() {
        map = new HashMap<>();
        
    }


    
    public void set(String key, String value, int timestamp) {

       map.putIfAbsent(key, new ArrayList<>());

       map.get(key).add(new Data(timestamp,value));
        
    }
    
    public String get(String key, int timestamp) {

        if(!map.containsKey(key))
        {
            return "";
        }
        List<Data> history = map.get(key);

        int low = 0;

        int high = history.size() - 1;
        
        String answer = "";

        while (low <= high)
        {
          int mid = low + (high - low) / 2;

          if(history.get(mid).timestamp <= timestamp)
          {
               
               answer = history.get(mid).value;

               low = mid + 1;

          }
          else{

             high = mid - 1;
          }


        }

        return answer;

        
    }
}

/**
 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */
