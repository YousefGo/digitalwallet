package com.example.demo.dto;
import com.example.demo.enums.CurrencyType;
import com.example.demo.enums.WalletStatus;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class WalletDTO {
    private Long id;

    @NotNull(message = "userId is required")
    private Long userId;

    @NotNull(message="balance is required")
    @DecimalMin(value = "0.00", inclusive = false,message = "balance must be >= 0")
    @Digits(integer = 15 , fraction = 2 , message ="balance format is invaled" )
    private BigDecimal balance ;

    @NotNull(message = "status is required")
    private WalletStatus status ;

    @NotNull(message = "currency is required")
    private CurrencyType currency ;

}
