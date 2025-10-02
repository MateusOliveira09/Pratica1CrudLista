# 🎓 API RESTful - Sistema de Gerenciamento de Alunos

Este projeto consiste em uma **API RESTful** desenvolvida com **Spring Boot**, aplicando a arquitetura **MVC**.  
A aplicação disponibiliza operações de **CRUD** (Criar, Consultar, Atualizar e Remover) para gerenciar alunos em memória, sem uso de banco de dados.  

---

## 🛠️ Tecnologias Implementadas  
- Java 17 ou superior  
- Spring Boot  
- Spring Web  
- Spring Security (ajustado para não exigir autenticação)  
- Maven  

---

## 📂 Organização do Código  
```
src/
└── main/
    └── java/
        └── com/
            └── exemplo/
                └── api/
                    ├── model/
                    │   └── Aluno.java
                    ├── service/
                    │   └── AlunoService.java
                    ├── controller/
                    │   └── AlunoController.java
                    ├── config/
                    │   └── SecurityConfig.java
                    └── ApiApplication.java
```

---

## ▶️ Passos para Execução  

1. **Clonar o repositório:**  
   ```bash
   git clone https://github.com/seu-usuario/API-Aluno.git
   ```

2. **Acessar a pasta do projeto:**  
   ```bash
   cd API-Aluno
   ```

3. **Iniciar a aplicação:**  
   - Caso utilize **Visual Studio Code** com a extensão **Spring Boot Dashboard**:  
     1. Abra o painel (Ctrl+Shift+P → Spring Boot Dashboard).  
     2. Selecione o projeto e clique em **Run**.  

4. A aplicação ficará disponível em:  
   ```
   http://localhost:8080
   ```

---

## 📍 Rotas da API  

### 🗂️ Obter todos os alunos  
```http
GET /alunos
```

### 🔎 Buscar aluno pelo ID  
```http
GET /alunos/{id}
```

### ✏️ Registrar um novo aluno  
```http
POST /alunos
Content-Type: application/json

{
  "nome": "Ana",
  "curso": "Ciência da Computação"
}
```

### ♻️ Alterar informações de um aluno  
```http
PUT /alunos/{id}
Content-Type: application/json

{
  "nome": "Carlos",
  "curso": "Engenharia de Software"
}
```

### 🗑️ Remover aluno do sistema  
```http
DELETE /alunos/{id}
```
