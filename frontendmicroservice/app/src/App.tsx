import { useState, useEffect } from 'react';
import { useNavigate } from 'react-router-dom';

import './App.css';

// Components
import UserTable from './components/UserTable';
import DeviceTable from './components/DeviceTable';
import ThemeSwitcher from './components/ThemeSwitcher';
import UserModal from './components/UserModal';
import DeviceModal from './components/DeviceModal';

// Hooks
import useUserActions from './hooks/useUserActions';
import useUserModal from './hooks/useUserModal';
// @ts-ignore
import useDeviceActions from './hooks/useDeviceActions';
import useDeviceModal from './hooks/useDeviceModal';

// Services
import { UserService } from './service/UserService';
import { DeviceService } from './service/DeviceService';

// Models
import { User } from './model/user.model';
import { Device } from './model/device.model';

// Constants
import { DARK_THEME, LIGHT_THEME } from './constants/theme';

function App() {
    const navigate = useNavigate();

    const [activeTab, setActiveTab] = useState<'user' | 'device'>('user');
    const [users, setUsers] = useState<User[]>([]);
    const [devices, setDevices] = useState<Device[]>([]);
    const [selectedUser, setSelectedUser] = useState<User | null>(null);
    const [selectedDevice, setSelectedDevice] = useState<Device | null>(null);
    const [loading, setLoading] = useState<boolean>(true);
    const [isError, setIsError] = useState<boolean>(false);
    const [theme, setTheme] = useState<typeof LIGHT_THEME | typeof DARK_THEME>(LIGHT_THEME);

    // Hooks for actions & modals
    const userActions = useUserActions({ setData: setUsers, setSelectedUser, selectedUser });
    const deviceActions = useDeviceActions({ setData: setDevices, setSelectedDevice, selectedDevice });

    const {
        isModalOpen: isUserModalOpen,
        isUpdateMode: isUserUpdateMode,
        newUser,
        openModal: openUserModal,
        closeModal: closeUserModal
    } = useUserModal({ selectedUser });

    const {
        isModalOpen: isDeviceModalOpen,
        isUpdateMode: isDeviceUpdateMode,
        newDevice,
        openModal: openDeviceModal,
        closeModal: closeDeviceModal
    } = useDeviceModal({ selectedDevice });

    // Fetch data
    useEffect(() => {
        const token = sessionStorage.getItem('token');
        if (!token) {
            navigate('/login');
            return;
        }

        setIsError(false);

        const fetchData = async () => {
            setLoading(true);
            try {
                if (activeTab === 'user') {
                    const data = await UserService.getUsers();
                    setUsers(data);
                } else {
                    const data = await DeviceService.getAllDevices();
                    setDevices(data);
                }
            } catch (err) {
                console.error('Failed to fetch data:', err);
                setIsError(true);
            } finally {
                setLoading(false);
            }
        };

        fetchData();
    }, [activeTab, navigate]);

    const handleLogout = () => {
        sessionStorage.removeItem('token');
        navigate('/login');
    };

    return (
        <div className="app-container">
            <ThemeSwitcher onThemeChange={setTheme} />
            <h1>{activeTab === 'user' ? 'Users' : 'Devices'}</h1>

            {/* Tabs */}
            <div className="tab-buttons">
                <button onClick={() => setActiveTab('user')} disabled={activeTab === 'user'}>Users</button>
                <button onClick={() => setActiveTab('device')} disabled={activeTab === 'device'}>Devices</button>
            </div>

            {/* Action Buttons above table */}
            <div className="button-group">
                <button onClick={() => activeTab === 'user' ? openUserModal(false) : openDeviceModal(false)}>
                    {activeTab === 'user' ? 'Add User' : 'Add Device'}
                </button>
                <button
                    onClick={() => activeTab === 'user' ? openUserModal(true) : openDeviceModal(true)}
                    disabled={activeTab === 'user' ? !selectedUser : !selectedDevice}
                >
                    Update
                </button>
                <button
                    onClick={() => activeTab === 'user' ? userActions.handleDeleteUser() : deviceActions.handleDeleteDevice()}
                    disabled={activeTab === 'user' ? !selectedUser : !selectedDevice}
                >
                    Delete
                </button>
                <button onClick={handleLogout}>Logout</button>
            </div>

            {/* Table */}
            {activeTab === 'user' ? (
                <UserTable
                    data={users}
                    loading={loading}
                    isError={isError}
                    onRowSelected={(state) => setSelectedUser(state.selectedRows[0] || null)}
                    theme={theme}
                />
            ) : (
                <DeviceTable
                    data={devices}
                    loading={loading}
                    isError={isError}
                    onRowSelected={(state) => setSelectedDevice(state.selectedRows[0] || null)}
                    theme={theme}
                />
            )}

            {/* Modal */}
            {activeTab === 'user' ? (
                <UserModal
                    isOpen={isUserModalOpen}
                    isUpdateMode={isUserUpdateMode}
                    initialUser={newUser}
                    onClose={closeUserModal}
                    onAdd={userActions.handleAddUser}
                    onUpdate={userActions.handleUpdateUser}
                />
            ) : (
                <DeviceModal
                    isOpen={isDeviceModalOpen}
                    isUpdateMode={isDeviceUpdateMode}
                    initialDevice={newDevice}
                    onClose={closeDeviceModal}
                    onAdd={deviceActions.handleAddDevice}
                    onUpdate={deviceActions.handleUpdateDevice}
                />
            )}
        </div>
    );
}

export default App;
