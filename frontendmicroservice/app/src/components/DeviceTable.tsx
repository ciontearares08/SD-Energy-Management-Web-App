import { FC } from "react";
import DataTable, { TableColumn } from "react-data-table-component";
import { Device } from "../model/device.model";

interface OnSelectedState<T> {
    selectedCount: number;
    selectedRows: T[];
    allSelected: boolean;
}

interface DeviceTableProps {
    data: Device[];
    loading: boolean;
    isError: boolean;
    onRowSelected: (state: OnSelectedState<Device>) => void;
    theme: "light" | "dark";
}

const DeviceTable: FC<DeviceTableProps> = ({ data, loading, isError, onRowSelected, theme }) => {
    const columns: TableColumn<Device>[] = [
        { name: "ID", selector: r => r.id || "", sortable: true },
        { name: "Name", selector: r => r.name || "", sortable: true },
        { name: "Description", selector: r => r.description || "—" },
        { name: "Max Hourly Consumption", selector: r => r.maxHourlyConsumption?.toString() || "—", sortable: true },
        { name: "User ID", selector: r => r.userId?.toString() || "—", sortable: true },
    ];

    const customStyles = {
        headCells: {
            style: {
                fontWeight: "bold",
                fontSize: "14px",
                backgroundColor: theme === "dark" ? "#333" : "#f0f0f0"
            }
        },
        cells: { style: { fontSize: "13px" } },
        rows: {
            style: { minHeight: "50px" },
            highlightOnHoverStyle: {
                backgroundColor: theme === "dark" ? "#2a2a2a" : "#f5f5f5"
            }
        }
    };

    if (loading) return <p>Loading...</p>;
    if (isError) return <p>Error fetching devices</p>;

    return (
        <DataTable
            columns={columns}
            data={data}
            pagination
            highlightOnHover
            selectableRows
            onSelectedRowsChange={state => onRowSelected(state as OnSelectedState<Device>)}
            customStyles={customStyles}
            theme={theme === "dark" ? "dark" : "default"}
        />
    );
};

export default DeviceTable;
