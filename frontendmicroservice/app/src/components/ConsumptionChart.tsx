// src/components/ConsumptionChart.tsx
// @ts-nocheck
import {
    LineChart,
    Line,
    XAxis,
    YAxis,
    Tooltip,
    CartesianGrid,
    ResponsiveContainer,
    Label
} from "recharts";

interface Props {
    data: { hour: string; value: number; status: string }[];
    deviceName: string;
    total: number;
}

export default function ConsumptionChart({ data, deviceName, total }: Props) {
    const hasOverLimit = data.some(d => d.status === "Over limit");

    return (
        <div
            style={{
                width: "95%",
                maxWidth: "900px",
                margin: "auto",
                textAlign: "left",
            }}
        >
            <h3 style={{ textAlign: "center", marginBottom: "10px" }}>
                {deviceName} - Daily Consumption
            </h3>

            {hasOverLimit && (
                <div
                    style={{
                        backgroundColor: "#ffe5e5",
                        color: "#b00020",
                        padding: "10px",
                        borderRadius: "4px",
                        marginBottom: "15px",
                        fontWeight: 500,
                        textAlign: "center",
                    }}
                >
                    Warning: some hours exceed the configured maximum consumption!
                </div>
            )}

            <div style={{ width: "100%", height: 350 }}>
                <ResponsiveContainer width="100%" height="100%">
                    <LineChart data={data}>
                        <CartesianGrid strokeDasharray="3 3" />
                        <XAxis dataKey="hour" />
                        <YAxis>
                            <Label
                                angle={-90}
                                position="insideLeft"
                                style={{ textAnchor: "middle", fill: "#666" }}
                            >
                                kWh
                            </Label>
                        </YAxis>
                        <Tooltip />
                        <Line
                            type="monotone"
                            dataKey="value"
                            stroke="#007bff"
                            strokeWidth={3}
                            dot={{ r: 4 }}
                        />
                    </LineChart>
                </ResponsiveContainer>
            </div>

            {/* Tabel text cu OK / Over limit */}
            <h4 style={{ marginTop: "20px" }}>Hourly details</h4>
            <table
                style={{
                    width: "100%",
                    borderCollapse: "collapse",
                    marginTop: "8px",
                    fontSize: "0.9rem",
                }}
            >
                <thead>
                <tr>
                    <th
                        style={{
                            borderBottom: "1px solid #ccc",
                            padding: "6px",
                            textAlign: "left",
                        }}
                    >
                        Hour
                    </th>
                    <th
                        style={{
                            borderBottom: "1px solid #ccc",
                            padding: "6px",
                            textAlign: "right",
                        }}
                    >
                        Consumption (kWh)
                    </th>
                    <th
                        style={{
                            borderBottom: "1px solid #ccc",
                            padding: "6px",
                            textAlign: "left",
                        }}
                    >
                        Status
                    </th>
                </tr>
                </thead>
                <tbody>
                {data.map((row) => (
                    <tr key={row.hour}>
                        <td style={{ padding: "4px 6px" }}>{row.hour}</td>
                        <td style={{ padding: "4px 6px", textAlign: "right" }}>
                            {row.value.toFixed(3)}
                        </td>
                        <td
                            style={{
                                padding: "4px 6px",
                                color:
                                    row.status === "Over limit"
                                        ? "#b00020"
                                        : "#2e7d32",
                                fontWeight:
                                    row.status === "Over limit" ? 600 : 400,
                            }}
                        >
                            {row.status}
                        </td>
                    </tr>
                ))}
                </tbody>
            </table>

            <h4 style={{ marginTop: "15px", textAlign: "right" }}>
                Total: {total.toFixed(3)} kWh
            </h4>
        </div>
    );
}
