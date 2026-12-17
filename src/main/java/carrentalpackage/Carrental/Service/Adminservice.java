package carrentalpackage.Carrental.Service;

import carrentalpackage.Carrental.DTO.AdminDto;
import carrentalpackage.Carrental.Entity.AdminEntity;
import carrentalpackage.Carrental.Respository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class Adminservice {
    @Autowired
    private AdminRepository adminRepository; //query logic =>save=>insert ,findall=>seletion * from admin,findid =>seletion * from admin where id=?   object creation

    public  String Adminreglogic(AdminDto adminDto){
        AdminEntity savedata=new AdminEntity(adminDto.getAdminid(), adminDto.getRole(), adminDto.getPassword());
        adminRepository.save(savedata);
        return "admin data stored successfull";
    }
    public List<AdminDto> Displayalllogic(){
        List<AdminEntity> getdataall= adminRepository.findAll();// select *from admin;
        List<AdminDto> transfer= new ArrayList<>();
        for(AdminEntity getdata:getdataall){
            AdminDto adminDto= new AdminDto();
            adminDto.setSerialno(getdata.getSerialno());
            adminDto.setAdminid(getdata.getAdminid());
            adminDto.setRole(getdata.getRole());
            adminDto.setPassword("not provided");
            transfer.add(adminDto);
        }
        return  transfer;
    }


    public List<AdminDto> Displayparticularadminidlogic(String adminid){
        Optional<AdminEntity> getdataall= adminRepository.findByAdminid(adminid);//1
        List<AdminDto> transfer= new ArrayList<>();
        System.out.println("result:"+getdataall.isPresent());
        if(getdataall.isPresent()){
            AdminEntity adminEntity= getdataall.get();// get
            AdminDto data= new AdminDto(adminEntity.getSerialno(),adminEntity.getAdminid(), adminEntity.getRole(), "not provide");
            transfer.add(data);
        }
        else {
            AdminDto data= new AdminDto(0,"not get data", "not get data", "not get data");
            transfer.add(data);
        }
        return  transfer;

    }


    public List<AdminDto> Displayparticularlogic(int id){
        Optional<AdminEntity> getdataall= adminRepository.findById(id);//1
        List<AdminDto> transfer= new ArrayList<>();
        System.out.println("result:"+getdataall.isPresent());
        if(getdataall.isPresent()){
            AdminEntity adminEntity= getdataall.get();// get
            AdminDto data= new AdminDto(adminEntity.getSerialno(),adminEntity.getAdminid(), adminEntity.getRole(), "not provide");
            transfer.add(data);
        }
        else {
            AdminDto data= new AdminDto(0,"not get data", "not get data", "not get data");
            transfer.add(data);
        }
        return  transfer;

    }


    public boolean Loginlogic(AdminDto adminDto){
        Optional<AdminEntity> check= adminRepository.findByAdminidAndPassword(adminDto.getAdminid(), adminDto.getPassword());

        return   check.isPresent();
    }

}