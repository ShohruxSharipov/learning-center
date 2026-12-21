package uz.pdp.payment.repository;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import uz.pdp.payment.entity.Payment;
import uz.pdp.payment.exceptions.PaymentNotFound;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class PaymentRepository {
    private final JdbcTemplate template;
    private final RowMapper<Payment> rowmapper = (rs, rowNum) -> Payment.builder()
            .id(rs.getInt("id"))
            .studentName(rs.getString("student_name"))
            .amount(rs.getDouble("amount"))
            .type(rs.getString("type"))
            .date(rs.getDate("date"))
            .receipt(rs.getString("reciept"))
            .build();

    public PaymentRepository(JdbcTemplate template) {
        this.template = template;
    }

    public void save(Payment payment) {
        String sql = "insert into payments (student_name, amount, type, date, reciept) values (?, ?, ?, ?, ?)";
        template.update(sql,payment.getStudentName(), payment.getAmount(),payment.getType(),payment.getDate(),payment.getReceipt());
    }

    public Payment getById(Integer id) {
        String sql = "select * from payments where id = ?";
        Payment payment;
        try {
            payment = template.queryForObject(sql, rowmapper, id);
        } catch (Exception e) {
            throw new PaymentNotFound("Payment not found with given id: " + id);
        }
        return payment;
    }


    public List<Payment> getByType(String type) {
        String sql = "select * from payments where type = ?";

        return template.query(sql, rowmapper, type);
    }

    public List<Payment> getAll() {
        String sql = "select * from payments";
        return template.query(sql, rowmapper);
    }

    public Double getTotalAmount() {
        String sql = "select sum(amount) from payments";

        return template.queryForObject(sql, (rs, rowNum) -> rs.getDouble(1));
    }

    public void delete(Integer id) {
        System.out.println("DAO hit");
        String sql = "delete from payments where id=?";

        template.update(sql,id);
    }
}
