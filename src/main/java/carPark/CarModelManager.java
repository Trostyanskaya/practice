package carPark;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CarModelManager {
    private List<String> models;

    public CarModelManager(List<String> models) {
        this.models = new ArrayList<>(models);
    }

    private List<String> getUniqueSortedModels() {
        return models.stream()
                .distinct()
                .sorted(Collections.reverseOrder())
                .toList();
    }

    public void modelManagement() {
        List<String> unique = getUniqueSortedModels();

        System.out.println("Модели после удаления дубликатов и сортировки (обратный порядок):");
        for (String model : unique) {
            System.out.println(model);
        }
        Set<String> modelsSet = new HashSet<>(unique);
    }

    public void electroCar() {
        List<String> unique = getUniqueSortedModels();
        List<String> electro = new LinkedList<>();
        for (String model: unique) {
            if (model.contains("Tesla")) {
                electro.add("ELECTRO_CAR");
            } else {
                electro.add(model);
            }
        }
        System.out.println("Результат замены Tesla на ELECTRO_CAR:");
        System.out.println(electro);
    }
}
