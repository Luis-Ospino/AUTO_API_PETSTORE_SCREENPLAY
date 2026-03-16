# language: es
Característica: Operaciones CRUD de API PetStore

  Escenario: Crear, Consultar, Actualizar y Eliminar una mascota
    Dado que tengo una mascota con id 123, nombre "Fluffy", y estado "available"
    Cuando creo la mascota
    Entonces el código de estado de la respuesta de creación es 200

    Cuando consulto la mascota con id 123
    Entonces el código de estado de la respuesta de consulta es 200
    Y el nombre de la mascota en la respuesta es "Fluffy"

    Cuando actualizo el nombre de la mascota a "Woofy"
    Entonces el código de estado de la respuesta de actualización es 200

    Cuando elimino la mascota con id 123
    Entonces el código de estado de la respuesta de eliminación es 200
