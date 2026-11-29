SELECT estado, COUNT(*) FROM "SwapCloset".solicitud GROUP BY estado;
SELECT c.nombre, COUNT(p.id_prenda) FROM "SwapCloset".categoria c LEFT JOIN "SwapCloset".prenda p ON p.id_categoria=c.id_categoria GROUP BY c.id_categoria,c.nombre;
SELECT DATE_TRUNC('month',fecha_publicacion) AS mes, COUNT(*) FROM "SwapCloset".prenda GROUP BY 1 ORDER BY 1;
