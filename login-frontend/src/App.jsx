import React from 'react';
import { BrowserRouter, Routes, Route } from 'react-router-dom';

import Login from './Login/Login.jsx';
import Dashboard from './Dashboard/Dashboard.jsx';

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<Login />} />
                <Route path="/dashboard" element={<Dashboard />} />
            </Routes>
        </BrowserRouter>
    );
}

export default App;