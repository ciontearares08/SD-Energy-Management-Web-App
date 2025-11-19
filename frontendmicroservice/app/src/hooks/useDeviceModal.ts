import { useState } from "react";
import { Device } from "../model/device.model";

interface Props {
    selectedDevice?: Device | null;
}

export default function useDeviceModal({ selectedDevice }: Props) {
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [isUpdateMode, setIsUpdateMode] = useState(false);
    const [newDevice, setNewDevice] = useState<Device>({
        id: "",
        name: "",
        description: "",
        maxHourlyConsumption: 0,
        userId: ""
    });

    const openModal = (update = false, selected?: Device) => {
        setIsModalOpen(true);
        setIsUpdateMode(update);
        setNewDevice(selected || selectedDevice || { id: "", name: "", description: "", maxHourlyConsumption: 0, userId: "" });
    };

    const closeModal = () => {
        setIsModalOpen(false);
        setIsUpdateMode(false);
        setNewDevice({ id: "", name: "", description: "", maxHourlyConsumption: 0, userId: "" });
    };

    return { isModalOpen, isUpdateMode, newDevice, setNewDevice, openModal, closeModal };
}
