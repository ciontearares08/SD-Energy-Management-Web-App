export default interface TokenPayload {
    sub?: string;    // username
    role?: string;   // "ADMIN" or "CLIENT"
    userId?: string;
    exp?: number;
    iss?: string;
}
