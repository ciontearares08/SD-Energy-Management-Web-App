import React, { useState, useEffect } from "react";
import { Device } from "../model/device.model";
import { User } from "../model/user.model";
import { UserService } from "../service/UserService";

interface Props {
    isOpen: boolean;
    isUpdateMode: boolean;
    initialDevice: Device;
    onClose: () => void;
    onAdd: (device: Device) => void;
    onUpdate: (device: Device) => void;
}

const DeviceModal: React.FC<Props> = ({
                                          isOpen,
                                          isUpdateMode,
                                          initialDevice,
                                          onClose,
                                          onAdd,
                                          onUpdate
                                      }) => {

    const [device, setDevice] = useState<Device>(initialDevice);
    const [users, setUsers] = useState<User[]>([]);

    useEffect(() => {
        setDevice(initialDevice);
        UserService.getUsers().then(res => setUsers(res));
    }, [initialDevice]);

    if (!isOpen) return null;

    const handleSubmit = () => {
        if (isUpdateMode) onUpdate(device);
        else onAdd(device);
        onClose();
    };

    return (
        <div className="modal">
            <h2>{isUpdateMode ? "Update Device" : "Add Device"}</h2>

            <input type="text" placeholder="Name"
                   value={device.name}
                   onChange={e => setDevice({ ...device, name: e.target.value })} />

            <input type="text" placeholder="Description"
                   value={device.description}
                   onChange={e => setDevice({ ...device, description: e.target.value })} />

            <input type="number" placeholder="Max Consumption"
                   value={device.maxHourlyConsumption}
                   onChange={e => setDevice({
                       ...device,
                       maxHourlyConsumption: Number(e.target.value)
                   })} />

            <select
                value={device.userId ?? ""}
                onChange={e => {
                    const val = e.target.value;
                    setDevice({ ...device, userId: val === "" ? null : val });
                }}
            >
            <option value="">Unassigned</option>
                {users.map(u => (
                    <option key={u.id} value={u.id}>
                        {u.name} ({u.role})
                    </option>
                ))}
            </select>

            <button onClick={handleSubmit}>Save</button>
            <button onClick={onClose}>Cancel</button>
        </div>
    );
};

export default DeviceModal;
