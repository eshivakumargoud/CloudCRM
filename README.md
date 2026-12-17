# CloudCRM
A portfolio-scale multi-tenant CRM prototype for managing contacts and lead stages. React → Nginx → Spring Boot → PostgreSQL, with Redis caching a tenant-specific contact count.

## Run locally
Install Docker Desktop with Compose, open a terminal in this folder and run `docker compose up --build`. Open http://localhost:3000. Stop with `docker compose down`; add `-v` only to erase the database.

| Demo user | Password | Role |
|---|---|---|
| alpha-admin | AlphaDemo123! | Write/read |
| alpha-viewer | ViewerDemo123! | Read only |
| beta-admin | BetaDemo123! | Write/read, separate tenant |

Create a contact as alpha-admin, edit its stage, then sign in as beta-admin to verify isolation. Sign in as alpha-viewer to verify read-only access.

## API
All routes use HTTP Basic authentication. GET/POST `/api/contacts`, PUT/DELETE `/api/contacts/{id}`, GET `/api/contacts/summary`. POST and PUT accept name, email, company and stage (LEAD, QUALIFIED, CUSTOMER, LOST). Tenant is derived from authenticated demo identity, never from request data. Repository lookups are tenant scoped. Redis summary cache expires after 30 seconds and is invalidated on writes.

## Tests
With Java 21 and Maven installed: `cd backend` then `mvn test`. Tests cover tenant extraction, cross-tenant lookup rejection and tenant assignment. Frontend: `cd frontend`, `npm install`, `npm run build`. GitHub Actions runs both checks on pushes and pull requests. These commands were not executed in the generation environment; run them before claiming successful builds.

## Scope and limitations
Local demo only: fixed demo users, HTTP Basic over localhost, no registration, no TLS, no audit trail, no database migrations, no pagination, no production resilience guarantees. Redis availability is required for cached summary and write invalidation; concurrent cache reads/writes may briefly return stale counts. Production deployment requires secure identity management, HTTPS, secrets management, database migrations, integration/security/load testing and stronger tenant isolation controls. This is an independent learning project, not affiliated with Salesforce.

## Publish to GitHub
Create an empty repository named CloudCRM. In this folder run `git init`, `git add .`, `git commit -m "Initial CloudCRM prototype"`, `git branch -M main`, `git remote add origin https://github.com/YOUR_USERNAME/CloudCRM.git`, then `git push -u origin main`. Replace YOUR_USERNAME. Review and test the code before publishing.
