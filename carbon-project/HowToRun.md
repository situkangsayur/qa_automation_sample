I have successfully created the CRUD Carbon project with a Spring Boot backend, a Next.js frontend, and two QA automation projects (one for the backend using Cucumber, Mocha, and Chai.js, and one for the frontend using Cucumber and Playwright).

Here's a summary of the created structure and how to run/test the application:

**Project Structure:**
- `carbon-project/`
  - `backend/` (Spring Boot application)
    - `pom.xml`
    - `src/main/java/com/carbon/carbonbackend/CarbonBackendApplication.java`
    - `src/main/java/com/carbon/carbonbackend/model/Register.java`
    - `src/main/java/com/carbon/carbonbackend/repository/RegisterRepository.java`
    - `src/main/java/com/carbon/carbonbackend/controller/RegisterController.java`
    - `src/main/resources/application.properties`
    - `Dockerfile`
  - `frontend/` (Next.js application)
    - `package.json`
    - `src/app/api/register/route.ts`
    - `src/app/page.tsx`
    - `.env.local`
    - ... (other Next.js files)
  - `qa-backend/` (Backend QA automation)
    - `package.json`
    - `cucumber.js`
    - `tsconfig.json`
    - `features/register.feature`
    - `features/step_definitions/registerSteps.ts`
  - `qa-frontend/` (Frontend QA automation)
    - `package.json`
    - `cucumber.js`
    - `tsconfig.json`
    - `features/register-form.feature`
    - `features/step_definitions/registerFormSteps.ts`
  - `docker-compose.yml`

**To Run the Application (using Docker Compose):**
1. Navigate to the `carbon-project` directory:
   ```bash
   cd carbon-project
   ```
2. Build and run the services:
   ```bash
   docker compose up --build
   ```
   The backend will be accessible at `http://localhost:8080` and the frontend at `http://localhost:3000`.

**To Run Backend API Tests:**
1. Ensure the backend service is running (e.g., via `docker compose up`).
2. Navigate to the `qa-backend` directory:
   ```bash
   cd carbon-project/qa-backend
   ```
3. Run the tests:
   ```bash
   pnpm test
   ```
4. To generate and open the Allure report:
   ```bash
   pnpm test:allure
   pnpm allure:report
   pnpm allure:open
   ```

**To Run Frontend E2E Tests:**
1. Ensure both backend and frontend services are running (e.g., via `docker compose up`).
2. Navigate to the `qa-frontend` directory:
   ```bash
   cd carbon-project/qa-frontend
   ```
3. Run the tests:
   ```bash
   pnpm test
   ```
4. To generate and open the Allure report:
   ```bash
   pnpm test:allure
   pnpm allure:report
   pnpm allure:open
   ```
