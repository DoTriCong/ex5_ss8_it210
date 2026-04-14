package com.restaurant.ex5.dto;

import com.restaurant.ex5.validation.TourConstraint;

import java.time.LocalDate;

@TourConstraint
public class TourDto {
    private String tourCode;
    private Double adultPrice;
    private Double childPrice;
    private LocalDate startDate;
    private LocalDate endDate;

    public String getTourCode() { return tourCode; }
    public void setTourCode(String tourCode) { this.tourCode = tourCode; }

    public Double getAdultPrice() { return adultPrice; }
    public void setAdultPrice(Double adultPrice) { this.adultPrice = adultPrice; }

    public Double getChildPrice() { return childPrice; }
    public void setChildPrice(Double childPrice) { this.childPrice = childPrice; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
}
