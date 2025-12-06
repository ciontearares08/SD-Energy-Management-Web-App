import api from "../config/axiosConfig";
import { Device } from "../model/device.model";

const BASE_URL = "http://localhost:8081/devices";

export const DeviceService = {
    async getAllDevices() {
        const response = await api.get(BASE_URL);
        return response.data;
    },

    async getDevicesForClient(clientId: string) {
        const response = await api.get(`${BASE_URL}/user/${clientId}`);
        return response.data;
    },

    async getDeviceById(id: string) {
        const response = await api.get(`${BASE_URL}/${id}`);
        return response.data as Device;
    },

    async addDevice(device: Omit<Device, "id">) {
        const response = await api.post(BASE_URL, device);
        return response.data;
    },

    async updateDevice(id: string, device: Device) {
        const response = await api.put(`${BASE_URL}/${id}`, device);
        return response.data;
    },

    async deleteDevice(id: string) {
        await api.delete(`${BASE_URL}/${id}`);
    }
};
