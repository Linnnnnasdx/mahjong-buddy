# mahjong-buddy（找牌咖）

一個線下揪團打麻將的網站，讓每位使用者都能開團建立牌桌、篩選與申請加入牌局，並透過通知中心掌握審核與牌桌狀態。

## 專案架構

```text
mahjong-buddy/
├── backend/    # Spring Boot 3.4.4 (Java 17) 後端 API（package: com.mahjongbuddy）
├── frontend/   # Angular 17 前端應用程式
└── .gitignore
```

## 技術棧

- **後端**：Java 17、Spring Boot 3.4.4、Spring Security、OAuth2 Resource Server、JWT（HS256，`jjwt` 0.11.5）、Spring Data JPA、H2 記憶體資料庫、Lombok、Spring Validation
- **前端**：Angular 17（`@angular/core ^17.3.0`）、TypeScript、RxJS、Bootstrap 5

## 本機啟動方式

### 1. 啟動後端（預設 `http://localhost:8080`）

請先設定 `JWT_SECRET` 環境變數（需為 Base64 編碼、長度至少 256 bits 的金鑰，可參考 `backend/.env.example`）：

```bash
# Linux / macOS
export JWT_SECRET=$(openssl rand -base64 32)

# Windows PowerShell
$env:JWT_SECRET = [Convert]::ToBase64String((1..32 | ForEach-Object { Get-Random -Minimum 0 -Maximum 256 }))

cd backend
./mvnw spring-boot:run
```

> 預設啟用 H2 Console，啟動後可於 `http://localhost:8080/h2-console` 檢視記憶體資料庫（JDBC URL：`jdbc:h2:mem:mahjongbuddy`）。

### 2. 啟動前端（預設 `http://localhost:4200`）

```bash
cd frontend
npm install
npm start
```

## 建置與測試

### 後端測試

```bash
cd backend
./mvnw test
```

### 前端建置

```bash
cd frontend
npm ci
npm run build
```
