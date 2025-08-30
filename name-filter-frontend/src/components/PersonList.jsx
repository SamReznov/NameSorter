import { useState, useEffect } from "react";
import axios from "axios";

export default function PersonList() {
  const [people, setPeople] = useState([]);

  // Backend API URL (adjust if needed)
  const API_BASE = "http://localhost:8080/api/person";

  // Fetch all people on component load
  useEffect(() => {
    fetchPeople();
  }, []);

  const fetchPeople = () => {
    axios.get(`${API_BASE}/all`)
      .then(res => setPeople(res.data))
      .catch(err => console.error("Error fetching data:", err));
  };

  // Export + delete from DB
  const handleExport = (type, value) => {
    axios.delete(`${API_BASE}/export/${type}/${value}`)
      .then(res => {
        alert(res.data);     // show backend message
        fetchPeople();       // refresh after deletion
      })
      .catch(err => console.error("Error exporting:", err));
  };

  return (
    <div>
      {people.length === 0 ? (
        <p><b>No records found.</b></p>
      ) : (
        <table border="1" cellPadding="10" style={{ width: "100%", textAlign: "center", marginTop: "20px" }}>
          <thead style={{ background: "#eee" }}>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Surname</th>
              <th>Maiden Name</th>
              <th>Actions</th>
            </tr>
          </thead>
          <tbody>
            {people.map(p => (
              <tr key={p.id}>
                <td>{p.id}</td>
                <td>{p.name}</td>
                <td>{p.surname}</td>
                <td>{p.maidenName}</td>
                <td>
                  <button onClick={() => handleExport("name", p.name)}>A (By Name)</button>{" "}
                  <button onClick={() => handleExport("maiden", p.maidenName)}>B (By Maiden)</button>{" "}
                  <button onClick={() => handleExport("surname", p.surname)}>C (By Surname)</button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}
