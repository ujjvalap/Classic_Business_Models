package com.classicbusinessmodel.classicbusinessmodel.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity
@Table(name = "productlines")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductLine {

    @Id
    @Column(name = "productLine", length = 50)
    private String productLine;

    @Column(columnDefinition = "TEXT")
    private String textDescription;

    @Column(columnDefinition = "MEDIUMTEXT")
    private String htmlDescription;

    private byte[] image;
}