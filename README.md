# Trabalho Back-End | API REST | UNINTER 

![Java](https://img.shields.io/badge/Java-gray?style=for-the-badge&logo=openjdk&logoColor=red)
![Spring Boot](https://img.shields.io/badge/springboot-gray?style=for-the-badge&logo=springboot&logoColor=red)
![Postman](https://img.shields.io/badge/postman-gray?style=for-the-badge&logo=postman&logoColor=red)
![MySQL](https://img.shields.io/badge/mysql-gray?style=for-the-badge&logo=mysql&logoColor=red)


## Como configurar as variáveis de ambiente:

```application.properties
DB_URL=
DB_USERNAME=
DB_PASSWORD=
```
<strong>Use de referência o .env.exemplo, depois crie um .env na raiz do projeto usando o modelo de chaves acima.</strong>

## Exemplos de requisições JSON: 

### <strong>POST</strong> <code>/clientes</code>

```json
{
  "nome": "João da Silva",
  "email": "joao.silva@email.com",
  "telefone": "11952149812",
  "cpf": "12345678900"
}
```

### <strong>POST</strong> <code>/produtos</code>

```json
{
  "nome": "Baozi ",
  "descricao": "Pão chinês cozido no vapor recheado com carne suína temperada",
  "preco": 5,
  "quantidadeEstoque": 4,
  "categoria": {
      "id": 1
  }
}
```
### <strong>POST</strong> <code>/pedidos</code>

```json
{
   "valorTotal": 3.6,
   "status": "PENDENTE",
   "cliente": {
       "id": 1
   }
}
```
### <strong>POST</strong> <code>/itens-pedido</code>

```json
{
  "quantidade": 4,
  "precoUnitario": 4,
  "pedido": {
    "id": 1
  },
  "produto": {
    "id": 1
  }
}
```
<strong>No ID do pedido, utilize o ID gerado pelo SGBD para o pedido. O mesmo se aplica ao produto.</strong>


### <strong>POST</strong> <code>/categorias</code>

```json
{
  "nome": "Baozi",
  "descricao": "Pães chineses cozidos no vapor com recheios salgados tradicionais"
}
```

"# trabalho-back-end-uninter" 
