package carPark;

import java.util.*;
import java.util.stream.Collectors;

public class CarDealership {
    private List<Car> cars;

    public CarDealership() {
        this.cars = new ArrayList<>();
    }

    public CarDealership(List<Car> cars) {
        this.cars = new ArrayList<>(cars);
    }

    public void addCar(Car car) {
        boolean exists = cars.stream()
                .noneMatch(car1 -> car1.getVin().equals(car.getVin()));
        if (exists) {
            cars.add(car);
            System.out.println("Машина успешно добавлена!");
        } else {
            System.out.println("Есть совпадения. Машина не добавлена.");
        }
    }

    public List<Car> findByManufacturer(String manufacturer) {
        return cars.stream().filter(m -> m.getManufacturer()
                .equalsIgnoreCase(manufacturer)).toList();
    }

    public double averagePriceByType(CarType type) {
        return cars.stream().filter(t -> t.getType().equals(type))
                .mapToDouble(Car::getPrice).average().orElse(0);
    }

    public List<Car> sortedByYear() {
        return cars.stream().sorted().toList();
    }

    public Map<CarType, Long> statisticsByType() {
        return cars.stream().collect(Collectors
                .groupingBy(Car::getType, Collectors.counting()));
    }

    public Optional<Car> oldestCar() {
        return cars.stream().min(Comparator.comparingInt(Car::getYear));
    }

    public Optional<Car> newestCar() {
        return cars.stream().max(Comparator.comparingInt(Car::getYear));
    }

    public void printAllCars() {
        if (cars.isEmpty()) {
            System.out.println("В автоцентре пока нет машин.");
            return;
        }
        System.out.println("\nВСЕ МАШИНЫ В АВТОЦЕНТРЕ");
        cars.forEach(System.out::println);
        System.out.println("Всего машин: " + cars.size());
    }

    public List<Car> getAllCars() {
        return new ArrayList<>(cars);
    }

    public int getCarCount() {
        return cars.size();
    }
}
