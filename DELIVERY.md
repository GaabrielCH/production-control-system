# 🚀 Production Control System - Entrega do Teste Prático

## 📦 Conteúdo da Entrega

Este projeto contém um sistema completo de controle de produção desenvolvido conforme os requisitos do teste prático da Autoflex.

### Estrutura do Projeto

```
production-control-system/
├── backend/                 # API REST em Quarkus (Java 17)
├── frontend/               # Aplicação React com Redux
├── docs/                   # Documentação completa
│   ├── INSTALLATION.md    # Guia de instalação detalhado
│   ├── API.md             # Documentação da API
│   ├── ARCHITECTURE.md    # Arquitetura do sistema
│   └── sample-data.sql    # Dados de exemplo
├── docker-compose.yml     # Configuração Docker
└── README.md              # Documentação principal
```

## ✅ Checklist de Requisitos Atendidos

### Requisitos Não-Funcionais
- ✅ **RNF001**: Sistema web compatível com Chrome, Firefox e Edge
- ✅ **RNF002**: Arquitetura API (backend separado do frontend)
- ✅ **RNF003**: Frontend responsivo
- ✅ **RNF004**: PostgreSQL como SGBD (suporta também MySQL e Oracle)
- ✅ **RNF005**: Backend desenvolvido em Quarkus
- ✅ **RNF006**: Frontend desenvolvido em React com Redux
- ✅ **RNF007**: Código em inglês (backend, frontend, banco de dados)

### Requisitos Funcionais
- ✅ **RF001**: CRUD de produtos no backend
- ✅ **RF002**: CRUD de matérias-primas no backend
- ✅ **RF003**: CRUD de associações produto-matéria-prima no backend
- ✅ **RF004**: Consulta de sugestão de produção no backend
- ✅ **RF005**: Interface para CRUD de produtos
- ✅ **RF006**: Interface para CRUD de matérias-primas
- ✅ **RF007**: Interface para associar matérias-primas aos produtos
- ✅ **RF008**: Interface para visualizar sugestão de produção

### Recursos Desejáveis
- ✅ **Testes Unitários**: Backend (JUnit 5) e Frontend (Vitest)
- ✅ **Testes de Integração**: Cypress para testes E2E

## 🚀 Quick Start

### Opção 1: Docker (Mais Rápido)

```bash
# Clone ou baixe o projeto
cd production-control-system

# Suba todos os serviços
docker-compose up -d

# Acesse a aplicação
# Frontend: http://localhost:3000
# Backend API: http://localhost:8080
# Swagger UI: http://localhost:8080/swagger-ui
```

### Opção 2: Instalação Manual

#### 1. Backend
```bash
cd backend

# Configurar banco de dados no application.properties
# Criar database "production_control" no PostgreSQL

# Executar
./mvnw quarkus:dev

# API disponível em: http://localhost:8080
# Swagger: http://localhost:8080/swagger-ui
```

#### 2. Frontend
```bash
cd frontend

# Instalar dependências
npm install

# Executar
npm run dev

# Aplicação disponível em: http://localhost:3000
```

## 📚 Documentação Completa

### Guias Principais
1. **README.md** - Visão geral e features
2. **docs/INSTALLATION.md** - Instalação passo a passo
3. **docs/API.md** - Documentação completa da API REST
4. **docs/ARCHITECTURE.md** - Arquitetura e design do sistema

### API Endpoints

**Produtos:**
- GET `/api/products` - Listar produtos
- POST `/api/products` - Criar produto
- PUT `/api/products/{id}` - Atualizar produto
- DELETE `/api/products/{id}` - Deletar produto

**Matérias-Primas:**
- GET `/api/raw-materials` - Listar matérias-primas
- POST `/api/raw-materials` - Criar matéria-prima
- PUT `/api/raw-materials/{id}` - Atualizar matéria-prima
- DELETE `/api/raw-materials/{id}` - Deletar matéria-prima

**Produção:**
- GET `/api/production/suggestion` - Obter sugestão de produção

## 🧪 Testes

### Backend
```bash
cd backend
./mvnw test
```

### Frontend - Unit Tests
```bash
cd frontend
npm test
```

### Frontend - E2E Tests (Cypress)
```bash
cd frontend
npm run cypress:open  # Modo interativo
npm run cypress:run   # Modo headless
```

## 🎯 Funcionalidades Principais

### 1. Gestão de Produtos
- Criar, editar e excluir produtos
- Definir nome e valor
- Associar matérias-primas com quantidades necessárias
- Visualização em grid responsivo

### 2. Gestão de Matérias-Primas
- CRUD completo
- Controle de estoque
- Indicadores visuais de estoque baixo
- Listagem em tabela responsiva

### 3. Sugestão de Produção
- Cálculo automático baseado em estoque disponível
- Priorização por valor do produto (maior valor primeiro)
- Exibição de quantidades produzíveis
- Cálculo de valor total da produção

### 4. Algoritmo de Produção
```
1. Ordena produtos por valor (decrescente)
2. Para cada produto:
   a. Calcula quantidade máxima produzível
   b. Aloca matérias-primas
   c. Atualiza estoque disponível
3. Retorna lista de produção sugerida
```

## 💡 Destaques Técnicos

### Backend
- **Quarkus** - Framework moderno e rápido
- **Panache ORM** - Simplifica acesso a dados
- **OpenAPI/Swagger** - Documentação automática da API
- **Testes Unitários** - Cobertura de código
- **Suporte Multi-DB** - PostgreSQL, MySQL, Oracle

### Frontend
- **React 18** - Latest version
- **Redux Toolkit** - Gerenciamento de estado moderno
- **Vite** - Build tool extremamente rápido
- **Responsivo** - Mobile-first design
- **Cypress** - Testes E2E confiáveis

### Arquitetura
- **Separação de Responsabilidades** - Backend/Frontend independentes
- **RESTful API** - Padrões REST bem definidos
- **Clean Code** - Código limpo e bem documentado
- **Padrões de Projeto** - Repository, Service Layer, DTO

## 📊 Exemplo de Uso

### Cenário
1. Criar matérias-primas:
   - Madeira: 1000 unidades
   - Aço: 500 unidades

2. Criar produto:
   - Cadeira - Valor: $150
   - Requer: 10 Madeira, 2 Aço

3. Sugestão de Produção:
   - Sistema calcula: Pode produzir 100 cadeiras
   - Limitado por: Madeira (1000/10=100)
   - Valor total: $15,000

## 🔧 Tecnologias Utilizadas

**Backend:**
- Java 17
- Quarkus 3.6.4
- Hibernate ORM with Panache
- PostgreSQL
- JUnit 5
- REST Assured
- Maven

**Frontend:**
- React 18.2
- Redux Toolkit
- React Router v6
- Axios
- Vite
- Vitest
- Cypress
- React Icons

## 📝 Próximos Passos (Para Produção)

1. Implementar autenticação/autorização
2. Adicionar paginação nas listagens
3. Implementar filtros e busca avançada
4. Criar dashboards e relatórios
5. Adicionar notificações em tempo real
6. Implementar auditoria de alterações
7. Setup de CI/CD
8. Monitoramento e logging

## 🤝 Contato

Projeto desenvolvido como teste prático para a **Autoflex**.

Para dúvidas ou esclarecimentos sobre a implementação, estou à disposição.

## 📄 Licença

Projeto proprietário - Teste Prático Autoflex

---

**Desenvolvido com atenção aos requisitos e boas práticas de desenvolvimento.**

✨ **Obrigado pela oportunidade!**
