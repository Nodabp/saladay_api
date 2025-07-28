package com.saladay.saladay_api.dto.discountDTO;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AppliedDiscountDTO {
    private DiscountDTO discountDTO;
}
