# Flaemy Portfolio — Full Stack Premium

Monorepo com **frontend Next.js (App Router)** e **backend Spring Boot**, integração com **Vercel Blob** para mídia, área administrativa em **`/creator`** (JWT), e páginas públicas para portfólio de desenvolvimento e galeria de artes.

## Arquitetura (visão geral)

| Camada | Tecnologia | Responsabilidade |
|--------|------------|------------------|
| Web | Next.js 16 + TypeScript + Tailwind CSS 4 | UI pública, SSR dinâmico, painel `/creator`, consumo REST |
| API | Spring Boot 3 + JPA + Spring Security | Autenticação JWT, CRUD, upload Blob, CORS |
| Dados (dev) | H2 em memória | Persistência local sem instalar Postgres |
| Dados (prod) | PostgreSQL (recomendado) | `DATABASE_URL` + `ddl-auto` conforme perfil |
| Mídia | Vercel Blob | Imagens via API `https://vercel.com/api/blob` + token |

Fluxo do admin: browser → login em `/creator` → JWT em `sessionStorage` → requests `Authorization: Bearer` → endpoints `/api/v1/admin/**`.

Fluxo de upload: multipart para `POST /api/v1/admin/media/upload` → backend envia bytes ao Vercel Blob → retorna URL pública → você cola a URL nos formulários ou usa direto após upload.

## Estrutura de pastas

```
flaemysport/
├── frontend/                 # Next.js App Router
│   ├── src/app/              # Rotas (home, about, portfolio, gallery, contact, blog, creator)
│   ├── src/components/       # Layout, UI, efeitos, creator
│   ├── src/features/         # Por domínio (portfolio, gallery, contact, creator)
│   └── src/lib/              # API clients, auth, utils, i18n placeholder
├── backend/                  # Spring Boot
│   └── src/main/java/com/flaemysport/portfolio/
│       ├── config/           # CORS, Security, seed
│       ├── controller/       # REST público + admin
│       ├── dto/              # Request/response
│       ├── entity/           # JPA
│       ├── exception/        # Handler global
│       ├── mapper/           # Entity → DTO
│       ├── repository/
│       ├── security/         # JWT + filtro
│       └── service/          # Regras + Vercel Blob
└── README.md
```

## Como rodar o backend

Requisitos: **JDK 21+** e **Maven**.

```bash
cd backend
mvn spring-boot:run
```

API em `http://localhost:8080`.

### Variáveis de ambiente (backend)

| Variável | Descrição |
|----------|-----------|
| `FRONTEND_URL` | Origem CORS (ex.: `http://localhost:3000`). Várias origens: `http://a:3000,http://b:3000` |
| `JWT_SECRET` | Segredo HS256 — mínimo 32 bytes (ex.: 64 caracteres hexadecimais) |
| `JWT_EXPIRATION_MS` | Validade do token (padrão 86400000) |
| `BLOB_READ_WRITE_TOKEN` | Token read-write do Blob na Vercel (upload) |
| `DATABASE_URL` / `DATABASE_USERNAME` / `DATABASE_PASSWORD` / `DATABASE_DRIVER` | Postgres em produção (opcional) |

Seed inicial cria usuário **`admin`** / **`changeme`** (troque em produção).

## Como rodar o frontend

```bash
cd frontend
cp .env.example .env.local
npm install
npm run dev
```

Abra `http://localhost:3000`.

### Variáveis de ambiente (frontend)

| Variável | Descrição |
|----------|-----------|
| `NEXT_PUBLIC_API_URL` | Base da API (ex.: `http://localhost:8080`) |
| `NEXT_PUBLIC_SITE_URL` | URL do site (metadata / OG) |

## Vercel Blob

1. No projeto Vercel: **Storage** → criar **Blob** store (público para URLs diretas no site).
2. Copie `BLOB_READ_WRITE_TOKEN` (ou use `vercel env pull` no frontend; o **backend Java** precisa do mesmo token na variável de ambiente ao deployar a API em cloud).
3. Configure `BLOB_READ_WRITE_TOKEN` no ambiente onde roda o Spring Boot.

Limite comum: **4,5 MB** por upload em Functions; para arquivos maiores use [client uploads](https://vercel.com/docs/vercel-blob/client-upload) no futuro.

## Área `/creator`

1. Acesse `http://localhost:3000/creator`.
2. Login: `admin` / `changeme` (após seed do backend).
3. Dashboard, projetos, artes e **Perfil & mídia** (avatar, banner, textos, skills, links).

O JWT fica em `sessionStorage` (adequado para MVP; para produção avalie **cookie HttpOnly** + ajustes no backend).

## Deploy

- **Frontend:** Vercel — defina `NEXT_PUBLIC_API_URL` apontando para a API hospedada.
- **Backend:** qualquer provedor Java (Railway, Render, Fly.io, Kubernetes) com Postgres e variáveis acima.

## Evolução sugerida

- **Blog:** rota `/blog` já existe como placeholder; adicionar entidade `Post` e CRUD admin.
- **i18n:** usar `next-intl` e substituir `src/lib/i18n/placeholder.ts`.
- **Segurança:** cookies HttpOnly + refresh token ou sessão servidor.
- **Testes:** `@SpringBootTest` nos serviços críticos; Playwright no fluxo `/creator`.

## Licença

Uso pessoal do portfólio — ajuste conforme sua necessidade.
