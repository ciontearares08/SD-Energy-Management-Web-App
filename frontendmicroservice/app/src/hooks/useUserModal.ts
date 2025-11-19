import { useState } from 'react';
import { User } from '../model/user.model';

// Define a complete, empty user object to satisfy the TypeScript interface
const EMPTY_USER_STATE: User = {
    name: '',
    address: '',
    age: 0,
    id: '',
    password: '',
    role: 'CLIENT'
};

interface Props {
    selectedUser?: User | null;
}

const useUserModal = ({ selectedUser }: Props) => {
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [isUpdateMode, setIsUpdateMode] = useState(false);
    // Initialize with the complete empty state
    const [newUser, setNewUser] = useState<User>(EMPTY_USER_STATE);

    const openModal = (update = false, selected?: User) => {
        setIsModalOpen(true);
        setIsUpdateMode(update);
        if (update && (selected || selectedUser)) setNewUser(selected || (selectedUser as User));
        else setNewUser(EMPTY_USER_STATE);
    };

    const closeModal = () => {
        setIsModalOpen(false);
        setIsUpdateMode(false);
        setNewUser(EMPTY_USER_STATE);
    };

    return { isModalOpen, isUpdateMode, newUser, setNewUser, openModal, closeModal };
};

export default useUserModal;