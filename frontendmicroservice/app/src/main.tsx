import ReactDOM from 'react-dom/client';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';

import Login from './components/Login';
import Dashboard from './components/Dashboard';
import ClientDevices from './components/ClientDevices';
import DeviceConsumption from './components/DeviceConsumption';
import Unauthorized from './components/Unauthorized';
import AuthenticatedRouteGuard from './config/authenticatedRouteGuard';
import MainLayout from './components/MainLayout'; // ✅ Importă Layout-ul

const root = ReactDOM.createRoot(document.getElementById('root')!);
root.render(
    <Router>
        <Routes>
            {/* Rute Publice */}
            <Route path="/" element={<Navigate to="/login" />} />
            <Route path="/login" element={<Login />} />
            <Route path="/unauthorized" element={<Unauthorized />} />

            {/* ✅ Rute Protejate învelite în MainLayout (pentru Chat & WebSocket) */}
            <Route element={<MainLayout />}>
                
                <Route element={<AuthenticatedRouteGuard requiredRole="ADMIN" />}>
                    <Route path="/dashboard" element={<Dashboard />} />
                </Route>

                <Route element={<AuthenticatedRouteGuard requiredRole="CLIENT" />}>
                    <Route path="/devices" element={<ClientDevices />} />
                    <Route path="/devices/:deviceId/consumption" element={<DeviceConsumption />} />
                </Route>

            </Route>

            <Route path="*" element={<h1>Page Not Found</h1>} />
        </Routes>
    </Router>
);