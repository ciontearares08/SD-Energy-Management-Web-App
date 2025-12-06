package com.dtos;

import com.entities.HourlyConsumption;

public class HourlyConsumptionDTO {

    private int hour;
    private double energyKwh;

    public HourlyConsumptionDTO() {}

    public HourlyConsumptionDTO(int hour, double energyKwh) {
        this.hour = hour;
        this.energyKwh = energyKwh;
    }

    public static HourlyConsumptionDTO fromEntity(HourlyConsumption entity) {
        return new HourlyConsumptionDTO(entity.getHour(), entity.getEnergyKwh());
    }

    public int getHour() { return hour; }
    public void setHour(int hour) { this.hour = hour; }

    public double getEnergyKwh() { return energyKwh; }
    public void setEnergyKwh(double energyKwh) { this.energyKwh = energyKwh; }
}
