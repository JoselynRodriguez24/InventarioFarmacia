===========================================================
            UNIVERSIDAD INTERNACIONAL SAN ISIDRO LABRADOR
                 Escuela de Ingeniería de Sistemas
                        Programación IV
               Proyecto Final - Sistema de Inventario
                     de Medicamentos (Farmacia)

===========================================================
                          Profesor:
                  José Andrés Jiménez Zamora

===========================================================
                        Estudiantes:
                  • Breyner Mora Jiménez
                  • Joselyne Rodríguez Bonilla
                  • Pamela María Montiel Serrano
                  • Jason Ortiz Tenorio
                  
===========================================================


SISTEMA DE INVENTARIO DE MEDICAMENTOS

Descripción

Este proyecto consiste en un sistema de escritorio desarrollado en Java utilizando NetBeans y Swing, cuyo propósito es administrar el inventario de medicamentos de una farmacia. El sistema permite registrar, consultar, editar y eliminar medicamentos, aplicando una arquitectura por capas que facilita el mantenimiento del código y la separación de responsabilidades.

Objetivos

- Registrar medicamentos.
- Editar la información de medicamentos existentes.
- Eliminar registros cuando sea necesario.
- Consultar el inventario disponible.
- Aplicar buenas prácticas de programación utilizando arquitectura por capas.

Tecnologías utilizadas

- Java
- NetBeans IDE
- Java Swing
- Git y GitHub

Arquitectura del proyecto

El proyecto está dividido en las siguientes capas:

Presentación
Contiene la interfaz gráfica del sistema y la interacción con el usuario.

Modelo
Representa la entidad Medicamento con todos sus atributos.

Negocio
Contiene las validaciones y reglas de negocio antes de guardar o modificar información.

Datos
Se encarga del almacenamiento y administración de la información.

Estructura del proyecto

src/
│
├── Presentacion
│   └── MainFrame.java
│
├── modelo
│   └── Medicamento.java
│
├── negocio
│   ├── MedicamentoNegocio.java
│   └── MedicamentoException.java
│
├── datos
│   └── MedicamentoDAO.java
│
└── Prueba.java

Funciones principales

- Agregar medicamentos.
- Consultar medicamentos registrados.
- Editar medicamentos.
- Eliminar medicamentos.
- Validación de datos.
- Manejo de excepciones personalizadas.

Requisitos para ejecutar

- Java JDK 17 o superior.
- NetBeans IDE 17 o superior.
- Sistema operativo Windows, Linux o macOS.

Cómo ejecutar el proyecto

1. Descargar o clonar el repositorio.
2. Abrir el proyecto en NetBeans.
3. Esperar que el IDE cargue todas las dependencias.
4. Ejecutar la clase Prueba.java o MainFrame.java.
5. Utilizar la interfaz gráfica para administrar el inventario.

Excepciones implementadas

- MedicamentoException

Buenas prácticas aplicadas

- Arquitectura por capas.
- Encapsulamiento.
- Separación de responsabilidades.
- Validación de datos.
- Manejo de excepciones.
- Organización del proyecto mediante paquetes.

Control de versiones

El proyecto fue desarrollado utilizando Git y GitHub mediante ramas de trabajo para cada integrante del equipo.

