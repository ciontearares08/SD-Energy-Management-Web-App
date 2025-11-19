    import api from "../config/axiosConfig";
    import { User } from "../model/user.model";

    const USERS_URL = "http://localhost:8080/users";

    export const UserService = {
        async getUsers() {
            const response = await api.get(USERS_URL);
            return response.data;
        },

        async addUser(user: User) {
            const response = await api.post(USERS_URL, user);
            return response.data;
        },

        async updateUser(id: string, user: User) {
            const response = await api.put(`${USERS_URL}/${id}`, user);
            return response.data;
        },

        async deleteUser(id: string) {
            await api.delete(`${USERS_URL}/${id}`);
        }
    };
