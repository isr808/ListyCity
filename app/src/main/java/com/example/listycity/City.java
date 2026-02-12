package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable{

    private String city;
    private String province;
    /**
     * Create a new City object.
     *
     * @param city the name of the city
     * @param province the name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    /**
     * Get the name of the city.
     *
     * @return the city name
     */
    String getCityName(){
        return this.city;
    }
    /**
     * Get the name of the province.
     *
     * @return the province name
     */
    String getProvinceName(){
        return this.province;
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o;
        return this.city.compareTo(city.getCityName()); // this.city refers to the city name
    }
    /**
     * Check if two City objects are equal.
     *
     * @param o the object to compare with
     * @return true if both city and province are equal, false otherwise
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;                 // same reference
        if (!(o instanceof City)) return false;     // not a City
        City other = (City) o;                      // safe cast
        return this.city.equals(other.city)
                && this.province.equals(other.province);
    }
    /**
     * Compute a hash code for the City object.
     *
     * @return the hash code value
     */
    @Override
    public int hashCode() {
        int result = city.hashCode();
        result = 31 * result + province.hashCode();
        return result;
    }

}