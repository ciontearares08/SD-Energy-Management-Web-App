// src/components/ClientDevices.tsx
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import ClientDeviceTable from "./ClientDeviceTable";
import { Device } from "../model/device.model";
import { DeviceService } from "../service/DeviceService";

const ClientDevices = () => {
    const navigate = useNavigate();
    const [devices, setDevices] = useState<Device[]>([]);
    const [loading, setLoading] = useState<boolean>(true);
    const [isError, setIsError] = useState<boolean>(false);

    const clientId = sessionStorage.getItem("clientId");

    useEffect(() => {
        const token = sessionStorage.getItem("token");
        if (!token) {
            navigate("/login");
            return;
        }

        if (!clientId) {
            console.error("No clientId found in session storage");
            setIsError(true);
            setLoading(false);
            return;
        }

        const fetchDevices = async () => {
            setLoading(true);
            setIsError(false);

            try {
                const myDevices = await DeviceService.getDevicesForClient(clientId);
                setDevices(myDevices);
            } catch (err) {
                console.error("Failed to load devices:", err);
                setIsError(true);
            } finally {
                setLoading(false);
            }
        };

        fetchDevices();
    }, [clientId, navigate]);

    // 👉 handler pentru butonul "View consumption"
    const handleViewConsumption = (device: Device) => {
        if (!device.id) return;

        navigate(`/devices/${device.id}/consumption`, {
            state: {
                deviceName: device.name,
                maxHourlyConsumption: device.maxHourlyConsumption
            }
        });
    };

    return (
        <div className="app-container">
            <h1>My Devices</h1>

            <ClientDeviceTable
                data={devices}
                loading={loading}
                isError={isError}
                theme="light"
                onViewConsumption={handleViewConsumption}
            />
        </div>
    );
};

export default ClientDevices;
