// src/main.tsx (sau ce fișier folosești pentru router)
import ReactDOM from 'react-dom/client';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';

import Login from './components/Login';
import Dashboard from './components/Dashboard';
import ClientDevices from './components/ClientDevices';
import DeviceConsumption from './components/DeviceConsumption'; // ✅ nou
import Unauthorized from './components/Unauthorized';
import AuthenticatedRouteGuard from './config/authenticatedRouteGuard';

const root = ReactDOM.createRoot(document.getElementById('root')!);
root.render(
    <Router>
        <Routes>
            {/* Public Routes */}
            <Route path="/" element={<Navigate to="/login" />} />
            <Route path="/login" element={<Login />} />
            <Route path="/unauthorized" element={<Unauthorized />} />

            {/* Protected Routes */}
            <Route element={<AuthenticatedRouteGuard requiredRole="ADMIN" />}>
                <Route path="/dashboard" element={<Dashboard />} />
            </Route>

            <Route element={<AuthenticatedRouteGuard requiredRole="CLIENT" />}>
                <Route path="/devices" element={<ClientDevices />} />
                {/* ✅ noua rută pentru grafice */}
                <Route
                    path="/devices/:deviceId/consumption"
                    element={<DeviceConsumption />}
                />
            </Route>

            {/* Fallback */}
            <Route path="*" element={<h1>Page Not Found</h1>} />
        </Routes>
    </Router>
);
