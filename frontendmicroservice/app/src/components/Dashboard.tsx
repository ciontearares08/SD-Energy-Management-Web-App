import React, { useState, useEffect } from 'react';

import ThemeSwitcher from './ThemeSwitcher';
import UserTable from './UserTable';
import DeviceTable from './DeviceTable';
import UserModal from './UserModal';
import DeviceModal from './DeviceModal';

import { User } from '../model/user.model';
import { Device } from '../model/device.model';

import { UserService } from '../service/UserService';
import { DeviceService } from '../service/DeviceService';

import '../App.css';

const EMPTY_USER: User = {
    id: '',
    name: '',
    address: '',
    age: 0,
    password: '',
    role: ''
};

const EMPTY_DEVICE: Device = {
    id: '',
    name: '',
    description: '',
    maxHourlyConsumption: 0,
    userId: '',
};

const Dashboard: React.FC = () => {
    const [tab, setTab] = useState<'users' | 'devices'>('users');

    const [users, setUsers] = useState<User[]>([]);
    const [devices, setDevices] = useState<Device[]>([]);

    const [selectedUser, setSelectedUser] = useState<User | null>(null);
    const [selectedDevice, setSelectedDevice] = useState<Device | null>(null);

    const [theme, setTheme] = useState<'light' | 'dark'>('light');
    const [loading, setLoading] = useState<boolean>(true);
    const [isError, setIsError] = useState<boolean>(false);

    const [isUserModalOpen, setIsUserModalOpen] = useState(false);
    const [isDeviceModalOpen, setIsDeviceModalOpen] = useState(false);

    const [isUserUpdateMode, setIsUserUpdateMode] = useState(false);
    const [isDeviceUpdateMode, setIsDeviceUpdateMode] = useState(false);

    // -----------------------------------------
    // Fetch data
    // -----------------------------------------
    const fetchData = async () => {
        setLoading(true);
        setIsError(false);

        try {
            const [usersRes, devicesRes] = await Promise.all([
                UserService.getUsers(),
                DeviceService.getAllDevices()
            ]);

            setUsers(usersRes);
            setDevices(devicesRes);
        } catch (error) {
            console.error("Failed to fetch data:", error);
            setIsError(true);
        } finally {
            setLoading(false);
        }
    };

    // fetch on tab change
    useEffect(() => {
        fetchData();
    }, [tab]);

    // -----------------------------------------
    // CRUD operations
    // -----------------------------------------
    const handleUserAdd = async (user: User) => {
        await UserService.addUser(user);
        setIsUserModalOpen(false);
    };

    const handleUserUpdate = async (user: User) => {
        if (!user.id) return;
        await UserService.updateUser(user.id, user);
        setIsUserModalOpen(false);
    };

    const handleUserDelete = async (user: User) => {
        if (!user.id) return;
        await UserService.deleteUser(user.id);
        await fetchData();
        setSelectedUser(null);
    };

    const handleDeviceAdd = async (device: Device) => {
        await DeviceService.addDevice(device);
        setIsDeviceModalOpen(false);
    };

    const handleDeviceUpdate = async (device: Device) => {
        if (!device.id) return;
        await DeviceService.updateDevice(device.id, device);
        setIsDeviceModalOpen(false);
    };

    const handleDeviceDelete = async (device: Device) => {
        if (!device.id) return;
        await DeviceService.deleteDevice(device.id);
        await fetchData();
        setSelectedDevice(null);
    };

    // -----------------------------------------
    // FIX: Refresh when modals close (after add/update)
    // -----------------------------------------
    useEffect(() => {
        if (!isUserModalOpen && !isDeviceModalOpen) {
            fetchData();
        }
    }, [isUserModalOpen, isDeviceModalOpen]);

    return (
        <div className="app-container">
            <ThemeSwitcher onThemeChange={setTheme} />
            <h1>Admin Dashboard</h1>

            {/* Tabs */}
            <div className="tab-buttons">
                <button onClick={() => setTab('users')} disabled={tab === 'users'}>
                    Users
                </button>
                <button onClick={() => setTab('devices')} disabled={tab === 'devices'}>
                    Devices
                </button>
            </div>

            {/* Action Buttons */}
            <div className="actions">
                {tab === 'users' && (
                    <>
                        <button onClick={() => { setIsUserModalOpen(true); setIsUserUpdateMode(false); }}>
                            Add User
                        </button>
                        <button
                            onClick={() => selectedUser && (setIsUserModalOpen(true), setIsUserUpdateMode(true))}
                            disabled={!selectedUser}
                        >
                            Edit User
                        </button>
                        <button
                            onClick={() => selectedUser && handleUserDelete(selectedUser)}
                            disabled={!selectedUser}
                        >
                            Delete User
                        </button>
                    </>
                )}

                {tab === 'devices' && (
                    <>
                        <button onClick={() => { setIsDeviceModalOpen(true); setIsDeviceUpdateMode(false); }}>
                            Add Device
                        </button>
                        <button
                            onClick={() => selectedDevice && (setIsDeviceModalOpen(true), setIsDeviceUpdateMode(true))}
                            disabled={!selectedDevice}
                        >
                            Edit Device
                        </button>
                        <button
                            onClick={() => selectedDevice && handleDeviceDelete(selectedDevice)}
                            disabled={!selectedDevice}
                        >
                            Delete Device
                        </button>
                    </>
                )}
            </div>

            {/* Tables */}
            {tab === 'users' ? (
                <UserTable
                    data={users}
                    theme={theme}
                    loading={loading}
                    isError={isError}
                    onRowSelected={state => setSelectedUser(state.selectedRows[0] ?? null)}
                />
            ) : (
                <DeviceTable
                    data={devices}
                    theme={theme}
                    loading={loading}
                    isError={isError}
                    onRowSelected={state => setSelectedDevice(state.selectedRows[0] ?? null)}
                />
            )}

            {/* User Modal */}
            <UserModal
                isOpen={isUserModalOpen}
                isUpdateMode={isUserUpdateMode}
                initialUser={selectedUser ?? EMPTY_USER}
                onClose={() => setIsUserModalOpen(false)}
                onAdd={handleUserAdd}
                onUpdate={handleUserUpdate}
            />

            {/* Device Modal */}
            <DeviceModal
                isOpen={isDeviceModalOpen}
                isUpdateMode={isDeviceUpdateMode}
                initialDevice={selectedDevice ?? EMPTY_DEVICE}
                onClose={() => setIsDeviceModalOpen(false)}
                onAdd={handleDeviceAdd}
                onUpdate={handleDeviceUpdate}
            />
        </div>
    );
};

export default Dashboard;
