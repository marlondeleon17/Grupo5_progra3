/* 
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 * Author:  Soporte
 * Created: 10/02/2026
 */
CREATE DATABASE IF NOT EXISTS subsistema;
USE subsistema;
CREATE TABLE Perfiles(
    PerCodigo INT AUTO_INCREMENT,
    PerNombre VARCHAR(50),
    PerEstado VARCHAR(20),
    PRIMARY KEY (PerCodigo)
);


