package com.cloudcrm;
import jakarta.persistence.*;
@Entity public class Contact {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;
 @Column(nullable=false) public String tenant;
 public String name; public String email; public String company; public String stage;
 protected Contact(){}
 Contact(String tenant,ContactInput input){this.tenant=tenant; update(input);}
 void update(ContactInput input){name=input.name();email=input.email();company=input.company();stage=input.stage();}
}
