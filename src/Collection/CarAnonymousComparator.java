package Collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

class Car {
    String brand;
    int price;
    int average;
    int modelYear;

    public Car(String brand, int price, int average, int modelYear) {
        this.brand = brand;
        this.price = price;
        this.average = average;
        this.modelYear = modelYear;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getAverage() {
        return average;
    }

    public void setAverage(int average) {
        this.average = average;
    }

    public int getModelYear() {
        return modelYear;
    }

    public void setModelYear(int modelYear) {
        this.modelYear = modelYear;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", price=" + price +
                ", average=" + average +
                ", modelYear=" + modelYear +
                '}';
    }
}

public class CarAnonymousComparator {
    public static void main(String[] args) {
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("Maruti", 600000, 22, 2021));
        cars.add(new Car("Hyundai", 800000, 18, 2023));
        cars.add(new Car("Tata", 700000, 20, 2022));


        System.out.println("Cars sorted by Average:");
        Comparator<Car> comparator = new Comparator<Car>() {
            @Override
            public int compare(Car o1, Car o2) {
                return o1.getAverage() - o2.getAverage();
            }
        };
        Collections.sort(cars, comparator);
        System.out.println(cars);

        System.out.println();
        System.out.println("Cars sorted by model:");
        Comparator<Car> c1 = new Comparator<Car>() {
            @Override
            public int compare(Car o1, Car o2) {
                return o1.getModelYear() - o2.getModelYear();
            }

        };
        Collections.sort(cars, c1);
        System.out.println(cars);
    }

}