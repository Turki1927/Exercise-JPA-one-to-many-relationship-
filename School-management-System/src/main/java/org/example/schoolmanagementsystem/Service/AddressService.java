package org.example.schoolmanagementsystem.Service;

import lombok.AllArgsConstructor;
import org.example.schoolmanagementsystem.Api.ApiException;
import org.example.schoolmanagementsystem.DTO.AddressDTO;
import org.example.schoolmanagementsystem.Model.Address;
import org.example.schoolmanagementsystem.Model.Teacher;
import org.example.schoolmanagementsystem.Repository.AddressRepository;
import org.example.schoolmanagementsystem.Repository.TeacherRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AddressService {
    final  private AddressRepository addressRepository;
    private  final TeacherRepository teacherRepository;
    public List<Address> getAllAddress(){
        return addressRepository.findAll();
    }



    public  void addAddress(AddressDTO addressDTO){
        Teacher teacher=teacherRepository.findTeacherById(addressDTO.getTeacher_id());
        if(teacher==null){
            throw  new ApiException("Address not found");
        }

        Address address= new Address(null,addressDTO.getArea(), addressDTO.getStreet(),addressDTO.getBuildingNumber(),teacher);

        addressRepository.save(address);

    }



    public void  updateAddress(AddressDTO addressDTO){
        Address address= addressRepository.findFirstById(addressDTO.getTeacher_id());
        if(address == null){
            throw  new ApiException("Not found");
        }

        address.setArea(addressDTO.getArea());
        address.setStreet(addressDTO.getStreet());
        address.setBuildingNumber(addressDTO.getBuildingNumber());

        addressRepository.save(address);

    }


    public  void deleteAddress(Integer id){
        Address address = addressRepository.findFirstById(id);
        if(address==null){
            throw new ApiException("Address not found");
        }

        addressRepository.delete(address);

    }



}
