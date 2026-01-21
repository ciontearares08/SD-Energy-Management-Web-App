import { Outlet } from 'react-router-dom';
import { ToastContainer } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import { jwtDecode } from "jwt-decode";
import { useWebSocket } from '../hooks/useWebSocket';
import ChatWidget from './ChatWidget';

const MainLayout = () => {
    // 1. Extragem user ID și Rolul din Token
    const token = sessionStorage.getItem('token');
    let userId = '';
    let role = '';

    if (token) {
        try {
            const decoded: any = jwtDecode(token);
            // Extragem ID-ul (uneori backend-ul îl pune în 'sub', alteori în 'id' sau 'userId')
            userId = decoded.id || decoded.sub || decoded.userId;

            // FIX CRITIC: Forțăm rolul la majuscule.
            // Dacă token-ul are "admin", variabila devine "ADMIN".
            // Asta e esențial pentru ca (role === 'ADMIN') să fie true.
            role = decoded.role ? String(decoded.role).toUpperCase() : '';

            // Debugging în browser console
            console.log("MainLayout Decoded -> User:", userId, "| Role:", role);

        } catch (e) {
            console.error("Token invalid", e);
        }
    }

    // 2. Inițializăm WebSocket-ul
    const { messages, sendMessage } = useWebSocket(userId, role);

    return (
        <>
            {/* Locul unde se randează paginile */}
            <div style={{ paddingBottom: '60px' }}>
                <Outlet />
            </div>

            {/* Componentele Globale: Chat și Toast Notifications */}
            {userId && (
                <ChatWidget
                    messages={messages}
                    sendMessage={sendMessage}
                    role={role}
                    myUserId={userId}
                />
            )}

            <ToastContainer position="top-right" autoClose={5000} />
        </>
    );
};

export default MainLayout;