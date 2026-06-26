package carPark;

import java.util.*;

public class CarMenu {
    private CarDealership dealership;
    private CarManager carManager;
    private CarModelManager modelManager;
    private CarPark carPark;
    private Scanner scanner;

    public CarMenu() {
        this.dealership = new CarDealership();
        this.scanner = new Scanner(System.in);

        // Инициализация всех классов
        initializeDemoData();
        this.carManager = new CarManager(dealership.getAllCars());
        this.modelManager = new CarModelManager(getDemoModels());
        this.carPark = new CarPark();
    }

    private void initializeDemoData() {
        System.out.println("Загрузка демонстрационных данных...");

        dealership.addCar(new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000, CarType.SEDAN));
        dealership.addCar(new Car("VIN002", "X5", "BMW", 2022, 30000, 55000, CarType.SUV));
        dealership.addCar(new Car("VIN003", "Model S", "Tesla", 2023, 15000, 75000, CarType.ELECTRIC));
        dealership.addCar(new Car("VIN004", "GLE", "Mercedes", 2021, 20000, 65000, CarType.SUV));
        dealership.addCar(new Car("VIN005", "Civic", "Honda", 2019, 70000, 20000, CarType.SEDAN));
        dealership.addCar(new Car("VIN006", "A6", "Audi", 2020, 48000, 45000, CarType.SEDAN));
        dealership.addCar(new Car("VIN007", "Model 3", "Tesla", 2022, 25000, 50000, CarType.ELECTRIC));
        dealership.addCar(new Car("VIN008", "X3", "BMW", 2021, 60000, 38000, CarType.SUV));
        dealership.addCar(new Car("VIN009", "Corolla", "Toyota", 2020, 35000, 22000, CarType.SEDAN));
        dealership.addCar(new Car("VIN010", "911", "Porsche", 2023, 5000, 120000, CarType.SPORTS));

