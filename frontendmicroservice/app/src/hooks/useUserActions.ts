import { User } from "../model/user.model";
import { UserService } from "../service/UserService";

interface Props {
    selectedUser: User | null;
    setSelectedUser: (user: User | null) => void;
    setData?: (users: User[]) => void; // ✅ adăugăm optional
}

export default function useUserActions({ selectedUser, setSelectedUser, setData }: Props) {

    const handleAddUser = async (user: User) => {
        await UserService.addUser(user);
        if (setData) {
            const data = await UserService.getUsers();
            setData(data);
        }
    };

    const handleUpdateUser = async (user: User) => {
        if (!user.id) return;
        await UserService.updateUser(user.id, user); // ✅ trimite id și user
        if (setData) {
            const data = await UserService.getUsers();
            setData(data);
        }
    };


    const handleDeleteUser = async () => {
        if (!selectedUser?.id) return;
        await UserService.deleteUser(selectedUser.id);
        setSelectedUser(null);
        if (setData) {
            const data = await UserService.getUsers();
            setData(data);
        }
    };

    return { handleAddUser, handleUpdateUser, handleDeleteUser };
}
