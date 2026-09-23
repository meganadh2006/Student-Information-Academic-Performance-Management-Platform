# Northstar School Management UI

A React + Vite frontend for the School Management System. The UI communicates only with the Spring Cloud API Gateway.

## Installation

```bash
cd frontend/school-management-ui
npm install
npm run dev
```

Open `http://localhost:5173`.

## Backend API

The Axios client uses `http://localhost:8080` as its base URL. It never calls ports 8081-8084 directly. Start Eureka and the backend services before using the application.

## Features

- JWT login and staff registration
- Protected routes with automatic redirect to `/login`
- Axios request interceptor for `Authorization: Bearer <token>`
- Dashboard statistics
- Student create, read, update, delete, and profile view
- Attendance create, read, update, delete, and student filtering
- Result create, read, update, delete, student filtering, and grade display
- Responsive sidebar, tables, forms, loading states, and API error messages

## Structure

- `src/components`: navigation, route protection, forms, tables, and app shell
- `src/pages`: route-level screens
- `src/services`: gateway API and domain service modules
- `src/context`: persisted authentication state

## Login

Register a staff account at `/register`, then sign in at `/login`. The JWT is stored in `localStorage` under `school_token`. A `401 Unauthorized` response clears the token and redirects to login.

## Testing

Run a production compile check:

```bash
npm run build
```

For end-to-end testing, start the backend gateway on port 8080, register a user, then exercise the dashboard and CRUD pages through the browser. Backend CORS must allow the Vite origin (`http://localhost:5173`).
