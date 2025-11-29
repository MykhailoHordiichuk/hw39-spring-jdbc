package ua.hillel.hw39.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import ua.hillel.hw39.dao.CustomerDao;
import ua.hillel.hw39.dao.CustomerDaoImpl;
import javax.sql.DataSource;

@Configuration
public class AppConfig {

    @Bean
    public DataSource dataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.postgresql.Driver");
        dataSource.setUrl("jdbc:postgresql://localhost:5432/hw39_jdbc");
        dataSource.setUsername("annaantonova");
        dataSource.setPassword("");
        return dataSource;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
    @Bean
    public CustomerDao customerDao(JdbcTemplate jdbcTemplate) {
        return new CustomerDaoImpl(jdbcTemplate);
    }
}