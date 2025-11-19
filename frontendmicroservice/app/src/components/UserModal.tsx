import React, { useState, useEffect } from "react";
import { User } from "../model/user.model";

interface Props {
    isOpen: boolean;
    isUpdateMode: boolean;
    initialUser: User;
    onClose: () => void;
    onAdd: (user: User) => void;
    onUpdate: (user: User) => void;
}

const UserModal: React.FC<Props> = ({
                                        isOpen,
                                        isUpdateMode,
                                        initialUser,
                                        onClose,
                                        onAdd,
                                        onUpdate
                                    }) => {

    const [user, setUser] = useState<User>(initialUser);

    useEffect(() => {
        setUser(initialUser);
    }, [initialUser]);

    if (!isOpen) return null;

    const handleSubmit = () => {
        if (isUpdateMode) onUpdate(user);
        else onAdd(user);
        onClose();
    };

    return (
        <div className="modal">
            <h2>{isUpdateMode ? "Update User" : "Add User"}</h2>

            <input type="text" placeholder="Name"
                   value={user.name}
                   onChange={e => setUser({ ...user, name: e.target.value })} />

            <input type="text" placeholder="Address"
                   value={user.address}
                   onChange={e => setUser({ ...user, address: e.target.value })} />

            <input type="number" placeholder="Age"
                   value={user.age}
                   onChange={e => setUser({ ...user, age: Number(e.target.value) })} />

            <input type="password" placeholder="Password"
                   value={user.password}
                   onChange={e => setUser({ ...user, password: e.target.value })} />

            <select value={user.role}
                    onChange={e => setUser({ ...user, role: e.target.value })}>
                <option value="">Select Role</option>
                <option value="ADMIN">ADMIN</option>
                <option value="CLIENT">CLIENT</option>
            </select>

            <button onClick={handleSubmit}>Save</button>
            <button onClick={onClose}>Cancel</button>
        </div>
    );
};

export default UserModal;
