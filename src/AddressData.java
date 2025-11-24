import java.util.Objects;

public class AddressData
{
    public String city;
    public String street;
    public int house;
    public int floor;
    public AddressData(String city, String street, int house, int floor) {
        this.city = city;
        this.street = street;
        this.house = house;
        this.floor = floor;
    }
    @Override
    public String toString(){
        return city + ";" + street + ";" + house + ";" + floor;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        AddressData that = (AddressData) obj;
        return house == that.house &&
                floor == that.floor &&
                city.equals(that.city) &&
                street.equals(that.street);
    }
    @Override
    public int hashCode(){
        return Objects.hash(city, street, house, floor);
    }
}
