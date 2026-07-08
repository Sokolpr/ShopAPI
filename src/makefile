#Сборка всего проекта

be4: rebuild
	docker-compose build
	docker-compose -p be4 up

all: rebuild
	docker-compose -p shop_api up

#Запуск БД
rebuild_bd: rebuild
	docker-compose -p shop_api up -d database


rebuild:
	docker-compose -p be4 down -v

#Очистка проекта
clean:
	docker-compose -p shop_api down -v
