// src/components/Login.tsx
import React, { useState } from 'react';
import { useNavigate, Link } from 'react-router-dom';
import axios from 'axios';
import { jwtDecode } from 'jwt-decode';
import ThemeSwitcher from './ThemeSwitcher';
import { DARK_THEME, LIGHT_THEME } from '../constants/theme';
import TokenPayload from '../model/TokenPayload';
import '../App.css';

const Login: React.FC = () => {
    const [name, setName] = useState('');        // folosim name ca username
    const [password, setPassword] = useState('');
    const [errorMessage, setErrorMessage] = useState('');
    const [, setTheme] = useState<typeof LIGHT_THEME | typeof DARK_THEME>(LIGHT_THEME);
    const navigate = useNavigate();

    const handleLogin = async (event: React.FormEvent) => {
        event.preventDefault();
        setErrorMessage('');

        try {
            const baseURL = import.meta.env.VITE_AUTH_URL || 'http://localhost:8082';

            // 🔥 Login folosind 'name'
            const response = await axios.post(`${baseURL}/auth/login`, {
                username: name,
                password,
            });

            const token = response.data.token;
            if (!token) {
                setErrorMessage('No token received');
                return;
            }

            sessionStorage.setItem('token', token);

            const decoded = jwtDecode<TokenPayload>(token);

            console.log('Full decoded token:', decoded);
            console.log('Role from token:', decoded.role);

            const rawRole = decoded.role || '';
            const normalizedRole = rawRole.replace('ROLE_', '').toUpperCase();

            console.log('Normalized role:', normalizedRole);

            sessionStorage.setItem('role', normalizedRole);

            // 🔥 Salvăm userId-ul (pentru CLIENT)
            if (decoded.userId) {
                sessionStorage.setItem('clientId', decoded.userId);
            } else {
                console.warn("Token does not contain userId");
            }

            // 🔥 Navigare în funcție de rol
            if (normalizedRole === 'ADMIN') {
                navigate('/dashboard');
            } else if (normalizedRole === 'USER' || normalizedRole === 'CLIENT') {
                navigate('/devices');
            } else {
                setErrorMessage(`Unauthorized role: "${normalizedRole}".`);
            }

        } catch (err) {
            console.error(err);
            setErrorMessage('Invalid credentials or server error');
        }
    };

    return (
        <div className="app-container">
            <ThemeSwitcher onThemeChange={setTheme} />
            <h1>Login</h1>
            <form onSubmit={handleLogin}>
                <input
                    name="name"
                    placeholder="Name"
                    value={name}
                    onChange={(e) => setName(e.target.value)}
                    required
                />
                <input
                    type="password"
                    name="password"
                    placeholder="Password"
                    value={password}
                    onChange={(e) => setPassword(e.target.value)}
                    required
                />
                <button type="submit">Login</button>
            </form>

            {errorMessage && <p className="error">{errorMessage}</p>}

            <p>
                Don't have an account? <Link to="/signup">Sign Up</Link>
            </p>
        </div>
    );
};

export default Login;
