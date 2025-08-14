package com.santacruz.user.application.mapper;

import com.santacruz.user.domain.model.Phones;
import com.santacruz.user.infrastructure.controllers.inbound.dto.PhonesDto;
import org.springframework.stereotype.Component;

@Component
public class PhonesMapper {

    public static Phones toPhone(PhonesDto dto) {
        if (dto == null) {
            return null;
        }
        Phones phone = new Phones();
        phone.setNumber(dto.getNumber());
        phone.setCitycode(dto.getCitycode());
        phone.setContrycode(dto.getCountrycode());
        return phone;
    }

    public static PhonesDto toDto(Phones phone) {
        if (phone == null) {
            return null;
        }
        PhonesDto dto = new PhonesDto();
        dto.setNumber(phone.getNumber());
        dto.setCitycode(phone.getCitycode());
        dto.setCountrycode(phone.getContrycode());
        return dto;
    }
}
