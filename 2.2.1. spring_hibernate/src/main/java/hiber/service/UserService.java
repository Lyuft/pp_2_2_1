package hiber.service;

import hiber.model.Car;
import hiber.model.User;

import java.util.List;

public interface UserService {
    void addUserAndCar(User user, Car car);
    List<User> listUsers();
    User getUserByCar(Car car);
}
