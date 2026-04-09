# Database Testing Web Application

A Java EE web application designed for managing student records. This project demonstrates basic CRUD (Create, Read, Update, Delete) operations on a database through a user-friendly web interface. It serves as an educational tool or prototype for database testing and web application development.

## Key Features

- **Add New Students**: Submit student details including ID, name, surname, and gender.
- **View Students**: Display a list of all registered students.
- **Edit Student Details**: Update information for existing students.
- **Remove Students**: Delete student records from the database.
- **Database Integration**: Uses JPA (Java Persistence API) with EclipseLink for ORM.
- **Web Interface**: Simple HTML forms and JSP pages for user interaction.

## Installation and Setup

### Prerequisites
- Java 8 or higher
- Apache NetBeans IDE (recommended for ease of setup)
- GlassFish Server 4.1 or compatible Java EE application server
- A relational database (e.g., Derby, MySQL) configured as the default JTA datasource

### Steps
1. **Clone the Repository**:
   ```
   git clone https://github.com/TERRENCEKGETEDI/javaDatabaseTesting.git
   cd javaDatabaseTesting
   ```

2. **Open in NetBeans**:
   - Launch NetBeans IDE.
   - Select "File" > "Open Project" and navigate to the cloned directory.
   - Open the project.

3. **Configure Database**:
   - Ensure GlassFish Server is running.
   - The application uses the default JTA datasource (`jdbc/__default`).
   - For production, configure your database connection in GlassFish Admin Console.

4. **Build and Deploy**:
   - In NetBeans, right-click the project and select "Clean and Build".
   - Right-click again and select "Deploy".
   - Alternatively, build the WAR file and deploy manually to GlassFish.

5. **Access the Application**:
   - Open a web browser and navigate to `http://localhost:8080/DatabaseTestingWebApplication/`.

## Usage

1. **Home Page**: Start at `index.html` with links to various operations.
2. **Add Student**: Click "add new student" link, fill the form, submit.
3. **View Students**: Click "view students" to list all.
4. **Edit Student**: Click "Edit student details", enter ID, then modify.
5. **Remove Student**: Click "remove a student", enter ID to delete.

### Example Workflow
- Add a student: Enter ID "001", Name "John", Surname "Doe", Gender "Male".
- View: See the student in the list.
- Edit: Change name to "Jane".
- Remove: Delete by ID.

## Project Structure

- `src/java/`: Java source files
  - `za.ac.tut.entity/`: JPA entities (e.g., StudentEntity)
  - `za.ac.tut.web/`: Servlets for handling requests
  - `za.ac.tut.web.bl/`: Business logic facades (EJBs)
- `web/`: Web resources (HTML, JSP, web.xml)
- `src/conf/`: Configuration files (persistence.xml)
- `nbproject/`: NetBeans project files
- `build/`: Compiled classes and generated files

## API Documentation

This is a web application without a public API. Servlets handle HTTP requests:

- `AddNewStudent`: POST /AddNewStudent
- `ViewStudentsServlet`: GET /ViewStudentsServlet
- `EditDetailsServlet`: POST /EditDetailsServlet
- `RemoveStudentServlet`: POST /RemoveStudentServlet
- `FindStudentServlet`: POST /FindStudentServlet

## Dependencies

- Java EE 8 (Servlet API, EJB, JPA)
- EclipseLink (JPA provider)
- GlassFish Server runtime

## Contributing

1. Fork the repository.
2. Create a feature branch: `git checkout -b feature-name`.
3. Make changes and commit: `git commit -m 'Add feature'`.
4. Push to the branch: `git push origin feature-name`.
5. Submit a pull request.

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Authors

- Terrence Kgetedi - Developed as part of a software development course at TUT (Tshwane University of Technology).

## Acknowledgments

- Built using NetBeans IDE and GlassFish Server.
- Inspired by standard Java EE patterns for enterprise applications.