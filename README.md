# Weather API with Redis Caching

Spring Boot REST API that fetches weather data from the **Visual Crossing API** and uses **Redis** to cache the results.

## Architecture
<img width="1435" height="719" alt="image" src="https://github.com/user-attachments/assets/9e96746f-af3a-43e9-80d7-04d99465c04b" />

## Configuration
Create a .env file from the .env.example given and add your own properties to the following 

`
WEATHER_API_KEY=
`
`
REDIS_HOST=
`
`
REDIS_PORT=
`
`
REDIS_PASSWORD=
`

## How to use the API using Postman
Hit the endpoint
`
"http://localhost:8080/weather?city=London,UK"
`
Please note: Visual Crossing API uses Town,Country so make sure to include both.


## Findings

Without Redis : queries for getting weather averaged 500ms - 1000ms.

With Redis implemented : queries for getting weather for frequent searches averaged around 20ms.

Key Note : Using Redis for frequently accessed data can reduce overall latency by 25x - 50x showing its strong capabilities.

# Examples
Search is not cached:
<img width="957" height="883" alt="slow_redis" src="https://github.com/user-attachments/assets/45a289dc-0c0f-4ea6-bb72-bc14cd29229e" />

Search is cached:
<img width="958" height="884" alt="fast_redis" src="https://github.com/user-attachments/assets/c45eb482-a3da-442a-962d-a6ea44aa65a3" />





