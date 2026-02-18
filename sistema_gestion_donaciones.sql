-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 12-02-2026 a las 15:32:20
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `sistema_gestion_donaciones`
--

DELIMITER $$
--
-- Procedimientos
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_actualizar_ultima_actividad` (IN `p_id_usuario` INT)   BEGIN
    -- Por si en el futuro se añade columna ultima_actividad a usuario_sistema
    -- UPDATE usuario_sistema SET ultima_actividad = NOW() WHERE id_usuario = p_id_usuario;
    SELECT 1; -- No-op por ahora, sesión se maneja en servidor
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_obtener_usuario_por_usuario` (IN `p_usuario` VARCHAR(50))   BEGIN
    SELECT 
        u.id_usuario,
        u.nombre,
        u.usuario,
        u.password,
        u.id_rol,
        u.estado,
        r.nombre AS nombre_rol
    FROM usuario_sistema u
    INNER JOIN rol_usuario r ON u.id_rol = r.id_rol
    WHERE u.usuario = p_usuario
      AND u.estado = 1;
END$$

CREATE DEFINER=`root`@`localhost` PROCEDURE `sp_registrar_auditoria` (IN `p_id_usuario` INT, IN `p_accion` VARCHAR(200), IN `p_tabla_afectada` VARCHAR(100))   BEGIN
    INSERT INTO auditoria_sistema (id_usuario, accion, tabla_afectada)
    VALUES (p_id_usuario, p_accion, p_tabla_afectada);
END$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `asignacion_voluntario_entrega`
--

