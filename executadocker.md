docker run -d --name zookeeper -p 2181:2181 -e ZOOKEEPER_CLIENT_PORT=2181 confluentinc/cp-zookeeper:7.5.0

docker run -d --name kafka -p 9092:9092 -e KAFKA_ZOOKEEPER_CONNECT=host.docker.internal:2181 -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 confluentinc/cp-kafka:7.5.0

Criar tópico:
docker exec -it kafka kafka-topics --create --topic teste --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

Producer (enviar mensagem):
docker exec -it kafka kafka-console-producer --topic teste --bootstrap-server localhost:9092

Consumer (ler):
docker exec -it kafka kafka-console-consumer --topic teste --from-beginning --bootstrap-server localhost:9092



============

docker run -d --name zookeeper -p 2181:2181 -e ZOOKEEPER_CLIENT_PORT=2181 confluentinc/cp-zookeeper:7.5.0

docker run -d --name kafka -p 9092:9092 -e 


KAFKA_ZOOKEEPER_CONNECT=host.docker.internal:2181 -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092 -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1 confluentinc/cp-kafka:7.5.0

Criar tópico:
docker exec -it kafka kafka-topics --create --topic teste --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1

Producer (enviar mensagem):
docker exec -it kafka kafka-console-producer --topic teste --bootstrap-server localhost:9092

Consumer (ler):
docker exec -it kafka kafka-console-consumer --topic teste --from-beginning --bootstrap-server localhost:9092



##############
docker exec -it kafka kafka-topics --create --topic orders-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1


docker exec -it kafka kafka-topics --create --topic payment-topic --bootstrap-server localhost:9092 --partitions 1 --replication-factor 1



EDA _ Event Driven Archicteture 

Arquitetura voltado para eventos ...


Velocidade de Banco --> Milhões ....

List<Milhoes de Mensagems> 3 minutos ...







--> nesse projeto que estou rodando 2 tópicos

--> orders-topic
--> payment-topic
---> mariadb

+-----------------+
| Tables_in_ifood |
+-----------------+
| order_events    |
| orders          |
| payments        |
+-----------------+
3 rows in set (0.003 sec)

MariaDB [ifood]> desc orders;
+------------+--------------+------+-----+---------+----------------+
| Field      | Type         | Null | Key | Default | Extra          |
+------------+--------------+------+-----+---------+----------------+
| id         | bigint(20)   | NO   | PRI | NULL    | auto_increment |
| created_at | datetime(6)  | YES  |     | NULL    |                |
| status     | varchar(255) | YES  |     | NULL    |                |
| total      | double       | YES  |     | NULL    |                |
| user_id    | bigint(20)   | YES  |     | NULL    |                |
+------------+--------------+------+-----+---------+----------------+
5 rows in set (0.008 sec)

MariaDB [ifood]> desc payments;
+------------+--------------+------+-----+---------+----------------+
| Field      | Type         | Null | Key | Default | Extra          |
+------------+--------------+------+-----+---------+----------------+
| id         | bigint(20)   | NO   | PRI | NULL    | auto_increment |
| amount     | double       | YES  |     | NULL    |                |
| created_at | datetime(6)  | YES  |     | NULL    |                |
| order_id   | bigint(20)   | YES  |     | NULL    |                |
| status     | varchar(255) | YES  |     | NULL    |                |
+------------+--------------+------+-----+---------+----------------+
5 rows in set (0.008 sec)
 
MariaDB [ifood]> desc order_events;
+------------+--------------+------+-----+---------+----------------+
| Field      | Type         | Null | Key | Default | Extra          |
+------------+--------------+------+-----+---------+----------------+
| id         | bigint(20)   | NO   | PRI | NULL    | auto_increment |
| created_at | datetime(6)  | YES  |     | NULL    |                |
| order_id   | bigint(20)   | YES  |     | NULL    |                |
| status     | varchar(255) | YES  |     | NULL    |                |
| total      | double       | YES  |     | NULL    |                |
| user_id    | bigint(20)   | YES  |     | NULL    |                |
+------------+--------------+------+-----+---------+----------------+
6 rows in set (0.006 sec)

=========================================


Parar o Spring Boot
#################


netstat -ano | findstr 8085


##############

taskkill /PID 12345 /F


===================


Rodar o post via curl



curl -X POST "http://localhost:8085/orders?userId=1&total=200"


==============


C:\Users\edson.souza>curl -X POST "http://localhost:8085/orders?userId=1&total=300"
{"userId":1,"total":200.0,"createdAt":"2026-06-23T18:11:24.9125117","id":3,"status":"PENDING"}
C:\Users\edson.souza>

 

curl.exe -X POST "http://localhost:8085/payments?userId=1&status=CONFIRMED"
Pagamento enviado para Kafka





curl -X POST "http://localhost:8085/orders?userId=1&total=800"



curl.exe -X POST "http://localhost:8085/payments?userId=1&status=PAY" 


EDA _ update _ na tabela 

