package com.cloudcrm;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
interface ContactRepository extends JpaRepository<Contact,Long>{List<Contact> findByTenantOrderByIdDesc(String tenant); Optional<Contact> findByIdAndTenant(Long id,String tenant);}
