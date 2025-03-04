package web.service;

import org.springframework.stereotype.Service;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;

@Service
public class CarServiceImpl implements CarService {

    private List<Car> carList;

    public CarServiceImpl() {
        carList = new ArrayList<>();
        carList.add(new Car("Audi Q8 ", "Black ", 2022));
        carList.add(new Car("BMW M5 CS ", "Blue ", 2019));
        carList.add(new Car("Ford Raptor ", "Gray ", 2021));
        carList.add(new Car("Golf Rock ", "Green ", 2020));
        carList.add(new Car("Honda Civic ", "Yellow ", 2014));
    }

    @Override
    public List<Car> getCars(int count) {
        if (count <= 0) {
            return new ArrayList<>();
        }
        if (count >= carList.size()) {
            return carList;
        }
        return carList.subList(0, count);
    }
}
