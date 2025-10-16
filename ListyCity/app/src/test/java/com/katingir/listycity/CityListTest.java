package com.katingir.listycity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CityListTest {
    private CityList mockCityList(){
        CityList cityList = new CityList();
        cityList.add(mockCity());
        return cityList;
    }

    private City mockCity(){
        return new City("Edmonton", "Alberta");

    }

    @Test
    void testAdd(){
        CityList cityList = mockCityList();
        assertEquals(1, cityList.getCities().size());
        City city = new City("Regina", "Saskatchewan");
        cityList.add(city);
        assertEquals(2, cityList.getCities().size());
        assertTrue(cityList.getCities().contains(city));
    }

    @Test
    void testAddException(){
        CityList cityList = mockCityList();
        City city = new City("Yellowknife", "Northwest Territories");
        cityList.add(city);
        assertThrows(IllegalArgumentException.class, () -> {
            cityList.add(city);
        });
    }

    @Test
    void testGetCities(){
        CityList cityList = mockCityList();
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(0)));
        City city = new City("Charlottetown", "Prince Edward Island");
        cityList.add(city);
        assertEquals(0, city.compareTo(cityList.getCities().get(0)));
        assertEquals(0, mockCity().compareTo(cityList.getCities().get(1)));

    }

    @Test
    void testHasCity(){
        CityList cityList = new CityList();
        City edmonton1 = new City("Edmonton", "Alberta");
        City edmonton2 = new City("Edmonton", "Alberta");
        assertFalse(cityList.hasCity(edmonton1));
        cityList.add(edmonton1);
        assertTrue(cityList.hasCity(edmonton1));
        assertTrue(cityList.hasCity(edmonton2));
    }

    @Test
    void testDeleteRemovesCity(){
        CityList cityList = new CityList();
        City regina = new City("Regina", "Saskatchewan");
        cityList.add(regina);
        assertTrue(cityList.hasCity(regina));
        cityList.delete(regina);
        assertFalse(cityList.hasCity(regina));
        assertEquals(0, cityList.countCities());
    }

    @Test
    void testDeleteThrowsWhenMissing(){
        CityList cityList = new CityList();
        City missing = new City("Yellowknife", "Northwest Territories");
        assertThrows(IllegalArgumentException.class, () -> cityList.delete(missing));
    }

    @Test
    void testCountCities(){
        CityList cityList = new CityList();
        assertEquals(0, cityList.countCities());
        cityList.add(new City("Calgary", "Alberta"));
        cityList.add(new City("Toronto", "Ontario"));
        assertEquals(2, cityList.countCities());
    }

}
