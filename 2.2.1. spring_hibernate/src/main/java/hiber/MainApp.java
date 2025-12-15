package hiber;

import hiber.config.AppConfig;
import hiber.model.Car;
import hiber.model.User;
import hiber.service.UserService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.sql.SQLException;
import java.util.List;

public class MainApp {
   public static void main(String[] args) throws SQLException {
      AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(AppConfig.class);

      UserService userService = context.getBean(UserService.class);

      User user1 = new User("User1", "Lastname1", "user1@mail.ru");
      Car car1 = new Car(10,"Car1");
      User user2 = new User("User2", "Lastname2", "user2@mail.ru");
      Car car2 = new Car(20,"Car2");
      User user3 = new User("User3", "Lastname3", "user3@mail.ru");
      Car car3 = new Car(30,"Car3");
      User user4 = new User("User4", "Lastname4", "user4@mail.ru");
      Car car4 = new Car(40,"Car4");
      user1.setUserCar(car1);
      user2.setUserCar(car2);
      user3.setUserCar(car3);
      user4.setUserCar(car4);

      userService.addUserAndCar(user1, car1);
      userService.addUserAndCar(user2, car2);
      userService.addUserAndCar(user3, car3);
      userService.addUserAndCar(user4, car4);

      User findUser = userService.getUserByCar(car3);

      System.out.println("Юзер был найден: " + findUser);

       List<User> users = userService.listUsers();
      for (User user : users) {
          System.out.println();
          System.out.println(user);
          System.out.println();
      }

      context.close();
   }
}
