import { useState, useEffect } from "react";

interface Props {
    onThemeChange: (theme: 'light' | 'dark') => void;
}

const ThemeSwitcher: React.FC<Props> = ({ onThemeChange }) => {
    const [theme, setTheme] = useState<'light' | 'dark'>('light');

    useEffect(() => {
        const savedTheme = localStorage.getItem('theme') as 'light' | 'dark' | null;
        const initialTheme = savedTheme || (window.matchMedia("(prefers-color-scheme: dark)").matches ? 'dark' : 'light');
        setTheme(initialTheme);
        document.documentElement.setAttribute("data-theme", initialTheme);
        onThemeChange(initialTheme);
    }, [onThemeChange]);

    const toggleTheme = () => {
        const newTheme = theme === 'light' ? 'dark' : 'light';
        setTheme(newTheme);
        localStorage.setItem("theme", newTheme);
        document.documentElement.setAttribute("data-theme", newTheme);
        onThemeChange(newTheme);
    };

    return <button onClick={toggleTheme}>{theme === 'light' ? '🌙 Dark Mode' : '☀️ Light Mode'}</button>;
};

export default ThemeSwitcher;