        System.out.println("Добавлено " + dealership.getAllCars().size() + " демонстрационных машин!\n");
    }

    private List<String> getDemoModels() {
        return Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model S",
                "Toyota Camry", "Audi A6", "Tesla Model 3",
                "BMW X5", "Mercedes GLE", "Honda Civic",
                "Porsche 911"
        );
    }

    // ГЛАВНОЕ МЕНЮ
    public void showMenu() {
        while (true) {
            System.out.println("\nАВТОЦЕНТР - ГЛАВНОЕ МЕНЮ.");
            System.out.println("1.  Добавить машину");
            System.out.println("2.  Найти машины по производителю");
            System.out.println("3.  Средняя цена по типу");
            System.out.println("4.  Список машин (от новых к старым)");
            System.out.println("5.  Статистика по типам");
            System.out.println("6.  Самая старая и новая машина");
            System.out.println("7.  Показать все машины");
            System.out.println("8.  Фильтрация по пробегу (< 50 000 км)");
            System.out.println("9.  Сортировка по цене (убывание)");
            System.out.println("10. Топ-N самых дорогих машин");
            System.out.println("11. Средний пробег всех машин");
            System.out.println("12. Группировка по производителю");
            System.out.println("13. Массив годов выпуска (CarPark)");
            System.out.println("14. Управление моделями (CarModelManager)");
            System.out.println("15. Полная статистика");
            System.out.println("0.  Выход");
            System.out.println();
            System.out.print("Выберите действие: ");

            int choice;
            try {
                choice = scanner.nextInt();
                scanner.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Ошибка: введите число!");
                scanner.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    addCarMenu();
                    break;
                case 2:
                    findCarsByManufacturerMenu();
                    break;
                case 3:
                    averagePriceByTypeMenu();
                    break;
                case 4:
                    showCarsSortedByYear();
                    break;
                case 5:
                    showStatisticsByType();
                    break;
                case 6:
                    showOldestAndNewest();
                    break;
                case 7:
                    dealership.printAllCars();
                    break;
                case 8:
                    filterByMileageMenu();
                    break;
                case 9:
                    sortByPriceMenu();
                    break;
                case 10:
                    topExpensiveMenu();
                    break;
                case 11:
                    showAverageMileage();
                    break;
                case 12:
                    groupByManufacturerMenu();
                    break;
                case 13:
                    carParkMenu();
                    break;
                case 14:
                    modelManagerMenu();
                    break;
                case 15:
                    showFullStatistics();
                    break;
                case 0:
                    System.out.println("Приходите еще!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    // ДОБАВЛЕНИЕ МАШИНЫ
    private void addCarMenu() {
        System.out.println("\nДОБАВЛЕНИЕ НОВОЙ МАШИНЫ");
        try {
            System.out.print("VIN: ");
            String vin = scanner.nextLine();

            System.out.print("Модель: ");
            String model = scanner.nextLine();

            System.out.print("Производитель: ");
            String manufacturer = scanner.nextLine();

            System.out.print("Год выпуска: ");
            int year = scanner.nextInt();

            System.out.print("Пробег (км): ");
            int mileage = scanner.nextInt();

            System.out.print("Цена: ");
            double price = scanner.nextDouble();
            scanner.nextLine();

            System.out.println("Тип автомобиля:");
            CarType[] types = CarType.values();
            for (int i = 0; i < types.length; i++) {
                System.out.println("  " + (i + 1) + ". " + types[i]);
            }
            System.out.print("Выберите тип (номер): ");
            int typeChoice = scanner.nextInt() - 1;
            scanner.nextLine();

            if (typeChoice < 0 || typeChoice >= types.length) {
                System.out.println("Неверный тип!");
                return;
            }

            CarType type = types[typeChoice];
            Car car = new Car(vin, model, manufacturer, year, mileage, price, type);
            dealership.addCar(car);

            this.carManager = new CarManager(dealership.getAllCars());

        } catch (InputMismatchException e) {
            System.out.println("Ошибка ввода! Введите корректные данные.");
            scanner.nextLine();
        }
    }

    // ПОИСК ПО ПРОИЗВОДИТЕЛЮ
    private void findCarsByManufacturerMenu() {
        System.out.println("\nПОИСК МАШИН ПО ПРОИЗВОДИТЕЛЮ");
        System.out.print("Введите производителя: ");
        String manufacturer = scanner.nextLine();

        List<Car> found = dealership.findByManufacturer(manufacturer);

        if (found.isEmpty()) {
            System.out.println("Машины производителя '" + manufacturer + "' не найдены.");
        } else {
            System.out.println("Найдено машин: " + found.size());
            found.forEach(System.out::println);
        }
    }

    // СРЕДНЯЯ ЦЕНА ПО ТИПУ
    private void averagePriceByTypeMenu() {
        System.out.println("\nСРЕДНЯЯ ЦЕНА ПО ТИПУ");
        for (CarType type : CarType.values()) {
            double avg = dealership.averagePriceByType(type);
            if (avg > 0) {
                System.out.printf("  %-12s: %.2f руб.\n", type, avg);
            }
        }
    }

    // СПИСОК МАШИН ПО ГОДУ
    private void showCarsSortedByYear() {
        System.out.println("\nМАШИНЫ ОТ НОВЫХ К СТАРЫМ");
        List<Car> sorted = dealership.sortedByYear();
        sorted.forEach(System.out::println);
    }

    // СТАТИСТИКА ПО ТИПАМ
    private void showStatisticsByType() {
        System.out.println("\nСТАТИСТИКА ПО ТИПАМ");
        Map<CarType, Long> stats = dealership.statisticsByType();

        if (stats.isEmpty()) {
            System.out.println("Нет машин в автоцентре.");
            return;
        }

        stats.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry ->
                        System.out.printf("  %-12s: %d машин\n", entry.getKey(), entry.getValue())
                );
        System.out.println("Всего машин: " + dealership.getCarCount());
    }

    // САМАЯ СТАРАЯ И НОВАЯ
    private void showOldestAndNewest() {
        System.out.println("\nСАМАЯ СТАРАЯ И НОВАЯ МАШИНА");

        Optional<Car> oldest = dealership.oldestCar();
        if (oldest.isPresent()) {
            System.out.println("Самая старая: " + oldest.get());
        } else {
            System.out.println("Нет машин");
        }

        Optional<Car> newest = dealership.newestCar();
        if (newest.isPresent()) {
            System.out.println("Самая новая: " + newest.get());
        } else {
            System.out.println("Нет машин");
        }
    }

    // ФИЛЬТРАЦИЯ ПО ПРОБЕГУ
    private void filterByMileageMenu() {
        System.out.println("\nМАШИНЫ С ПРОБЕГОМ < 50 000 КМ");
        List<Car> filtered = carManager.filteringCar();
        if (filtered.isEmpty()) {
            System.out.println("Нет машин с пробегом меньше 50 000 км.");
        } else {
            filtered.forEach(System.out::println);
            System.out.println("Всего: " + filtered.size() + " машин");
        }
    }

    // СОРТИРОВКА ПО ЦЕНЕ
    private void sortByPriceMenu() {
        System.out.println("\nМАШИНЫ, ОТСОРТИРОВАННЫЕ ПО ЦЕНЕ (по убыванию)");
        List<Car> sorted = carManager.sortedPrice();
        if (sorted.isEmpty()) {
            System.out.println("Нет машин.");
        } else {
            sorted.forEach(System.out::println);
            System.out.println("Всего: " + sorted.size() + " машин");
        }
    }

    // ТОП-N САМЫХ ДОРОГИХ
    private void topExpensiveMenu() {
        System.out.println("\nТОП-N САМЫХ ДОРОГИХ МАШИН");
        try {
            System.out.print("Введите количество машин для вывода: ");
            int limit = scanner.nextInt();
            scanner.nextLine();

            if (limit <= 0) {
                System.out.println("Количество должно быть больше 0!");
                return;
            }

            List<Car> top = carManager.topPrice(limit);
            if (top.isEmpty()) {
                System.out.println("Нет машин.");
            } else {
                top.forEach(System.out::println);
                System.out.println("Показано: " + top.size() + " машин");
            }
        } catch (InputMismatchException e) {
            System.out.println("Ошибка ввода!");
            scanner.nextLine();
        }
    }

    // СРЕДНИЙ ПРОБЕГ
    private void showAverageMileage() {
        System.out.println("\nСРЕДНИЙ ПРОБЕГ ВСЕХ МАШИН");
        double avg = carManager.averageMileage();
        System.out.printf("%.2f км\n", avg);
    }

    // ГРУППИРОВКА ПО ПРОИЗВОДИТЕЛЮ
    private void groupByManufacturerMenu() {
        System.out.println("\nГРУППИРОВКА МАШИН ПО ПРОИЗВОДИТЕЛЮ");
        Map<String, List<Car>> grouped = carManager.groupByManufacturer();

        if (grouped.isEmpty()) {
            System.out.println("Нет машин.");
            return;
        }

        grouped.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> {
                    System.out.println("\nПроизводитель: " + entry.getKey() + " (" + entry.getValue().size() + " машин)");
                    entry.getValue().forEach(car -> System.out.println("  " + car));
                });
    }

    // CARPARK (массив годов выпуска)
    private void carParkMenu() {
        System.out.println("\nCARPARK - МАССИВ ГОДОВ ВЫПУСКА");

        // Выводим все годы
        System.out.println("Годы выпуска 50 случайных машин:");
        int[] years = carPark.getYears();
        for (int i = 0; i < years.length; i++) {
            System.out.print(years[i] + " ");
            if ((i + 1) % 10 == 0) System.out.println(); // по 10
        }
        System.out.println();

        // Машины после 2015
        System.out.print("\nМашины после 2015 года: ");
        carPark.printCarAfter2015();
        System.out.println();

        // Средний возраст
        System.out.printf("Средний возраст авто: %.2f лет\n", carPark.averageAge());
    }

    // CAR MODEL MANAGER
    private void modelManagerMenu() {
        System.out.println("\nCAR MODEL MANAGER");

        System.out.println("\n1. Вывод моделей (удаление дубликатов, сортировка):");
        modelManager.modelManagement();

        System.out.println("\n2. Замена Tesla на ELECTRO_CAR:");
        modelManager.electroCar();
    }

    // ПОЛНАЯ СТАТИСТИКА
    private void showFullStatistics() {
        System.out.println("       ПОЛНАЯ СТАТИСТИКА АВТОЦЕНТРА");
        System.out.println();

        // 1. Общая информация
        System.out.println("\nОБЩАЯ ИНФОРМАЦИЯ:");
        System.out.println("  Всего машин: " + dealership.getCarCount());

        // 2. Статистика по типам
        System.out.println("\nСТАТИСТИКА ПО ТИПАМ:");
        Map<CarType, Long> stats = dealership.statisticsByType();
        stats.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry ->
                        System.out.printf("  %-12s: %d машин\n", entry.getKey(), entry.getValue())
                );

        // 3. Средние цены по типам
        System.out.println("\nСРЕДНИЕ ЦЕНЫ ПО ТИПАМ:");
        for (CarType type : CarType.values()) {
            double avg = dealership.averagePriceByType(type);
            if (avg > 0) {
                System.out.printf("  %-12s: %.2f руб.\n", type, avg);
            }
        }

        // 4. Самая старая и новая
        System.out.println("\nКРАЙНИЕ ЗНАЧЕНИЯ:");
        dealership.oldestCar().ifPresent(car ->
                System.out.println("Самая старая: " + car.getManufacturer() + " " + car.getModel() +
                        " (" + car.getYear() + " год)")
        );
        dealership.newestCar().ifPresent(car ->
                System.out.println("Самая новая: " + car.getManufacturer() + " " + car.getModel() +
                        " (" + car.getYear() + " год)")
        );

        // 5. Средний пробег
        System.out.println("\nСРЕДНИЙ ПРОБЕГ:");
        System.out.printf("  %.2f км\n", carManager.averageMileage());

        // 6. Производители
        System.out.println("\nПРОИЗВОДИТЕЛИ:");
        Map<String, List<Car>> grouped = carManager.groupByManufacturer();
        grouped.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry ->
                        System.out.printf("  %-12s: %d машин\n", entry.getKey(), entry.getValue().size())
                );

        // 7. Машины с малым пробегом
        System.out.println("\nМАШИНЫ С ПРОБЕГОМ < 50 000 КМ:");
        List<Car> lowMileage = carManager.filteringCar();
        System.out.println("  Количество: " + lowMileage.size());
        lowMileage.forEach(car -> System.out.println("  - " + car.getModel() + " (" + car.getMileage() + " км)"));

        // 8. CarPark информация
        System.out.println("\nCARPARK (СЛУЧАЙНЫЕ ГОДЫ):");
        System.out.printf("  Средний возраст: %.2f лет\n", carPark.averageAge());
        System.out.print("  Машины после 2015: ");
        carPark.printCarAfter2015();
        System.out.println();

    }
}