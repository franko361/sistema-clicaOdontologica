// store/user.js
import { defineStore } from 'pinia';

export const useUserStore = defineStore('user', {
    state: () => ({
        user: null,
    }),
    getters: {
        rol: (state) => state.user?.rol || '',
        isAdmin: (state) => state.user?.rol?.nombre === 'ADMIN',
        isDoctor: (state) => state.user?.rol?.nombre === 'DOCTOR',
        isReceptionist: (state) => state.user?.rol?.nombre === 'RECEPCIONISTA',
    },
    actions: {
        setUser(user) {
            this.user = user;
        },
        logout() {
            this.user = null;
        },
    },
});

