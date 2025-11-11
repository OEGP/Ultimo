const express = require('express');
const router = express.Router();
const userController = require('../controllers/userController');

// mostrar todo
router.get('/', userController.getUsers);

// Crear Usuario
router.post('/', userController.createUser);

//eliminar usuario por ID
router.delete('/:id', userController.deleteUser);

module.exports = router;
