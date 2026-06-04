
Notes / Setup Instructions
The project was initially developed using JDK 26, but Lombok did not work correctly with this version.
The project was rolled back to JDK 21, which is the current Long-Term Support (LTS) version.
Messaging Configuration

The current implementation supports Spring Cloud Stream.
If you want to use REST API calls instead of Spring Cloud Stream:
Producer Application Changes
Comment out the following class:
com.reunote.producer.stream.KafkaProducerStreams
Use the REST controller instead:
com.reunite.producer.controller.KafkaProducerRiderLocation

Send requests using Postman:
POST Request
POST http://localhost:8080/api-v1/send
Request Body (raw text)

message for reunite-topic-new here...
Configuration Changes
Uncomment the required settings in:
resources/application.yaml
Comment out the section under:
cloud:
  in both producer and consumer applications

-------  useful links  --------
https://www.youtube.com/watch?v=NWLwGtkBrkQ&t=346s  --- kafka zookeeper
https://www.youtube.com/watch?v=yngPlYm23YU  --- claude code AI

# Getting Started
https://www.youtube.com/watch?v=NWLwGtkBrkQ&t=352s

Install Docker
1. install zookeeper
   docker run -d
   -- name zookeeper
   -p 2181:2181
   -e ZOOKEEPER_CLIENT_PORT=2181
   -e ZOOKEEPER_TICK_TIME=2000
   confluentinc/cp-zookeeper:7.5.0

2. install kafka images
   docker run -d
   --name kafka
   -p 9092:9092
   -e KAFKA_BROKER_ID=1
   -e KAFKA_ZOOKEEPER_CONNECT=zookeeper:2181
   -e KAFKA_ADVERTISED_LISTENERS=PLAINTEXT://localhost:9092
   -e KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR=1
   --link zookeeper confluentinc/cp-kafka:7.5.0

3. Check that both containers started in docker desktop or execute : docker ps -a command to verify
4. Start producer application and then start consumer application. You should be able to see messages produced and consumed.

### Guides Other relevant information
https://www.youtube.com/watch?v=NWLwGtkBrkQ&t=352s
https://www.youtube.com/watch?v=d-NJTcTvyhw

1.start zookeeper and kafka cotainers
2. start kafka  command line tool CLI inside container. docker execute -it ( keep input open, allocate terminal ) container name and bash - open bash shell
   PS C:\DEV\CorderJavaRefresher> docker exec -it kafka bash
   [appuser@5a6a6ab8a53e ~]$

3. Create kafka topic my-topic
   [appuser@5a6a6ab8a53e ~]$ kafka-topics --create --topic my-topic --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1

4. List all the topics
   [appuser@5a6a6ab8a53e ~]$ kafka-topics --list --bootstrap-server localhost:9092
   [appuser@5a6a6ab8a53e ~]$ kafka-topics --list --bootstrap-server localhost:9092
   __consumer_offsets
   my-topic
   reunite-topic

5. describe topic
   [appuser@5a6a6ab8a53e ~]$ kafka-topics --describe --topic my-topic --bootstrap-server localhost:9092
   [appuser@5a6a6ab8a53e ~]$ kafka-topics --describe --topic my-topic --bootstrap-server localhost:9092
   Topic: my-topic TopicId: te_R3jFBRMGtoOcalvo1Xg PartitionCount: 3       ReplicationFactor: 1    Configs:
   Topic: my-topic Partition: 0    Leader: 1       Replicas: 1     Isr: 1
   Topic: my-topic Partition: 1    Leader: 1       Replicas: 1     Isr: 1
   Topic: my-topic Partition: 2    Leader: 1       Replicas: 1     Isr: 1
6. kafka producer produce a message. Starts > mode where you can type a message and then press enter.
   [appuser@5a6a6ab8a53e ~]$ kafka-console-producer --topic reunite-topic --bootstrap-server localhost:9092
   [appuser@5a6a6ab8a53e ~]$ kafka-console-producer --topic reunite-topic --bootstrap-server localhost:9092
>First PRODUCER message to reunite topic - first                                                                    
>This is second message to reunite-topic - second

----  START NEW TERMINAL FOR CONSUMER ---
7. Start kafka CONSUMER for reunite-topic  
   PS C:\DEV\CorderJavaRefresher> docker exec -it kafka bash
   [appuser@5a6a6ab8a53e ~]$  kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --from-beginning

CTRL > C
----  CONSUMER IN THE GROUP --- ( only one consumer in a group can consume topic )
8. Start kafka CONSUMER for reunite-topic
   [appuser@5a6a6ab8a53e ~]$  kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 group --reunite-group --from-beginning
   PS C:\DEV\CorderJavaRefresher> docker exec -it kafka bash
   [appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group --reunite-group --from-beginning
   First PRODUCER message to reunite topic - first
   This is second message to reunite-topic - second
   =============================================================
   Writing messages to a specific partition by a producer:  key1 is order1   and  key2 is order2
   [appuser@5a6a6ab8a53e ~]$ kafka-console-producer --topic reunite-topic --bootstrap-server localhost:9092 --property "parse.key=true" --property "key.separator=:"
>order1:created
>order2:payed

consumer1)
PS C:\DEV\CorderJavaRefresher> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group --reunite-group --from-beginning
First PRODUCER message to reunite topic - first
This is second message to reunite-topic - second
^CProcessed a total of 2 messages
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group --reunite-group --from-beginning
created

