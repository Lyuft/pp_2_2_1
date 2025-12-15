package hiber.dao;

import hiber.model.Car;
import hiber.model.User;
import org.hibernate.Query;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.TypedQuery;
import java.util.List;

@Repository
public class UserDaoImp implements UserDao {

   @Autowired
   private SessionFactory sessionFactory;

   @Override
   public void addUserAndCar(User user, Car car) {
      sessionFactory.getCurrentSession().save(user);
       sessionFactory.getCurrentSession().save(car);
   }

   @Override
   public List<User> listUsers() {
       String hql = "from User u left join fetch u.userCar";
      TypedQuery<User> query=sessionFactory.getCurrentSession().createQuery(hql, User.class);
      return query.getResultList();
   }

    @Override
    public User getUserByCar(Car car) {
        Query<User> query = sessionFactory.getCurrentSession().createQuery("from User u left join fetch u.userCar where u.userCar.model = :model and u.userCar.series = :series", User.class);
        query.setParameter("model",car.getModel());
        query.setParameter("series" , car.getSeries());
        return query.uniqueResult();
    }

}
