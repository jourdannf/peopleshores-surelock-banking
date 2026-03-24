package com.surelock.surelockapplication.customersmicroservice.entities;
import com.surelock.surelockapplication.accountsmicroservice.entitites.Account;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Entity
// test these annotations before trying another way
@Data // generates: getters/setters, toStrings, equals, and hashCode methods
@AllArgsConstructor
@NoArgsConstructor // Jackson JSON
@Builder // Builder pattern usage
public class CustomerEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    UUID id;
    String firstName;
    String lastName;
    List<Account> accounts;
}