CREATE TABLE `asignacion_voluntario_entrega` (
  `id_entrega` int(11) NOT NULL,
  `id_voluntario` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `auditoria_sistema`
--

CREATE TABLE `auditoria_sistema` (
  `id_auditoria` int(11) NOT NULL,
  `id_usuario` int(11) NOT NULL,
  `accion` varchar(200) DEFAULT NULL,
  `tabla_afectada` varchar(100) DEFAULT NULL,
  `fecha` timestamp NOT NULL DEFAULT current_timestamp()
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `auditoria_sistema`
--

INSERT INTO `auditoria_sistema` (`id_auditoria`, `id_usuario`, `accion`, `tabla_afectada`, `fecha`) VALUES
(1, 1, 'Inicio de sesión exitoso', 'usuario_sistema', '2026-02-12 13:46:30'),
(2, 1, 'Cierre de sesión', 'usuario_sistema', '2026-02-12 13:46:41'),
(3, 1, 'Inicio de sesión exitoso', 'usuario_sistema', '2026-02-12 13:47:07'),
(4, 1, 'Cierre de sesión', 'usuario_sistema', '2026-02-12 13:47:12'),
(5, 1, 'Inicio de sesión exitoso', 'usuario_sistema', '2026-02-12 13:47:31'),
(6, 1, 'Cierre de sesión', 'usuario_sistema', '2026-02-12 13:50:49'),
(7, 1, 'Inicio de sesión exitoso', 'usuario_sistema', '2026-02-12 13:50:59'),
(8, 1, 'Cierre de sesión', 'usuario_sistema', '2026-02-12 13:51:17'),
(9, 1, 'Inicio de sesión exitoso', 'usuario_sistema', '2026-02-12 14:02:17'),
(10, 1, 'Cierre de sesión', 'usuario_sistema', '2026-02-12 14:02:32'),
(11, 1, 'Inicio de sesión exitoso', 'usuario_sistema', '2026-02-12 14:03:45');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `campania`
--

CREATE TABLE `campania` (
  `id_campania` int(11) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `descripcion` text DEFAULT NULL,
  `fecha_inicio` date DEFAULT NULL,
  `fecha_fin` date DEFAULT NULL,
  `estado` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categoria_recurso_donado`
--

CREATE TABLE `categoria_recurso_donado` (
  `id_categoria_recurso` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `comunidad_vulnerable`
--

CREATE TABLE `comunidad_vulnerable` (
  `id_comunidad` int(11) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `ubicacion` varchar(200) DEFAULT NULL,
  `descripcion` text DEFAULT NULL,
  `cantidad_beneficiarios` int(11) DEFAULT NULL,
  `id_pais` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalle_donacion_recurso`
--

CREATE TABLE `detalle_donacion_recurso` (
  `id_detalle_donacion` int(11) NOT NULL,
  `id_donacion` int(11) NOT NULL,
  `id_recurso` int(11) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `observaciones` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `donacion`
--

CREATE TABLE `donacion` (
  `id_donacion` int(11) NOT NULL,
  `id_donante` int(11) NOT NULL,
  `id_campania` int(11) DEFAULT NULL,
  `tipo_donacion` varchar(30) NOT NULL,
  `estado_donacion` varchar(30) NOT NULL,
  `fecha_donacion` date NOT NULL,
  `monto` decimal(10,2) DEFAULT NULL,
  `descripcion` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `donante`
--

CREATE TABLE `donante` (
  `id_donante` int(11) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `email` varchar(100) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `direccion` varchar(200) DEFAULT NULL,
  `tipo_donante` varchar(30) NOT NULL,
  `id_pais` int(11) NOT NULL,
  `fecha_registro` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `entrega_donacion`
--

CREATE TABLE `entrega_donacion` (
  `id_entrega` int(11) NOT NULL,
  `id_donacion` int(11) NOT NULL,
  `id_comunidad` int(11) NOT NULL,
  `fecha_programada` date DEFAULT NULL,
  `fecha_entrega` date DEFAULT NULL,
  `id_estado_entrega` int(11) NOT NULL,
  `observaciones` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estado_entrega`
--

CREATE TABLE `estado_entrega` (
  `id_estado_entrega` int(11) NOT NULL,
  `descripcion` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `estado_entrega`
--

INSERT INTO `estado_entrega` (`id_estado_entrega`, `descripcion`) VALUES
(1, 'Programada'),
(2, 'Entregada'),
(3, 'Cancelada');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pais`
--

CREATE TABLE `pais` (
  `id_pais` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `pais`
--

INSERT INTO `pais` (`id_pais`, `nombre`) VALUES
(1, 'Perú'),
(2, 'Ecuador'),
(3, 'Colombia');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `recurso_donado`
--

CREATE TABLE `recurso_donado` (
  `id_recurso` int(11) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `descripcion` text DEFAULT NULL,
  `unidad_medida` varchar(50) DEFAULT NULL,
  `id_categoria_recurso` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `rol_usuario`
--

CREATE TABLE `rol_usuario` (
  `id_rol` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `rol_usuario`
--

INSERT INTO `rol_usuario` (`id_rol`, `nombre`) VALUES
(1, 'Administrador'),
(2, 'Operador');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario_sistema`
--

CREATE TABLE `usuario_sistema` (
  `id_usuario` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `usuario` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `id_rol` int(11) NOT NULL,
  `estado` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuario_sistema`
--

INSERT INTO `usuario_sistema` (`id_usuario`, `nombre`, `usuario`, `password`, `id_rol`, `estado`) VALUES
(1, 'Administrador', 'admin', '$2a$10$B8xBlKzTLZ5Mg5F/7BalWudCTP5beKP8jenJG6903cTLVEYF.DNI2', 1, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `voluntario`
--

CREATE TABLE `voluntario` (
  `id_voluntario` int(11) NOT NULL,
  `nombre` varchar(150) NOT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `email` varchar(100) DEFAULT NULL,
  `fecha_ingreso` date DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `asignacion_voluntario_entrega`
--
ALTER TABLE `asignacion_voluntario_entrega`
  ADD PRIMARY KEY (`id_entrega`,`id_voluntario`),
  ADD KEY `id_voluntario` (`id_voluntario`);

--
-- Indices de la tabla `auditoria_sistema`
--
ALTER TABLE `auditoria_sistema`
  ADD PRIMARY KEY (`id_auditoria`),
  ADD KEY `id_usuario` (`id_usuario`);

--
-- Indices de la tabla `campania`
--
ALTER TABLE `campania`
  ADD PRIMARY KEY (`id_campania`);

--
-- Indices de la tabla `categoria_recurso_donado`
--
ALTER TABLE `categoria_recurso_donado`
  ADD PRIMARY KEY (`id_categoria_recurso`);

--
-- Indices de la tabla `comunidad_vulnerable`
--
ALTER TABLE `comunidad_vulnerable`
  ADD PRIMARY KEY (`id_comunidad`),
  ADD KEY `id_pais` (`id_pais`);

--
-- Indices de la tabla `detalle_donacion_recurso`
--
ALTER TABLE `detalle_donacion_recurso`
  ADD PRIMARY KEY (`id_detalle_donacion`),
  ADD KEY `id_donacion` (`id_donacion`),
  ADD KEY `id_recurso` (`id_recurso`);

--
-- Indices de la tabla `donacion`
--
ALTER TABLE `donacion`
  ADD PRIMARY KEY (`id_donacion`),
  ADD KEY `id_donante` (`id_donante`),
  ADD KEY `id_campania` (`id_campania`);

--
-- Indices de la tabla `donante`
--
ALTER TABLE `donante`
  ADD PRIMARY KEY (`id_donante`),
  ADD KEY `id_pais` (`id_pais`);

--
-- Indices de la tabla `entrega_donacion`
--
ALTER TABLE `entrega_donacion`
  ADD PRIMARY KEY (`id_entrega`),
  ADD KEY `id_donacion` (`id_donacion`),
  ADD KEY `id_comunidad` (`id_comunidad`),
  ADD KEY `id_estado_entrega` (`id_estado_entrega`);

--
-- Indices de la tabla `estado_entrega`
--
ALTER TABLE `estado_entrega`
  ADD PRIMARY KEY (`id_estado_entrega`);

--
-- Indices de la tabla `pais`
--
ALTER TABLE `pais`
  ADD PRIMARY KEY (`id_pais`);

--
-- Indices de la tabla `recurso_donado`
--
ALTER TABLE `recurso_donado`
  ADD PRIMARY KEY (`id_recurso`),
  ADD KEY `id_categoria_recurso` (`id_categoria_recurso`);

--
-- Indices de la tabla `rol_usuario`
--
ALTER TABLE `rol_usuario`
  ADD PRIMARY KEY (`id_rol`);

--
-- Indices de la tabla `usuario_sistema`
--
ALTER TABLE `usuario_sistema`
  ADD PRIMARY KEY (`id_usuario`),
  ADD UNIQUE KEY `usuario` (`usuario`),
  ADD KEY `id_rol` (`id_rol`);

--
-- Indices de la tabla `voluntario`
--
ALTER TABLE `voluntario`
  ADD PRIMARY KEY (`id_voluntario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `auditoria_sistema`
--
ALTER TABLE `auditoria_sistema`
  MODIFY `id_auditoria` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT de la tabla `campania`
--
ALTER TABLE `campania`
  MODIFY `id_campania` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `categoria_recurso_donado`
--
ALTER TABLE `categoria_recurso_donado`
  MODIFY `id_categoria_recurso` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `comunidad_vulnerable`
--
ALTER TABLE `comunidad_vulnerable`
  MODIFY `id_comunidad` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `detalle_donacion_recurso`
--
ALTER TABLE `detalle_donacion_recurso`
  MODIFY `id_detalle_donacion` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `donacion`
--
ALTER TABLE `donacion`
  MODIFY `id_donacion` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `donante`
--
ALTER TABLE `donante`
  MODIFY `id_donante` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `entrega_donacion`
--
ALTER TABLE `entrega_donacion`
  MODIFY `id_entrega` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `estado_entrega`
--
ALTER TABLE `estado_entrega`
  MODIFY `id_estado_entrega` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `pais`
--
ALTER TABLE `pais`
  MODIFY `id_pais` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=4;

--
-- AUTO_INCREMENT de la tabla `recurso_donado`
--
ALTER TABLE `recurso_donado`
  MODIFY `id_recurso` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT de la tabla `rol_usuario`
--
ALTER TABLE `rol_usuario`
  MODIFY `id_rol` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `usuario_sistema`
--
ALTER TABLE `usuario_sistema`
  MODIFY `id_usuario` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `voluntario`
--
ALTER TABLE `voluntario`
  MODIFY `id_voluntario` int(11) NOT NULL AUTO_INCREMENT;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `asignacion_voluntario_entrega`
--
ALTER TABLE `asignacion_voluntario_entrega`
  ADD CONSTRAINT `asignacion_voluntario_entrega_ibfk_1` FOREIGN KEY (`id_entrega`) REFERENCES `entrega_donacion` (`id_entrega`),
  ADD CONSTRAINT `asignacion_voluntario_entrega_ibfk_2` FOREIGN KEY (`id_voluntario`) REFERENCES `voluntario` (`id_voluntario`);

--
-- Filtros para la tabla `auditoria_sistema`
--
ALTER TABLE `auditoria_sistema`
  ADD CONSTRAINT `auditoria_sistema_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuario_sistema` (`id_usuario`);

--
-- Filtros para la tabla `comunidad_vulnerable`
--
ALTER TABLE `comunidad_vulnerable`
  ADD CONSTRAINT `comunidad_vulnerable_ibfk_1` FOREIGN KEY (`id_pais`) REFERENCES `pais` (`id_pais`);

--
-- Filtros para la tabla `detalle_donacion_recurso`
--
ALTER TABLE `detalle_donacion_recurso`
  ADD CONSTRAINT `detalle_donacion_recurso_ibfk_1` FOREIGN KEY (`id_donacion`) REFERENCES `donacion` (`id_donacion`),
  ADD CONSTRAINT `detalle_donacion_recurso_ibfk_2` FOREIGN KEY (`id_recurso`) REFERENCES `recurso_donado` (`id_recurso`);

--
-- Filtros para la tabla `donacion`
--
ALTER TABLE `donacion`
  ADD CONSTRAINT `donacion_ibfk_1` FOREIGN KEY (`id_donante`) REFERENCES `donante` (`id_donante`),
  ADD CONSTRAINT `donacion_ibfk_2` FOREIGN KEY (`id_campania`) REFERENCES `campania` (`id_campania`);

--
-- Filtros para la tabla `donante`
--
ALTER TABLE `donante`
  ADD CONSTRAINT `donante_ibfk_1` FOREIGN KEY (`id_pais`) REFERENCES `pais` (`id_pais`);

--
-- Filtros para la tabla `entrega_donacion`
--
ALTER TABLE `entrega_donacion`
  ADD CONSTRAINT `entrega_donacion_ibfk_1` FOREIGN KEY (`id_donacion`) REFERENCES `donacion` (`id_donacion`),
  ADD CONSTRAINT `entrega_donacion_ibfk_2` FOREIGN KEY (`id_comunidad`) REFERENCES `comunidad_vulnerable` (`id_comunidad`),
  ADD CONSTRAINT `entrega_donacion_ibfk_3` FOREIGN KEY (`id_estado_entrega`) REFERENCES `estado_entrega` (`id_estado_entrega`);

--
-- Filtros para la tabla `recurso_donado`
--
ALTER TABLE `recurso_donado`
  ADD CONSTRAINT `recurso_donado_ibfk_1` FOREIGN KEY (`id_categoria_recurso`) REFERENCES `categoria_recurso_donado` (`id_categoria_recurso`);

--
-- Filtros para la tabla `usuario_sistema`
--
ALTER TABLE `usuario_sistema`
  ADD CONSTRAINT `usuario_sistema_ibfk_1` FOREIGN KEY (`id_rol`) REFERENCES `rol_usuario` (`id_rol`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
