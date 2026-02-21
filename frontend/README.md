# Library Management – Frontend (AngularJS)

This folder contains the AngularJS frontend in a **separate folder** from the Spring Boot backend.

## Run the frontend

### Option 1: Run standalone (different port)

1. Install dependencies (optional, for `npm start`):
   ```bash
   npm install
   ```
2. Start the backend first: run the Spring Boot app (port 8084).
3. Serve this folder on port 3000:
   ```bash
   npm start
   ```
   or without installing:
   ```bash
   npx serve -l 3000
   ```
4. Open **http://localhost:3000** in the browser.

The app will call the API at `http://localhost:8084`. If your backend runs on another port, edit `js/app.js` and set `API_BASE` to your backend URL (e.g. `http://localhost:8084`).

### Option 2: Serve from Spring Boot (same origin)

Copy the contents of this `frontend` folder into the backend’s static folder:

- Copy `frontend/index.html`, `frontend/js/*`, `frontend/views/*` into `src/main/resources/static/` (overwrite as needed).

Then in `static/js/app.js` set:

```js
var API_BASE = '';
```

Run the Spring Boot app and open **http://localhost:8084/**.

## Pages

- **Home** – two-way binding demo
- **Books** – list and add books
- **Students** – list, add, and delete students (with details: name, email, student ID, department)

## CORS

The backend is configured to allow requests from `http://localhost:3000` and `http://localhost:4200`. If you use another port, add it in `WebConfig.java` (allowedOrigins).
