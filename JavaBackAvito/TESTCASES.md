Тест-кейс 1: Успешное создание объявления (проверка параметра name)

1.Вызвать POST .../api/1/item с коротким name
С телом запроса:
{
  "name": "",
  "price": 1,
  "sellerId": 1,
  "statistics": {
    "contacts": 1,
    "likes": 1,
    "viewCount": 1
  }
}
Проверить:
Код 200
Запомнить status из тела ответа

2 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 20:18:06.758322 +0300 +0300",
        "id": "8f0f69b7-0946-4c64-b067-dd514f6842b4",
        "name": "1",
        "price": 1,
        "sellerId": 1,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
    }
]

3 Вызвать POST .../api/1/item с длинным name + (русский/англ/спецсимволы/цифры)
С телом запроса:

{
        "name": "ТестTest1!@$,.testtesttetesttesttesttesttettesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttestteststttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttestststtesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttestteststesttesttesttestst",
        "price": 1,
        "sellerId": 1,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

4 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 20:22:52.109591 +0300 +0300",
        "id": "470e84c5-b890-4a6f-b750-2e5f333ad708",
        "name": "ТестTest1!@$,.testtesttetesttesttesttesttettesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttestteststttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttestststtesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttesttestteststesttesttesttestst",
        "price": 1,
        "sellerId": 1,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
    }
]

5 Очистить данные после тестирования вызвав 2 раза и передав id из шагов 1,3 DELETE .../api/2/item/{id}
----------------------------------------------------------------------------------------------------------
Тест-кейс 2: Отсутствие создания объявления (проверка параметра name)

1.Вызвать POST .../api/1/item с "" name
С телом запроса:
{
  "name": "",
  "price": 1,
  "sellerId": 1,
  "statistics": {
    "contacts": 1,
    "likes": 1,
    "viewCount": 1
  }
}
Проверить:
Код 400
В теле ответа:  
"message" = "поле name обязательно"

2 Вызвать POST .../api/1/item не передав name 
С телом запроса:

{
        "name": null,
        "price": 1,
        "sellerId": 1,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 400
В теле ответа:  
"message" = "поле name обязательно"

-----------------------------------------------------------------------------------------------

Тест-кейс 3: Получение объявления по несуществующему идентификатору

1.Вызвать GET .../api/1/item/470e84c5-b890-4a6f-b750-2e5f333ad799

Проверить ответ:
Код 404
Тело ответа: 
{
    "result": {
        "message": "item 470e84c5-b890-4a6f-b750-2e5f333ad799 not found",
        "messages": null
    },
    "status": "404"
}
---------------------------------------------------------------------------------------------------
Тест-кейс 4: Успешное создание объявления (проверка параметра price)

1.Вызвать POST .../api/1/item с коротким price
С телом запроса:

{
        "name": "1",
        "price": 1,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

2 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 20:57:59.603229 +0300 +0300",
        "id": "00339648-6db2-41c1-8ea8-ffc7847ecdec",
        "name": "1",
        "price": 1,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
    }
]

3 Вызвать POST .../api/1/item с большим price 
С телом запроса:

{
        "name": "1",
        "price": 999999999999999,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

4 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:01:48.8002 +0300 +0300",
        "id": "75d47bfe-2d84-44e6-b487-5d2b132da80f",
        "name": "1",
        "price": 999999999999999,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
    }
]
5 Вызвать POST .../api/1/item с отрицательным price 
С телом запроса:
{
        "name": "1",
        "price": -12,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

6 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:10:16.464525 +0300 +0300",
        "id": "ac6178e7-888c-4571-9184-b367f81ee062",
        "name": "1",
        "price": -12,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
    }
]

7 Очистить данные после тестирования вызвав 2 раза и передав id из шагов 1,3 DELETE .../api/2/item/{id}
----------------------------------------------------------------------------------------------------------
Тест-кейс 5: Отсутствие создания объявления (проверка параметра price)

1.Вызвать POST .../api/1/item не передав price
С телом запроса:
{
        "name": "1",
    
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 400
В теле ответа:  
 "message": "поле price обязательно"

2 Вызвать POST .../api/1/item с отрицательным price 
С телом запроса:

{
        "name": null,
        "price": 1,
        "sellerId": 1,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 400
В теле ответа:  
"message" = "поле name обязательно"

-----------------------------------------------------------------------------------------------

Тест-кейс 6: Успешное создание объявления (проверка параметра sellerId )


1.Вызвать POST .../api/1/item с коротким sellerId
С телом запроса:

{
        "name": "1",
        "price": 2,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

2 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:25:41.057362 +0300 +0300",
        "id": "d552b278-56df-41d1-81aa-206ca5982112",
        "name": "1",
        "price": 2,
        "sellerId": 1,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
    }
]

3 Вызвать POST .../api/1/item с большим sellerId 
С телом запроса:
{
        "name": "1",
        "price": 2,
        "sellerId": 19999999999999999,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

4 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:27:26.009718 +0300 +0300",
        "id": "0c5ab051-d599-4caf-8a93-fc67aa6bd707",
        "name": "1",
        "price": 2,
        "sellerId": 19999999999999999,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
    }
]
5 Вызвать POST .../api/1/item с отрицательным sellerId 
С телом запроса:

{
        "name": "1",
        "price": 2,
        "sellerId": -19999999999999999,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

6 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:29:32.233181 +0300 +0300",
        "id": "cafd627a-0c5b-4e84-a256-e0b36af9e11d",
        "name": "1",
        "price": 2,
        "sellerId": -19999999999999999,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
    }
]
8 Вызвать POST .../api/1/item sellerId с буквами  (русский/англ/спецсимволы)
С телом запроса:

