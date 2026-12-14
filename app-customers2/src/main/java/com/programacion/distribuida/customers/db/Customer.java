package com.programacion.distribuida.customers.db;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "customers", schema = "public")
@Getter
@Setter
@ToString
public class Customer {
    @Id
    private Long id;
    private String name;
    private String email;
    @Version
    private Integer version;
}
