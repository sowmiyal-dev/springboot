package carrentalpackage.Carrental.Controller;

import carrentalpackage.Carrental.DTO.AdminDto;
import carrentalpackage.Carrental.Entity.AdminEntity;
import carrentalpackage.Carrental.Respository.AdminRepository;
import carrentalpackage.Carrental.Service.Adminservice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin //=>crossorgin
@RequestMapping("/admin")
public class AdminController {
    // =>request or response =>postmapping=>insert,getmapping=>select,putmapping=>update,deletemapping=>delete
    @GetMapping("/get")
    public String Checkget(){
        return "hello world";
    }
    @Autowired
    private Adminservice adminservice;

    @Autowired
    private AdminRepository adminRepository;
    @PostMapping("/reg")
    public  String  AdminRegister(@RequestBody AdminDto adminDto){
        Optional<AdminEntity> find  =adminRepository.findByAdminid(adminDto.getAdminid());
        if(find.isPresent()){
            return "this admin id"+adminDto.getAdminid()+" alreadly stored in database,you will provide different id";
        }else {
            return adminservice.Adminreglogic(adminDto);
        }

    }

    @GetMapping("/Display_admin")
    public List<AdminDto> AdminDisplayAll(){
        return adminservice.Displayalllogic();
    }
    @GetMapping("/Display_particular/{id}")
    public  List<AdminDto> Displayparticular(@PathVariable(name = "id")int id){
        return adminservice.Displayparticularlogic(id);
    }
    @GetMapping("/Display_adminid/{adminid}")
    public  List<AdminDto> Displayadminid(@PathVariable(name = "adminid") String adminid){

        return  adminservice.Displayparticularadminidlogic(adminid);
    }


    @PostMapping("/login")
    public String LoginApi(@RequestBody AdminDto adminDto){
        boolean result  =adminservice.Loginlogic(adminDto);

        if(result){
            return  "login successfully";
        }else{
            return  "login failed";
        }

    }
}