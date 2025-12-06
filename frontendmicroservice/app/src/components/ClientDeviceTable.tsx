// src/components/ClientDeviceTable.tsx
import { Device } from "../model/device.model";
import DataTable, { TableColumn } from "react-data-table-component";

interface ClientDeviceTableProps {
    data: Device[];
    loading: boolean;
    isError: boolean;
    theme: "light" | "dark";
    onViewConsumption?: (device: Device) => void; // ✅ nou
}

const ClientDeviceTable = ({
                               data,
                               loading,
                               isError,
                               theme,
                               onViewConsumption
                           }: ClientDeviceTableProps) => {
    const columns: TableColumn<Device>[] = [
        { name: "ID", selector: r => r.id || "", sortable: true },
        { name: "Name", selector: r => r.name, sortable: true },
        { name: "Description", selector: r => r.description || "—" },
        {
            name: "Max Hourly Consumption",
            selector: r => r.maxHourlyConsumption?.toString() || "—",
            sortable: true
        },
        { name: "User ID", selector: r => r.userId || "—", sortable: true },
        {
            name: "Actions",
            cell: row => (
                <button
                    onClick={() => onViewConsumption && onViewConsumption(row)}
                >
                    View consumption
                </button>
            ),
            ignoreRowClick: true,
            allowOverflow: true,
            button: true
        }
    ];

    const customStyles = {
        headCells: {
            style: {
                fontWeight: "bold",
                fontSize: "14px"
            }
        },
        cells: {
            style: {
                fontSize: "13px"
            }
        },
        rows: {
            style: {
                minHeight: "50px"
            },
            highlightOnHoverStyle: {
                backgroundColor: theme === "dark" ? "#2a2a2a" : "#f5f5f5",
                borderBottomColor: "#FFFFFF",
                borderRadius: "5px",
                outline: "1px solid #FFFFFF"
            }
        }
    };

    return (
        <>
            {loading ? (
                <p className="loading-text">Loading...</p>
            ) : isError ? (
                <p className="error-text">Failed to load devices</p>
            ) : (
                <div className="table-container">
                    <DataTable
                        title="My Devices"
                        columns={columns}
                        data={data}
                        pagination
                        highlightOnHover
                        selectableRows={false}
                        customStyles={customStyles}
                        theme={theme === "dark" ? "dark" : "default"}
                    />
                </div>
            )}
        </>
    );
};

export default ClientDeviceTable;
