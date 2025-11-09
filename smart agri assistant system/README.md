# Smart Agri Assistant System

A comprehensive web-based farming assistant system built with Spring Boot and Thymeleaf.

## Features

- **Data Collection**: Manual sensor data entry and weather API integration
- **Data Analysis**: Crop growth predictions and irrigation recommendations
- **User Interface**: Responsive web dashboard with Bootstrap
- **Reporting**: Excel and CSV export functionality
- **User Management**: Role-based access control (Admin, Operator, Viewer)
- **REST APIs**: External integration endpoints

## Tech Stack

- **Backend**: Spring Boot 3.2.0, Java 17
- **Frontend**: Thymeleaf, Bootstrap 5, JavaScript
- **Database**: MySQL 8.0
- **Security**: Spring Security with role-based access
- **Build Tool**: Maven

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher
- Tomorrow.io API key (free)

## Setup Instructions

### 1. Database Setup

1. Install MySQL and create a database:
```sql
CREATE DATABASE smart_agri_db;
```

2. Update database credentials in `src/main/resources/application.properties`:
```properties
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
```

### 2. Weather API Configuration

1. Sign up for a free API key at [Tomorrow.io](https://www.tomorrow.io/weather-api/)
2. Update the API key in `application.properties`:
```properties
weather.api.key=YOUR_TOMORROW_IO_API_KEY
```

### 3. Build and Run

1. Clone the repository
2. Navigate to the project directory
3. Build the project:
```bash
mvn clean install
```

4. Run the application:
```bash
mvn spring-boot:run
```

5. Access the application at `http://localhost:8080`

## Default Users

The system creates default users on first startup:

- **Admin**: username=`admin`, password=`admin123`
- **Operator**: username=`operator`, password=`operator123`
- **Viewer**: username=`viewer`, password=`viewer123`

## API Endpoints

### Sensor Data
- `GET /api/sensor-data` - Get all sensor data
- `POST /api/sensor-data` - Add new sensor reading

### Weather Data
- `GET /api/weather-data` - Get current weather data
- `POST /api/weather/fetch/{city}` - Fetch weather for city

### Reports
- `GET /reports/excel?days=7` - Download Excel report
- `GET /reports/csv?days=7` - Download CSV report

## Project Structure

```
src/
├── main/
│   ├── java/com/farming/assistant/
│   │   ├── config/          # Configuration classes
│   │   ├── controller/      # Web and REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── entity/         # JPA entities
│   │   ├── repository/     # Data repositories
│   │   ├── service/        # Business logic
│   │   └── util/           # Utility classes
│   └── resources/
│       ├── static/         # CSS, JS, images
│       ├── templates/      # Thymeleaf templates
│       └── application.properties
```

## Usage

1. **Login** with default credentials
2. **Add Sensor Data** manually through the web interface
3. **Fetch Weather Data** by entering city names
4. **View Dashboard** for real-time data and recommendations
5. **Generate Reports** in Excel or CSV format
6. **Use REST APIs** for external integration

## Security

- Spring Security with form-based authentication
- Role-based access control
- Password encryption with BCrypt
- Audit logging for user activities

## Future Enhancements

- PDF report generation
- Email notifications
- Advanced AI/ML integration
- IoT sensor integration
- Mobile application
- Real-time data visualization

## License

This project is licensed under the MIT License.