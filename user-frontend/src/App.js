import React, { useEffect, useState } from "react";
import "./App.css";
import 'bootstrap/dist/css/bootstrap.min.css';

function App() {
  const [users, setUsers] = useState([]);
  const [show, setShow] = useState(false);
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [csvFile, setCsvFile] = useState(null);

  const fetchUsers = async () => {
    const res = await fetch("http://localhost:8080/api/users");
    setUsers(await res.json());
  };

  useEffect(() => {
    fetchUsers();
  }, []);

  const saveUser = async () => {
    await fetch("http://localhost:8080/api/users", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ username, password }),
    });
    setShow(false);
    setUsername("");
    setPassword("");
    fetchUsers();
  };

  const uploadCsv = async () => {
    const formData = new FormData();
    formData.append("file", csvFile);

    await fetch("http://localhost:8080/api/users/upload", {
      method: "POST",
      body: formData,
    });
    fetchUsers();
  };

  return (
    <div className="container">
      <h2>User Management</h2>

      <button className="btn btn-primary me-2" onClick={() => setShow(true)}>Create User</button>

      <input type="file" onChange={(e) => setCsvFile(e.target.files[0])} />
      <button onClick={uploadCsv}>Import CSV</button>

      <table>
        <thead>
          <tr><th>ID</th><th>Username</th><th>Password</th></tr>
        </thead>
        <tbody>
          {users.map(u => (
            <tr key={u.id}>
              <td>{u.id}</td>
              <td>{u.username}</td>
              <td>{u.password}</td>
            </tr>
          ))}
        </tbody>
      </table>

      {show && (
        <div className="modal">
          <div className="modal-content">
            <input placeholder="Username" onChange={e => setUsername(e.target.value)} />
            <input placeholder="Password" type="password" onChange={e => setPassword(e.target.value)} />
            <button onClick={saveUser}>Save</button>
            <button onClick={() => setShow(false)}>Cancel</button>
          </div>
        </div>
      )}
    </div>
  );
}

export default App;
