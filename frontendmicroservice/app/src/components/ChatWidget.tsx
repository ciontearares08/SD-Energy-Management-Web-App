import { useState, useEffect, useRef } from 'react';
import './ChatWidget.css';

interface ChatWidgetProps {
    messages: any[];
    sendMessage: (msg: string, recipientId?: string) => void;
    role: string;
    myUserId: string;
}

const ChatWidget = ({ messages, sendMessage, role, myUserId }: ChatWidgetProps) => {
    const [isOpen, setIsOpen] = useState(false);
    const [input, setInput] = useState('');
    const [targetUser, setTargetUser] = useState(''); // State pentru ID-ul clientului țintă (Doar Admin)
    const messagesEndRef = useRef<HTMLDivElement>(null);

    // Auto-scroll la ultimul mesaj
    useEffect(() => {
        if (isOpen) {
            messagesEndRef.current?.scrollIntoView({ behavior: 'smooth' });
        }
    }, [messages, isOpen]);

    const handleSend = () => {
        if (!input.trim()) return;

        // Validare pentru Admin: Trebuie să știe cui îi răspunde
        if (role === 'ADMIN' && !targetUser) {
            alert("Please click on a user message to select who to reply to!");
            return;
        }

        // Trimite mesajul (dacă e admin, trimite și targetUser, altfel undefined)
        sendMessage(input, role === 'ADMIN' ? targetUser : undefined);
        setInput('');
    };

    // Funcție helper: Când adminul dă click pe un mesaj, setăm destinatarul automat
    const selectUser = (senderId: string) => {
        // Nu ne selectăm pe noi înșine și nici System-ul
        if (role === 'ADMIN' && senderId !== myUserId && senderId !== 'System') {
            setTargetUser(senderId);
        }
    };

    return (
        <div className="chat-wrapper">
            {!isOpen && (
                <button className="chat-toggle-btn" onClick={() => setIsOpen(true)}>
                    💬 Support
                </button>
            )}

            {isOpen && (
                <div className="chat-window">
                    <div className="chat-header">
                        <h4>{role === 'ADMIN' ? 'Admin Chat' : 'Customer Support'}</h4>
                        <button onClick={() => setIsOpen(false)}>X</button>
                    </div>

                    <div className="chat-body">
                        {messages.length === 0 && (
                            <p style={{textAlign: 'center', color: '#888', marginTop: '20px', fontSize: '0.9em'}}>
                                {role === 'ADMIN' ? 'Waiting for messages...' : 'How can we help?'}
                            </p>
                        )}

                        {messages.map((msg, idx) => {
                            const isMe = msg.senderId === myUserId;
                            // Adminul vede vizual cui îi răspunde (chenar portocaliu)
                            const isSelected = role === 'ADMIN' && targetUser === msg.senderId;

                            return (
                                <div
                                    key={idx}
                                    className={`chat-bubble ${isMe ? 'my-msg' : 'other-msg'}`}
                                    onClick={() => selectUser(msg.senderId)}
                                    style={{
                                        cursor: role === 'ADMIN' && !isMe ? 'pointer' : 'default',
                                        border: isSelected ? '2px solid #ff9800' : '1px solid transparent'
                                    }}
                                    title={role === 'ADMIN' && !isMe ? "Click to reply to this user" : ""}
                                >
                                    <small style={{ fontWeight: 'bold', display: 'block', marginBottom: '2px', fontSize: '0.8em'}}>
                                        {isMe ? 'Me' : msg.senderId}:
                                    </small>
                                    <span>{msg.content}</span>
                                </div>
                            );
                        })}
                        <div ref={messagesEndRef} />
                    </div>

                    <div className="chat-footer">
                        {/* Secțiunea de Target User apare doar la Admin */}
                        {role === 'ADMIN' && (
                            <div style={{display: 'flex', flexDirection: 'column', marginBottom: '5px'}}>
                                <small style={{fontSize: '10px', color: '#666'}}>Replying to:</small>
                                <input
                                    type="text"
                                    placeholder="Click a message above..."
                                    value={targetUser}
                                    onChange={(e) => setTargetUser(e.target.value)}
                                    className="target-input"
                                    style={{
                                        background: targetUser ? '#e0f7fa' : '#ffebee',
                                        fontSize: '12px',
                                        padding: '5px',
                                        border: '1px solid #ccc',
                                        borderRadius: '4px'
                                    }}
                                />
                            </div>
                        )}
                        <div style={{display: 'flex', gap: '5px'}}>
                            <input
                                type="text"
                                placeholder="Type a message..."
                                value={input}
                                onChange={(e) => setInput(e.target.value)}
                                onKeyDown={(e) => e.key === 'Enter' && handleSend()}
                                style={{flex: 1}}
                            />
                            <button onClick={handleSend} style={{padding: '0 15px'}}>➤</button>
                        </div>
                    </div>
                </div>
            )}
        </div>
    );
};

export default ChatWidget;