// src/components/DeviceConsumption.tsx
// @ts-nocheck
import { useEffect, useState } from "react";
import { useParams, useLocation } from "react-router-dom";
import DatePicker from "react-datepicker";
import "react-datepicker/dist/react-datepicker.css";
import ConsumptionChart from "./ConsumptionChart";

interface Consumption {
    hour: number;
    energyKwh: number;
    exceeds?: boolean; // dacă backend-ul trimite deja asta
}

interface LocationState {
    deviceName?: string;
    maxHourlyConsumption?: number;
}

export default function DeviceConsumption() {
    const { deviceId } = useParams<{ deviceId: string }>();
    const location = useLocation();
    const state = (location.state as LocationState) || {};

    const [date, setDate] = useState(new Date());
    const [consumption, setConsumption] = useState<Consumption[]>([]);
    const [loading, setLoading] = useState(false);
    const [error, setError] = useState<string | null>(null);

    const deviceName = state.deviceName ?? deviceId ?? "Device";
    const maxHourlyConsumption = state.maxHourlyConsumption;

    useEffect(() => {
        if (!deviceId) return;

        const fetchData = async () => {
            try {
                setLoading(true);
                setError(null);

                const day = date.toISOString().split("T")[0];

                const res = await fetch(
                    `http://localhost:8084/monitoring/device/${deviceId}/day?date=${day}`
                );

                if (!res.ok) {
                    throw new Error(`HTTP ${res.status}`);
                }

                const data: Consumption[] = await res.json();
                setConsumption(data ?? []);
            } catch (err) {
                console.error("Failed to fetch consumption:", err);
                setError("Failed to load consumption data");
                setConsumption([]);
            } finally {
                setLoading(false);
            }
        };

        fetchData();
    }, [deviceId, date]);

    // construim 24 de ore: 00–23
    const chartData = Array.from({ length: 24 }, (_, h) => {
        const found = consumption.find(c => c.hour === h);
        const value = found ? found.energyKwh : 0;

        // 1) Dacă backend-ul a calculat deja "exceeds", îl folosim
        let overLimit = found?.exceeds ?? false;

        // 2) Dacă backend-ul nu trimite "exceeds" dar avem maxHourlyConsumption, calculăm aici
        if (typeof maxHourlyConsumption === "number") {
            overLimit = value > maxHourlyConsumption;
        }

        return {
            hour: `${h.toString().padStart(2, "0")}:00`,
            value,
            status: overLimit ? "Over limit" : "OK",
        };
    });

    const total = chartData.reduce((acc, d) => acc + d.value, 0);

    return (
        <div style={{ padding: "20px", textAlign: "center" }}>
            <h2>Energy Consumption</h2>

            <div style={{ marginBottom: "20px" }}>
                <label style={{ marginRight: "10px" }}>Select date: </label>
                <DatePicker
                    selected={date}
                    onChange={d => d && setDate(d)}
                    dateFormat="yyyy-MM-dd"
                    maxDate={new Date()}
                />
            </div>

            {loading && <p>Loading consumption...</p>}
            {error && <p style={{ color: "red" }}>{error}</p>}

            {!loading && !error && (
                <ConsumptionChart
                    data={chartData}
                    deviceName={deviceName}
                    total={total}
                />
            )}
        </div>
    );
}
