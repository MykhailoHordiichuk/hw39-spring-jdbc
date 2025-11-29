package ua.hillel.hw39;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ua.hillel.hw39.config.AppConfig;
import ua.hillel.hw39.dao.CustomerDao;
import ua.hillel.hw39.model.Customer;

import java.util.List;

public class App {

    public static void main(String[] args) {
        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        try {
            CustomerDao customerDao = context.getBean(CustomerDao.class);

            Customer c1 = new Customer(null, "John Smith", "john.smith@example.com", "SSN-111");
            Customer c2 = new Customer(null, "Anna Brown", "anna.brown@example.com", "SSN-222");

            customerDao.save(c1);
            customerDao.save(c2);

            System.out.println("All customers:");
            List<Customer> customers = customerDao.findAll();
            for (Customer customer : customers) {
                System.out.println(customer);
            }

            if (!customers.isEmpty()) {
                Customer first = customers.get(0);
                Customer found = customerDao.findById(first.getId());
                System.out.println("Found by id: " + found);

                first.setEmail("updated.email@example.com");
                customerDao.update(first);
                System.out.println("After update: " + customerDao.findById(first.getId()));

                customerDao.deleteById(first.getId());
                System.out.println("After delete:");
                for (Customer c : customerDao.findAll()) {
                    System.out.println(c);
                }
            }
        } finally {
            context.close();
        }
    }
}