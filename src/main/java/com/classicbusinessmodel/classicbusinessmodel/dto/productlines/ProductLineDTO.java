
package com.classicbusinessmodel.classicbusinessmodel.dto.productlines;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductLineDTO {

    private String productLine;

    private String textDescription;

    private String htmlDescription;

    private String image;
}

