package org.example.schoolmanagementsystem.Repository;

import org.example.schoolmanagementsystem.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address , Integer> {
    Address findFirstById(Integer id);
}
