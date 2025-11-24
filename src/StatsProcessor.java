import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class StatsProcessor {
    public void process(List<AddressData> list){
        Map<AddressData,Integer> dublicates = new HashMap<>();
        Map<String, Map<Integer, Integer>> floorsByCity = new HashMap<>();
        for(AddressData addressData : list){
            dublicates.put(addressData, dublicates.getOrDefault(addressData, 0) + 1);
            String city = addressData.city;
            int floor = addressData.floor;
            Map<Integer, Integer> floors = floorsByCity.getOrDefault(city, new HashMap<>());
            floors.put(floor, floors.getOrDefault(floor,0) + 1);
            floorsByCity.put(city, floors);
        }
        System.out.println("\nДубликаты: ");
        int i = 0;
        for(Map.Entry<AddressData,Integer> entry : dublicates.entrySet()){
            if (entry.getValue() > 1){
                i++;
                System.out.println(i + ") " + entry.getKey() + " - " +  entry.getValue() + " раз");
            }
        }
        System.out.println("\nВсего дубликатов: " + i + "\n");
        System.out.println("Этажи: ");
        for(String city : floorsByCity.keySet()){
            System.out.println("\nГород: " + city);
            Map<Integer, Integer> floors = floorsByCity.get(city);
            for (int floor = 1; floor <=5; floor++) {
                int count = floors.getOrDefault(floor, 0);
                System.out.println(floor + " этажей " + count);
            }
        }
    }

}