consumer 2)
PS C:\DEV\CorderJavaRefresher> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group --reunite-group --from-beginning
^CProcessed a total of 0 messages
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group --reunite-group --from-beginning
payed

[appuser@5a6a6ab8a53e ~]$ kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group --reunite-group
[appuser@5a6a6ab8a53e ~]$ kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group --reunite-group
GROUP           TOPIC           PARTITION  CURRENT-OFFSET  LOG-END-OFFSET  LAG             CONSUMER-ID                                           HOST            CLIENT-ID
--reunite-group reunite-topic   0          3               3               0               console-consumer-399aa50a-ce7f-4a9d-b327-fd2fb628df62 /127.0.0.1      console-consumer
--reunite-group reunite-topic   1          0               0               0               console-consumer-399aa50a-ce7f-4a9d-b327-fd2fb628df62 /127.0.0.1      console-consumer
--reunite-group reunite-topic   2          1               1               0               console-consumer-86805215-1859-4091-8984-14a10a980f20 /127.0.0.1      console-consumer
[appuser@5a6a6ab8a53e ~]$

===========================   spring boot producer  =============================

kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group --reunite-group --from-beginning

[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --from-beginning
First PRODUCER message to reunite topic - first
This is second message to reunite-topic - second
created
created
created
"Here the message"                //OK returned ALL the messages send by producer  (Including spring boot POST method)
payed
payed
payed

/////////  for group nothing is returned as GROUP is not specified at the moment ///////
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group --reunite-group --from-beginning

/// message received by consumer ... starting from ofset
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092
"New Producer messsage"

|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||
kafka-consumer-groups --bootstrap-server localhost:9092 --list
S C:\DEV\REUNITE_KAFKA\producer> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-consumer-groups --bootstrap-server localhost:9092 --list
my-group
--reunite-group
console-consumer-91734

kafka-console-producer --topic reunite-topic --bootstrap-server localhost:9092
====  producer ===
appuser@5a6a6ab8a53e ~]$ kafka-console-producer --topic reunite-topic --bootstrap-server localhost:9092 --property "parse.key=true" --property "key.separator=:"
>igor1:buy ticket
>igor2:travel to the country
>igor3:message for consumer 2
=== consumer 1 ===
PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group reunite-group --from-beginning
First PRODUCER message to reunite topic - first
This is second message to reunite-topic - second
created
created
created
"Here the message"
payed
payed
payed
"New Producer messsage"
"It is Thursday Producer messsage"
"It is Friday Producer messsage..."
buy ticket
travel to the country

=== consumer2 new terminal for a new consumer ===
PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic --bootstrap-server localhost:9092 --group reunite-group --from-beginning
message for consumer 2

=== describe partitions in reunite-group ===
PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group reunite-group

GROUP           TOPIC           PARTITION  CURRENT-OFFSET  LOG-END-OFFSET  LAG             CONSUMER-ID                                           HOST            CLIENT-ID
reunite-group   reunite-topic   0          5               5               0               console-consumer-7b0f008f-3113-469d-b7dd-9e8b68b72235 /127.0.0.1      console-consumer
reunite-group   reunite-topic   1          2               2               0               console-consumer-7b0f008f-3113-469d-b7dd-9e8b68b72235 /127.0.0.1      console-consumer
reunite-group   reunite-topic   2          8               8               0               console-consumer-b7e7a177-3555-427f-8841-e109841e6283 /127.0.0.1      console-consumer
[appuser@5a6a6ab8a53e ~]$

============  show all topics  ================

[appuser@5a6a6ab8a53e ~]$ kafka-topics --list --bootstrap-server localhost:9092
__consumer_offsets
my-topic
reunite-topic
reunite-topic-new
[appuser@5a6a6ab8a53e ~]$

[appuser@5a6a6ab8a53e ~]$ kafka-topics --describe --topic reunite-topic-new --bootstrap-server localhost:9092

===  consumer ok received json object ===
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --from-beginning
{"riderId":"Rider-Maidenhead-123","latitude":51.5228,"longitude":0.7199}

appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --from-beginning

appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --group reunite-group --from-beginning

===============   spring-cloud-streams  ============

Producer stream call:
Consumer listening to the topic: reunite-topic-new
PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --from-beginning
{"riderId":"Rider-Maidenhead-123","latitude":51.5228,"longitude":0.7199}
{"riderId":"Rider-Maidenhead-123","latitude":51.5228,"longitude":0.7199}
{"riderId":"Rider-Maidenhead-123","latitude":51.5228,"longitude":0.7199}

PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-topics --list --bootstrap-server localhost:9092
__consumer_offsets
my-topic
reunite-topic
reunite-topic-new
sendRiderLocation-in-0
uppercase-in-0
uppercase-out-0
[appuser@5a6a6ab8a53e ~]$ kafka-topics --describe --topic  reunite-topic-new --bootstrap-server localhost:9092
Topic: reunite-topic-new        TopicId: hssby9m8QBCHAWqjSA4bog PartitionCount: 3       ReplicationFactor: 1    Configs:
Topic: reunite-topic-new        Partition: 0    Leader: 1       Replicas: 1     Isr: 1
Topic: reunite-topic-new        Partition: 1    Leader: 1       Replicas: 1     Isr: 1
Topic: reunite-topic-new        Partition: 2    Leader: 1       Replicas: 1     Isr: 1
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --group reunite-group --from-beginning --property print.partition=true

[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --group reunite-group --from-beginning --property print.partition=true
fro-beginning is not a recognized option
Option                                   Description
------                                   -----------                            
--bootstrap-server <String: server to    REQUIRED: The server(s) to connect to.
connect to>                                                                   
--consumer-property <String:             A mechanism to pass user-defined       
consumer_prop>                           properties in the form key=value to  
the consumer.                        
--consumer.config <String: config file>  Consumer config properties file. Note  
that [consumer-property] takes       
precedence over this config.

===================================================================================================
PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
kafka-topics --describe --topic  reunite-topic-new --bootstrap-server localhost:9092
kafka-topics --describe --topic  rider-status-topic --bootstrap-server localhost:9092


PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash

[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --group reunite-group --from-beginning --property print.partition=true
Partition:2     {"riderId":"Maidenhead-Rider-737","latitude":51.5228,"longitude":0.7199}
Partition:2     {"riderId":"Maidenhead-Rider-737","latitude":51.5228,"longitude":0.7199}
Partition:1     {"riderId":"Maidenhead-Rider-7XX","latitude":51.5228,"longitude":0.7199}
Partition:1     {"riderId":"Maidenhead-Rider-7XX","latitude":51.5228,"longitude":0.7199}
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic rider-status-topic --bootstrap-server localhost:9092 --group rider-group --from-beginning --property print.partition=true

===============   spring-cloud-streams  ============

Producer stream call:
Consumer listening to the topic: reunite-topic-new
PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --from-beginning
{"riderId":"Rider-Maidenhead-123","latitude":51.5228,"longitude":0.7199}
{"riderId":"Rider-Maidenhead-123","latitude":51.5228,"longitude":0.7199}
{"riderId":"Rider-Maidenhead-123","latitude":51.5228,"longitude":0.7199}

PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-topics --list --bootstrap-server localhost:9092
__consumer_offsets
my-topic
reunite-topic
reunite-topic-new
sendRiderLocation-in-0
uppercase-in-0
uppercase-out-0
[appuser@5a6a6ab8a53e ~]$ kafka-topics --describe --topic  reunite-topic-new --bootstrap-server localhost:9092
Topic: reunite-topic-new        TopicId: hssby9m8QBCHAWqjSA4bog PartitionCount: 3       ReplicationFactor: 1    Configs:
Topic: reunite-topic-new        Partition: 0    Leader: 1       Replicas: 1     Isr: 1
Topic: reunite-topic-new        Partition: 1    Leader: 1       Replicas: 1     Isr: 1
Topic: reunite-topic-new        Partition: 2    Leader: 1       Replicas: 1     Isr: 1
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --group reunite-group --from-beginning --property print.partition=true

[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --group reunite-group --from-beginning --property print.partition=true
fro-beginning is not a recognized option
Option                                   Description
------                                   -----------
--bootstrap-server <String: server to    REQUIRED: The server(s) to connect to.
connect to>
--consumer-property <String:             A mechanism to pass user-defined
consumer_prop>                           properties in the form key=value to
the consumer.
--consumer.config <String: config file>  Consumer config properties file. Note
that [consumer-property] takes
precedence over this config.

===================================================================================================

[appuser@5a6a6ab8a53e ~]$ kafka-topics --list --bootstrap-server localhost:9092

PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash
[appuser@5a6a6ab8a53e ~]$ kafka-topics --list --bootstrap-server localhost:9092

kafka-topics --describe --topic  reunite-topic-new --bootstrap-server localhost:9092
kafka-topics --describe --topic  rider-status-topic --bootstrap-server localhost:9092


PS C:\DEV\REUNITE_KAFKA> docker exec -it kafka bash

[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic reunite-topic-new --bootstrap-server localhost:9092 --group reunite-group --from-beginning --property print.partition=true
Partition:2     {"riderId":"Maidenhead-Rider-737","latitude":51.5228,"longitude":0.7199}
Partition:2     {"riderId":"Maidenhead-Rider-737","latitude":51.5228,"longitude":0.7199}
Partition:1     {"riderId":"Maidenhead-Rider-7XX","latitude":51.5228,"longitude":0.7199}
Partition:1     {"riderId":"Maidenhead-Rider-7XX","latitude":51.5228,"longitude":0.7199}
[appuser@5a6a6ab8a53e ~]$ kafka-console-consumer --topic rider-status-topic --bootstrap-server localhost:9092 --group rider-group --from-beginning --property print.partition=true


