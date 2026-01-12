package by.parakhnevich.msscbrewery.web.model;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

/**
 * Created by agallochum on 2026-01-12
 */
@Data
@Builder
public class CustomerDto {

    private UUID id;
    private String customerName;
}
