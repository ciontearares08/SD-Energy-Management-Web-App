import { FC } from "react";
import DataTable, { TableColumn } from "react-data-table-component";
import { User } from "../model/user.model";

interface OnSelectedState<T> {
    selectedCount: number;
    selectedRows: T[];
    allSelected: boolean;
}

interface UserTableProps {
    data: User[];
    loading: boolean;
    isError: boolean;
    onRowSelected: (state: OnSelectedState<User>) => void;
    theme: "light" | "dark";
}

const UserTable: FC<UserTableProps> = ({ data, loading, isError, onRowSelected, theme }) => {

    const columns: TableColumn<User>[] = [
        {
            name: "ID",
            selector: r => r.id ?? "",
            sortable: true,
        },
        {
            name: "Name",
            selector: r => r.name ?? "—",
            sortable: true,
        },
        {
            name: "Address",
            selector: r => r.address && r.address.trim() !== "" ? r.address : "—",
            sortable: true,
        },
        {
            name: "Age",
            selector: r => r.age?.toString() ?? "—",
            sortable: true,
        },
        {
            name: "Role",
            selector: r => r.role ? r.role.toUpperCase() : "—",
            sortable: true,
        },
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
    if (isError) return <p>Error fetching users</p>;

    return (
        <DataTable
            columns={columns}
            data={data}
            pagination
            highlightOnHover
            selectableRows
            onSelectedRowsChange={state => onRowSelected(state as OnSelectedState<User>)}
            customStyles={customStyles}
            theme={theme === "dark" ? "dark" : "default"}
        />
    );
};

export default UserTable;
