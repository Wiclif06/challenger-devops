INSERT INTO tb_pet (nome, especie, raca, tutor, nascimento, status_clinico)
SELECT 'Thor', 'Cachorro', 'Golden Retriever', 'Mariana Souza', DATE '2021-05-10', 'Acompanhamento preventivo'
WHERE NOT EXISTS (SELECT 1 FROM tb_pet WHERE nome = 'Thor');

INSERT INTO tb_pet (nome, especie, raca, tutor, nascimento, status_clinico)
SELECT 'Mia', 'Gato', 'Siamês', 'Rafael Lima', DATE '2020-08-21', 'Controle de vacinação e exames'
WHERE NOT EXISTS (SELECT 1 FROM tb_pet WHERE nome = 'Mia');
