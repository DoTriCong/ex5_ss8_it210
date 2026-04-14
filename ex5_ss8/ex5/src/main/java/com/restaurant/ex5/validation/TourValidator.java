package com.restaurant.ex5.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import com.restaurant.ex5.dto.TourDto;

import java.time.LocalDate;

public class TourValidator implements ConstraintValidator<TourConstraint, TourDto> {
    @Override
    public boolean isValid(TourDto dto, ConstraintValidatorContext context) {
        if (dto == null) return false;

        boolean valid = true;
        context.disableDefaultConstraintViolation();

        if (dto.getTourCode() == null || !dto.getTourCode().matches("^(VN_|INT_)\\d{5}$")) {
            context.buildConstraintViolationWithTemplate("Mã tour không hợp lệ")
                    .addPropertyNode("tourCode").addConstraintViolation();
            valid = false;
        }

        if (dto.getAdultPrice() == null || dto.getAdultPrice() <= 0) {
            context.buildConstraintViolationWithTemplate("Giá người lớn phải > 0")
                    .addPropertyNode("adultPrice").addConstraintViolation();
            valid = false;
        }

        if (dto.getChildPrice() == null || dto.getChildPrice() <= 0) {
            context.buildConstraintViolationWithTemplate("Giá trẻ em phải > 0")
                    .addPropertyNode("childPrice").addConstraintViolation();
            valid = false;
        }

        if (dto.getAdultPrice() != null && dto.getChildPrice() != null &&
                dto.getChildPrice() > dto.getAdultPrice()) {
            context.buildConstraintViolationWithTemplate("Giá trẻ em phải <= giá người lớn")
                    .addPropertyNode("childPrice").addConstraintViolation();
            valid = false;
        }

        if (dto.getStartDate() == null || dto.getStartDate().isBefore(LocalDate.now())) {
            context.buildConstraintViolationWithTemplate("Ngày khởi hành phải từ hôm nay trở đi")
                    .addPropertyNode("startDate").addConstraintViolation();
            valid = false;
        }

        if (dto.getEndDate() == null || (dto.getStartDate() != null && !dto.getEndDate().isAfter(dto.getStartDate()))) {
            context.buildConstraintViolationWithTemplate("Ngày kết thúc phải sau ngày khởi hành")
                    .addPropertyNode("endDate").addConstraintViolation();
            valid = false;
        }

        return valid;
    }

}
