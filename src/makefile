#Сборка всего проекта

all: rebuild
	docker-compose build
	docker-compose up


#Запуск БД
rebuild_bd: rebuild
	docker-compose -p shop_api up -d database


rebuild:
	docker-compose  down -v

#Очистка проекта
clean:
	docker-compose -p shop_api down -v
