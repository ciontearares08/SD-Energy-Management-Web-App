// src/config/authenticatedRouteGuard.tsx
import { Navigate, Outlet, useLocation } from 'react-router-dom';
import { jwtDecode } from 'jwt-decode';
import TokenPayload from '../model/TokenPayload';

interface AuthenticatedRouteGuardProps {
    requiredRole?: 'ADMIN' | 'USER' | 'CLIENT';
}

const AuthenticatedRouteGuard = ({ requiredRole }: AuthenticatedRouteGuardProps) => {
    const location = useLocation();
    const token = sessionStorage.getItem('token');

    if (!token) {
        return <Navigate to="/login" state={{ from: location }} replace />;
    }

    try {
        const decoded = jwtDecode<TokenPayload>(token);

        let rawRole = decoded.role || '';
        // ex: "admin" / "ADMIN" / "ROLE_ADMIN" → "ADMIN"
        const normalizedRole = rawRole.replace('ROLE_', '').toUpperCase();

        console.log('Guard - role in token:', rawRole);
        console.log('Guard - normalized role:', normalizedRole);

        if (requiredRole && normalizedRole !== requiredRole.toUpperCase()) {
            // nu are rol suficient -> redirect la unauthorized
            return <Navigate to="/unauthorized" replace />;
        }

        // are token valid și rol ok
        return <Outlet />;
    } catch (error) {
        console.error('Invalid token in guard:', error);
        return <Navigate to="/login" state={{ from: location }} replace />;
    }
};

export default AuthenticatedRouteGuard;
