# Minimundo - Jakarta EE sample project

Projeto exemplo convertido do seu app React para Jakarta EE (JSF + JPA) com PostgreSQL.

## Como abrir no NetBeans
1. Baixe e extraia o zip.
2. Abra como projeto Maven (`pom.xml`) no NetBeans.
3. Configure datasource JTA no seu servidor (Payara/GlassFish/WildFly).
   - Nome JNDI sugerido: `jdbc/minimundo` ou configure `java:comp/DefaultDataSource`.
4. Crie o schema no PostgreSQL usando `schema.sql` (opcional).
5. Deploy no servidor Jakarta EE (Payara/GlassFish/WildFly).

## O que está incluído
- Entidades JPA: Cliente, Profissional, EspacoAtendimento, Servico, Agendamento
- DAO genérico e exemplos
- Services para regras básicas
- Managed Beans JSF (LoginBean, AgendamentoBean)
- Páginas JSF básicas em `src/main/webapp/pages`
- Script SQL `schema.sql`

Este é um esqueleto para começar — complete hashing de senha, validações, internacionalização, testes e ajustes conforme necessário.
