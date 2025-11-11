const express = require('express');
const app = express();
const port = 3000;

// Middleware para leer JSON
app.use(express.json());

// Importar rutas
const userRoutes = require('./routes/users');
app.use('/api/users', userRoutes);

// Iniciar servidor
app.listen(port, () => {
  console.log(`Servidor corriendo en http://localhost:${port}`);
});
