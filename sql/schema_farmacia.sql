Create database if Not exists Farmacia_db

USE Farmacia_db;

Create table if not exists medicamento (
    codigo varchar(20) not null primary Key,
    nombre varchar(100) not null,
    categoria varchar(30) not null,
    cantidad int not null,
    precio decimal (10,2) not null,
    fecha_vencimiento varchar(10) not null
    ) engine=InnoDB

Delete From medicamento where codigo = 'MEDOO1';

Select * From medicamento;