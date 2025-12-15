package com.example.studentmanagementsystem.datasource.large.respository;

import com.example.studentmanagementsystem.datasource.large.enties.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {}
