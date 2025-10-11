# Weather & Time App

A simple Spring Boot web application that shows the current time and live weather for a city of your choice.

## Features

- Displays current time (server time)
- Fetches live weather data using [OpenWeatherMap API](https://openweathermap.org/api)
- User can enter/select any city to view weather
- Built with Java, Spring Boot, Thymeleaf

## Getting Started

### Prerequisites

- Java 11+
- Maven
- [OpenWeatherMap API Key](https://openweathermap.org/api) (free signup)

### Installation

1. Clone the repository:
   ```bash
   git clone https://github.com/NinadPurkar/WeatherTimeApp.git
   cd WeatherTimeApp
   ```
2. Add your OpenWeatherMap API key in `WeatherService.java`:
   ```java
   private final String API_KEY = "YOUR_OPENWEATHERMAP_API_KEY";
   ```

3. Build and run the project:
   ```bash
   mvn spring-boot:run
   ```

4. Open your browser and go to [http://localhost:8080](http://localhost:8080)

## Usage

- Enter a city name and click "Get Weather" to view the weather and time.
- Example: Try `Mumbai`, `London`, `New York`, etc.

## Project Structure

- `src/main/java/.../HomeController.java` — Main web controller
- `src/main/java/.../WeatherService.java` — Weather API client
- `src/main/resources/templates/index.html` — Landing page (Thymeleaf template)

## Customization

- You can style `index.html` with your own CSS.
- To change the default city, update the `defaultValue` in the controller.

## License

MIT

## Author

[Ninad Purkar](https://github.com/NinadPurkar)