package carPark;

import java.util.*;
import java.util.stream.Collectors;

public class CarManager {
    private List<Car> cars;

    public CarManager(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public List<Car> filteringCar() {
        return cars.stream().filter(car -> car.getMileage() < 50000)
                .toList();
    }

    public List<Car> sortedPrice() {
        return cars.stream().sorted(Comparator.comparingDouble(Car::getPrice).reversed()).toList();
    }

    public List<Car> topPrice(int limit) {
        return cars.stream().sorted(Comparator.comparingDouble(Car::getPrice).reversed()).limit(limit).toList();
    }

    public double averageMileage() {
        return cars.stream().mapToInt(Car::getMileage).average().orElse(0.0);
    }

    public Map<String, List<Car>> groupByManufacturer() {
        return cars.stream().collect(Collectors.groupingBy(Car::getManufacturer));
    }
}
