package carrentalpackage.Carrental.Respository;

import carrentalpackage.Carrental.Entity.AdminEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
// query method
public interface AdminRepository extends JpaRepository<AdminEntity,Integer> {

    Optional<AdminEntity> findByAdminid(String adminid);
    //select * from admin where adminid=?;

    Optional<AdminEntity> findByAdminidAndPassword(String adminid,String password);
    //Select * from admin where adminid=? and password=?
}