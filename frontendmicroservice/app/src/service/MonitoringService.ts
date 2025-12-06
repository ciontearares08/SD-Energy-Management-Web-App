import api from "../config/axiosConfig";
import { HourlyConsumption } from "../model/hourlyConsumption.model";

const MONITORING_URL = "http://localhost:8084/monitoring";

export const MonitoringService = {
    async getDailyConsumption(deviceId: string, date: string) {
        const response = await api.get<HourlyConsumption[]>(
            `${MONITORING_URL}/device/${deviceId}/day`,
            { params: { date } }
        );
        return response.data;
    }
};
