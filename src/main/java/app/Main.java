package app;

import app.dtos.CityInfoDTO;
import app.dtos.WeatherInfoDTO;
import app.utility.CityServices;
import app.utility.WeatherServices;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        System.out.println("Hello, World!");

        WeatherServices weatherServices = new WeatherServices();
        CityServices cityServices = new CityServices();
        WeatherInfoDTO weatherInfoDTO = weatherServices.getWeatherInfo("Lyngby");
        CityInfoDTO[] cityInfoDTO = cityServices.getCityInfo("Lyngby");

        System.out.println(weatherInfoDTO);

        Arrays.stream(cityInfoDTO).forEach(System.out::println);
    }
}