{
        "name": "1",
        "price": 2,
        "sellerId": @#$%^vbhhSDFВарпр,
        "statistics": {
            "contacts": 435345,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 400

9 Очистить данные после тестирования вызвав 2 раза и передав id из шагов 1,3 DELETE .../api/2/item/{id}
---------------------------------------------------------------------------------------------------------------
Тест-кейс 7: Успешное создание объявления (проверка параметра contacts)

1.Вызвать POST .../api/1/item с коротким contacts
С телом запроса:
{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 5,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

2 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:39:36.726896 +0300 +0300",
        "id": "c7d6571b-6c56-45c0-8939-a8ff5e291aff",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 5,
            "likes": 1,
            "viewCount": 1
        }
    }
]

3 Вызвать POST .../api/1/item с большим contacts
С телом запроса:
{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 546466666645654,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

4 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:40:49.575864 +0300 +0300",
        "id": "aa40f070-c5dc-4aaa-a1d0-adb32e5fca1e",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 546466666645654,
            "likes": 1,
            "viewCount": 1
        }
    }
]
5 Вызвать POST .../api/1/item с отрицательным contacts 
С телом запроса:

{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": -546466666645654,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

6 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:41:45.016795 +0300 +0300",
        "id": "71181332-c793-4144-8384-d93daefe90c0",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": -546466666645654,
            "likes": 1,
            "viewCount": 1
        }
    }
]
7 Вызвать POST .../api/1/item с пустой строкой 
С телом запроса:
{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": "",
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 400
8 Очистить данные после тестирования вызвав 2 раза и передав id из шагов 1,3 DELETE .../api/2/item/{id}
-------------------------------------------------------------------------------------------------------------------------------------
Тест-кейс 8: Успешное создание объявления (проверка параметра likes)

1.Вызвать POST .../api/1/item с коротким likes
С телом запроса:
{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

2 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:48:51.001441 +0300 +0300",
        "id": "ea4a4841-96e1-4b8f-b6a0-d3af17f189e1",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
    }
]

3 Вызвать POST .../api/1/item с большим likes

{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 155555555555555555,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

4 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:49:42.667515 +0300 +0300",
        "id": "ac77986e-4597-4807-bf85-cbace104fe07",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 155555555555555555,
            "viewCount": 1
        }
    }
]
5 Вызвать POST .../api/1/item с отрицательным likes
С телом запроса:

{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": -155555555555555555,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

6 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:50:50.739478 +0300 +0300",
        "id": "be082ac4-5a75-46b7-9646-fa79c7b6dfd6",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": -155555555555555555,
            "viewCount": 1
        }
    }
]
7 Вызвать POST .../api/1/item с пустой строкой 
С телом запроса:
{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": "",
            "viewCount": 1
        }
        }
Код 400
8 Очистить данные после тестирования вызвав 2 раза и передав id из шагов 1,3 DELETE .../api/2/item/{id}
------------------------------------------------------------------------------------------------------------
Тест-кейс 9: Успешное создание объявления (проверка параметра viewCount)

1.Вызвать POST .../api/1/item с коротким viewCount
С телом запроса:

{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

2 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:55:16.569637 +0300 +0300",
        "id": "7d1ad101-7ada-4ecd-b2bb-b2cbb4e2b9d9",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
    }
]

3 Вызвать POST .../api/1/item с большим viewCount

{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 111111111111111
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

4 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:56:14.576303 +0300 +0300",
        "id": "bb82b5ac-ee92-4288-b352-478279550f6c",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 111111111111111
        }
    }
]
5 Вызвать POST .../api/1/item с отрицательным viewCount
С телом запроса:


{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": -111111111111111
        }
        }
Проверить:
Код 200
Запомнить status из тела ответа

6 Проверить что обьявление создалось вызвав GET /api/1/item/{status из тела ответа выше}
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 21:57:19.119351 +0300 +0300",
        "id": "d29c3836-1359-4729-ab1e-805fd013c4ae",
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": -111111111111111
        }
    }
]
7 Вызвать POST .../api/1/item с пустой строкой 
С телом запроса:

{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": ""
        }
        }
Код 400
8 Очистить данные после тестирования вызвав 2 раза и передав id из шагов 1,3 DELETE .../api/2/item/{id}
----------------------------------------------------------------------------------------------------------------------------------------------
Тест-кейс 10: спешное получение списка объявлений
 
1 Вызвать POST 2 раза .../api/1/item 
С телом запроса:
{
        "name": "1",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
        }
---
{
        "name": "2",
        "price": 2,
        "sellerId": 9999,
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
        }
2 Проверить список при отсутствии объявлений GET /api/1/11/item
Проверить ответ:
Код 200
Тело ответа:
[]
3 Проверить объявлении в списке GET /api/1/item/9999
Проверить ответ:
[
    {
        "createdAt": "2025-12-28 22:15:48.792251 +0300 +0300",
        "id": "fd3548ba-392e-46a9-8c24-1d31aca1dfc1",
        "name": "2",
        "price": 2,
        "sellerId": 9999
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
    },
    {
        "createdAt": "2025-12-28 22:15:51.310302 +0300 +0300",
        "id": "e133285f-cfd6-40f7-b389-998b45679271",
        "name": "1",
        "price": 2,
        "sellerId": 9999
        "statistics": {
            "contacts": 1,
            "likes": 1,
            "viewCount": 1
        }
    }
]
4 Удалить созданные объекты через DELETE

--





