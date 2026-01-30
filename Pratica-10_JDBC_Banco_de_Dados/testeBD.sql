use discdb;
Select m.titulo, a.nome from artista a inner join disco d on a.CodArt = d.CodArt
inner join faixa f on f.CodDisco = d.CodDisco 
inner join musica m on m.CodMus = f.CodMus group by m.CodMus order by m.CodMus;
