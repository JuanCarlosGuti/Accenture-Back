// Script de inicialización de MongoDB
// Este script se ejecuta automáticamente cuando se inicia el contenedor

// Cambiar a la base de datos de la aplicación
db = db.getSiblingDB('franchisedb');

// Crear colección de franquicias con validación de esquema
db.createCollection('franchises', {
    validator: {
        $jsonSchema: {
            bsonType: 'object',
            required: ['name'],
            properties: {
                name: {
                    bsonType: 'string',
                    description: 'Nombre de la franquicia - requerido'
                },
                branches: {
                    bsonType: 'array',
                    items: {
                        bsonType: 'object',
                        required: ['id', 'name'],
                        properties: {
                            id: {
                                bsonType: 'string'
                            },
                            name: {
                                bsonType: 'string'
                            },
                            products: {
                                bsonType: 'array',
                                items: {
                                    bsonType: 'object',
                                    required: ['id', 'name', 'stock'],
                                    properties: {
                                        id: { bsonType: 'string' },
                                        name: { bsonType: 'string' },
                                        stock: { bsonType: 'int' }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
});

// Crear índices para optimizar consultas
db.franchises.createIndex({ name: 1 });
db.franchises.createIndex({ 'branches.id': 1 });
db.franchises.createIndex({ 'branches.products.id': 1 });

// Insertar datos de ejemplo (opcional)
db.franchises.insertOne({
    name: 'Franquicia Demo',
    branches: [
        {
            id: 'branch-demo-1',
            name: 'Sucursal Centro',
            products: [
                { id: 'prod-1', name: 'Producto A', stock: NumberInt(100) },
                { id: 'prod-2', name: 'Producto B', stock: NumberInt(50) }
            ]
        },
        {
            id: 'branch-demo-2',
            name: 'Sucursal Norte',
            products: [
                { id: 'prod-3', name: 'Producto C', stock: NumberInt(75) }
            ]
        }
    ]
});

print('✅ Base de datos franchisedb inicializada correctamente');
