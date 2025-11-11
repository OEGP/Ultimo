const mysql = require('mysql2');

// Configura tu conexión aquí
const connection = mysql.createConnection({
  host: 'localhost',
  user: 'root',
  password: '', // escribe tu contraseña si tienes una
  database: 'spoty_db' // nombre de tu base de datos
});

// Verifica la conexión
connection.connect((err) => {
  if (err) {
    console.error('Error al conectar con MySQL:', err);
    return;
  }
  console.log('✅ Conexión exitosa con MySQL');
});

module.exports = connection;
