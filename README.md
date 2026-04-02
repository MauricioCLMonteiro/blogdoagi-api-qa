# API - Testes Automatizados

### Objetivo
Validar os endpoints da [Dog API](https://dog.ceo/dog-api/) garantindo integridade, formato e comportamento esperado.

---

### Stack Técnica
- **Linguagem:** Java 17  
- **Framework de Teste:** JUnit 5  
- **API Testing:** RestAssured  
- **Relatório:** Allure Report  
- **Build Tool:** Maven  

---

### Como Executar
1. Clone o repositório  
   ```bash
   git clone https://github.com/MauricioCLMonteiro/dog-api-tests.git
   ```
2. Acesse o diretório  
   ```bash
   cd dog-api-tests
   ```
3. Execute os testes  
   ```bash
   mvn clean test
   ```
4. Gere o relatório  
   ```bash
   allure serve allure-results
   ```

---

### Endpoints Testados
| Método | Endpoint | Descrição |
|:--------|:-----------|:-----------|
| GET | `/breeds/list/all` | Lista todas as raças |
| GET | `/breed/{breed}/images` | Retorna imagens de uma raça específica |
| GET | `/breeds/image/random` | Retorna uma imagem aleatória |

---

### Autor:
Desenvolvido por Mauricio Cordeiro Lyrio Monteiro - 02/04/2026
