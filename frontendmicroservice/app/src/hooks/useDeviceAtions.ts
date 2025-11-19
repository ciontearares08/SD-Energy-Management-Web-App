import { Device } from "../model/device.model";
import { DeviceService } from "../service/DeviceService";

interface Props {
    selectedDevice: Device | null;
    setSelectedDevice: (device: Device | null) => void;
    setData?: (devices: Device[]) => void; // ✅ optional
}

export default function useDeviceActions({ selectedDevice, setSelectedDevice, setData }: Props) {

    const handleAddDevice = async (device: Omit<Device, "id">) => {
        await DeviceService.addDevice(device);
        if (setData) {
            const data = await DeviceService.getAllDevices();
            setData(data);
        }
    };

    const handleUpdateDevice = async (device: Device) => {
        if (!device.id) return;
        await DeviceService.updateDevice(device.id, device); // ✅ trimite id și device
        if (setData) {
            const data = await DeviceService.getAllDevices();
            setData(data);
        }
    };


    const handleDeleteDevice = async () => {
        if (!selectedDevice?.id) return;
        await DeviceService.deleteDevice(selectedDevice.id);
        setSelectedDevice(null);
        if (setData) {
            const data = await DeviceService.getAllDevices();
            setData(data);
        }
    };

    return { handleAddDevice, handleUpdateDevice, handleDeleteDevice };
}
