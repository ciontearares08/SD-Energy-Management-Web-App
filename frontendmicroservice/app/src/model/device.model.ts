export interface Device {
    id: string;
    name: string;
    description: string;
    maxHourlyConsumption: number;
    userId: string | null;   // <-- OBLIGATORIU
}
