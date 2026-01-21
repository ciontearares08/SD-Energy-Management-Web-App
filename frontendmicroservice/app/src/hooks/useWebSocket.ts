import { useEffect, useState, useRef } from 'react';
// @ts-ignore
import SockJS from 'sockjs-client';
// @ts-ignore
import Stomp from 'stompjs';
import { toast } from 'react-toastify';
import { WEBSOCKET_API } from '../constants/api';

interface ChatMessage {
    senderId: string;
    recipientId?: string | null;
    content: string;
    isAdmin: boolean;
}

export const useWebSocket = (userId: string, role: string) => {
    const [messages, setMessages] = useState<ChatMessage[]>([]);
    const stompClientRef = useRef<any>(null);
    const [isConnected, setIsConnected] = useState(false);

    // Normalizare rol pentru logica de abonare (UI logic)
    // Backend-ul va verifica oricum rolul real din token/header
    const isUserAdmin = role && String(role).toUpperCase() === 'ADMIN';

    useEffect(() => {
        if (!userId) return;

        const socket = new SockJS(WEBSOCKET_API);
        const stompClient = Stomp.over(socket);
        stompClient.debug = () => {}; // Poți comenta asta dacă vrei loguri STOMP în consolă

        // HEADER-ELE DE CONECTARE (Identitatea pentru interceptorul din Backend)
        const connectHeaders = {
            'Authorization': 'Bearer ' + sessionStorage.getItem('token'),
            'Simple-User-Id': userId,
            'Simple-User-Role': isUserAdmin ? 'ADMIN' : 'CLIENT'
        };

        stompClient.connect(connectHeaders, (_frame: any) => {
            console.log('[WS-Hook] Secure Connected as:', userId, isUserAdmin ? 'ADMIN' : 'CLIENT');
            setIsConnected(true);
            stompClientRef.current = stompClient;

            // 1. Abonare la Alerte de Consum (valabil pentru toți)
            stompClient.subscribe('/topic/alerts', (message: any) => {
                try {
                    const alertBody = JSON.parse(message.body);
                    toast.error(`⚠️ OVERCONSUMPTION: ${alertBody.measurement_value} kWh`);
                } catch (e) { console.error(e); }
            });

            // 2. Abonare la Chat
            if (isUserAdmin) {
                // Adminul ascultă pe topic-ul public unde vin mesajele clienților
                stompClient.subscribe('/topic/admin', (msg: any) => {
                    const receivedMsg = JSON.parse(msg.body);
                    setMessages((prev) => [...prev, receivedMsg]);

                    // Notificăm adminul doar dacă mesajul nu e trimis chiar de el
                    if(receivedMsg.senderId !== userId) {
                        toast.info(`New message from ${receivedMsg.senderId}`);
                    }
                });
            } else {
                // Clientul ascultă pe coada lui privată
                stompClient.subscribe(`/queue/messages/${userId}`, (msg: any) => {
                    const receivedMsg = JSON.parse(msg.body);
                    setMessages((prev) => [...prev, receivedMsg]);
                });
            }

        }, (error: any) => {
            console.error('[WS-Hook] Error:', error);
            setIsConnected(false);
        });

        return () => {
            if (stompClientRef.current) stompClientRef.current.disconnect();
        };
    }, [userId, role, isUserAdmin]);

    const sendMessage = (content: string, recipientId?: string) => {
        if (stompClientRef.current && isConnected) {

            // Payload-ul trimis către server
            // Nu trimitem isAdmin, backend-ul îl determină singur
            const chatMessage = {
                senderId: userId,
                recipientId: recipientId || null,
                content: content
            };

            stompClientRef.current.send("/app/chat", {}, JSON.stringify(chatMessage));

            // --- FIX PENTRU DUBLURI ---
            // Am șters setMessages() de aici.
            // Așteptăm ca mesajul să se întoarcă de la server prin subscription.
        }
    };

    return { messages, sendMessage, isConnected };
};