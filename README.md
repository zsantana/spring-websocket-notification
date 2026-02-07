# API de Notificação de Eventos - Spring Boot + WebSocket

## Descrição
API REST desenvolvida em Java 21 com Spring Boot que recebe notificações de eventos e as transmite em tempo real via WebSocket.

## Tecnologias
- Java 21
- Spring Boot 3.2.1
- Spring WebSocket
- Maven
- Lombok

## Tipos de Eventos
- **EVENTO_1**: Evento do tipo 1
- **EVENTO_2**: Evento do tipo 2
- **EVENTO_3**: Evento do tipo 3

## Endpoints REST

### 1. Notificar Evento
```http
POST /api/eventos/notificar
Content-Type: application/json

{
  "tipoEvento": "EVENTO_1",
  "mensagem": "Mensagem personalizada do evento",
  "origem": "Sistema XYZ"
}
```

### 2. Listar Tipos de Eventos
```http
GET /api/eventos/tipos
```

### 3. Health Check
```http
GET /api/eventos/health
```

## WebSocket

### Endpoint de Conexão
```
ws://localhost:8080/ws-eventos
```

### Tópicos Disponíveis
- `/topic/eventos` - Recebe todos os eventos
- `/topic/eventos/evento_1` - Recebe apenas eventos do tipo 1
- `/topic/eventos/evento_2` - Recebe apenas eventos do tipo 2
- `/topic/eventos/evento_3` - Recebe apenas eventos do tipo 3

## Como Executar

### Compilar o projeto
```bash
cd evento-notificacao-api
mvn clean package
```

### Executar a aplicação
```bash
mvn spring-boot:run
```

ou

```bash
java -jar target/evento-notificacao-api-1.0.0.jar
```

A aplicação estará disponível em: `http://localhost:8080`

## Testando com cURL

### Notificar Evento 1
```bash
curl -X POST http://localhost:8080/api/eventos/notificar \
  -H "Content-Type: application/json" \
  -d '{
    "tipoEvento": "EVENTO_1",
    "mensagem": "Teste de notificação",
    "origem": "Terminal"
  }'
```

### Listar Tipos de Eventos
```bash
curl http://localhost:8080/api/eventos/tipos
```

## Cliente WebSocket (HTML/JavaScript)

Crie um arquivo `cliente.html` para testar o WebSocket:

```html
<!DOCTYPE html>
<html>
<head>
    <title>Cliente WebSocket - Eventos</title>
    <script src="https://cdn.jsdelivr.net/npm/sockjs-client@1/dist/sockjs.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/stompjs@2.3.3/lib/stomp.min.js"></script>
</head>
<body>
    <h1>Notificações de Eventos</h1>
    <div id="eventos"></div>
    
    <script>
        var socket = new SockJS('http://localhost:8080/ws-eventos');
        var stompClient = Stomp.over(socket);
        
        stompClient.connect({}, function(frame) {
            console.log('Conectado: ' + frame);
            
            // Inscrever em todos os eventos
            stompClient.subscribe('/topic/eventos', function(message) {
                var evento = JSON.parse(message.body);
                mostrarEvento(evento);
            });
        });
        
        function mostrarEvento(evento) {
            var div = document.getElementById('eventos');
            var p = document.createElement('p');
            p.textContent = `[${evento.dataHora}] ${evento.tipoEvento}: ${evento.mensagem}`;
            div.appendChild(p);
        }
    </script>
</body>
</html>
```

## Estrutura do Projeto
```
evento-notificacao-api/
├── src/main/java/com/exemplo/eventonotificacao/
│   ├── EventoNotificacaoApiApplication.java
│   ├── config/
│   │   └── WebSocketConfig.java
│   ├── controller/
│   │   └── EventoController.java
│   ├── dto/
│   │   ├── ApiResponse.java
│   │   ├── EventoNotificacao.java
│   │   └── EventoRequest.java
│   ├── enums/
│   │   └── TipoEvento.java
│   └── service/
│       └── NotificacaoService.java
├── src/main/resources/
│   └── application.properties
├── pom.xml
└── README.md
```
