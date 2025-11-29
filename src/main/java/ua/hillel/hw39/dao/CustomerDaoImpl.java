package ua.hillel.hw39.dao;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import ua.hillel.hw39.model.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CustomerDaoImpl implements CustomerDao {

    private final JdbcTemplate jdbcTemplate;

    public CustomerDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private RowMapper<Customer> customerRowMapper() {
        return new RowMapper<Customer>() {
            @Override
            public Customer mapRow(ResultSet rs, int rowNum) throws SQLException {
                Customer customer = new Customer();
                customer.setId(rs.getLong("id"));
                customer.setFullName(rs.getString("full_name"));
                customer.setEmail(rs.getString("email"));
                customer.setSocialSecurityNumber(rs.getString("social_security_number"));
                return customer;
            }
        };
    }

    @Override
    public List<Customer> findAll() {
        String sql = "SELECT id, full_name, email, social_security_number FROM customer";
        return jdbcTemplate.query(sql, customerRowMapper());
    }

    @Override
    public Customer findById(Long id) {
        String sql = "SELECT id, full_name, email, social_security_number FROM customer WHERE id = ?";
        List<Customer> result = jdbcTemplate.query(sql, customerRowMapper(), id);
        return result.isEmpty() ? null : result.get(0);
    }

    @Override
    public void save(Customer customer) {
        String sql = "INSERT INTO customer(full_name, email, social_security_number) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql,
                customer.getFullName(),
                customer.getEmail(),
                customer.getSocialSecurityNumber());
    }

    @Override
    public void update(Customer customer) {
        String sql = "UPDATE customer SET full_name = ?, email = ?, social_security_number = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                customer.getFullName(),
                customer.getEmail(),
                customer.getSocialSecurityNumber(),
                customer.getId());
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM customer WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}