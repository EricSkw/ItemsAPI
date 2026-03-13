# SETUP DOCKER

1. Start a Kafka container by running the following command:

`docker run -d --name=kafka -p 9092:9092 apache/kafka`
2. Create topic

`docker exec -ti kafka /opt/kafka/bin/kafka-console-producer.sh --bootstrap-server :9092 --topic items-topic`