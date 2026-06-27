# Gestor de Citas Medicas en Java

Aplicación sencilla en Java para registrar y consultar citas medicas.

## Conceptos aplicados

- Creación de clases.
- Atributos privados.
- Constructores.
- Métodos.
- Instanciación de objetos.
- Uso de `ArrayList`.
- Búsqueda de datos en una lista.
- Comentarios básicos dentro del código.

## Estructura

```text
GestorCitasMedicasJava/
└── src/
    ├── Main.java
    ├── Paciente.java
    ├── Cita.java
    └── Agenda.java
```

## Descripción de clases

- `Paciente`: guarda nombre, edad y teléfono del paciente.
- `Cita`: guarda el paciente, fecha, hora, motivo y estado de confirmación.
- `Agenda`: administra una lista de citas medicas.
- `Main`: crea objetos y prueba los métodos del programa.

## Cómo ejecutar

Desde la carpeta principal del proyecto:

```bash
javac src/*.java
java -cp src Main
```

## Resultado esperado

El programa muestra una agenda de citas medicas, confirma una cita, reprograma otra, busca una cita por paciente y muestra el total de citas registradas.
