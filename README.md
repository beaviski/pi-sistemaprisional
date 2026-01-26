. Requisitos Funcionais
Cadastro e Consulta de Detentos
RF001: O sistema deve permitir o cadastro de um novo detento com id de registro, nome, cpf, idade e unidade prisional atual

RF002: O sistema deve permitir a busca de detentos por nome ou número de registro

RF003: O sistema deve permitir a edição ou remoção dos dados dos detentos

RF004: O sistema deve permitir o upload de relatórios confidenciais da polícia, vinculados a um detento.

RF005: Apenas usuários com permissão especial (agente investigadores) podem visualizar os relatórios.

RF006: O sistema deve possuir autenticação por login e senha.

RF007: O sistema deve diferenciar o nível de permissão entre agente, agente investigador e administrador.

6. Requisitos Não Funcionais
RNF001: O sistema deve criptografar todos os dados sensíveis armazenados.

RNF002: O sistema deve estar disponível 24 horas por dia, 7 dias por semana.

RNF003: Deve ser realizado o backup dos dados a cada dia ou alteração.

RNF004: O sistema deve seguir os princípios da LGPD para proteção de dados pessoais.

RNF005: A interface deve ser basica e acessível em dispositivos móveis.
----------------------------------------------------------------------------------------------------------
7. Tecnologias Previstas
- Backend:  Java
- Banco de Dados: MySQL
- Segurança: criptografia AES/hash para o banco de dados sensíveis
