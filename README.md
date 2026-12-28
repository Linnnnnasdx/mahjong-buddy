# 找牌咖（線下揪團打牌平台）

一個讓使用者可以開團、申請加入牌局並接收即時通知的線下揪團網站。

## 專案架構

```text
.
├── backend/    # Spring Boot 3.4.4 (Java 17) 後端 API
├── frontend/   # Angular 前端（請自本機 BIGLAB_ANGULAR.zip 解壓並排除 node_modules 後放入）
└── .gitignore
```

## 後端技術棧（已納入）

- **語言與框架**：Java 17、Spring Boot 3.4.4
- **安全性**：Spring Security、OAuth2 Resource Server、JWT（HS256，`jjwt` 0.11.5）
- **資料層**：Spring Data JPA、H2 記憶體資料庫（預設開啟 `/h2-console`）
- **其他**：Lombok、Spring Validation、Spring Boot DevTools

## 啟動方式（後端）

1. 設定環境變數 `JWT_SECRET`（需為 Base64 編碼、長度至少 256 bits 的 HS256 金鑰，可參考 `backend/.env.example`）：

   ```bash
   # Linux / macOS
   export JWT_SECRET=$(openssl rand -base64 32)

   # Windows PowerShell
   $env:JWT_SECRET = [Convert]::ToBase64String((1..32 | ForEach-Object { Get-Random -Minimum 0 -Maximum 256 }))
   ```

2. 啟動 Spring Boot 伺服器（預設執行於 `http://localhost:8080`）：

   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```

## 加入前端與推送至 GitHub

1. 從 Google 雲端硬碟下載 `BIGLAB_ANGULAR.zip`，解壓縮至本專案根目錄的 `frontend/` 資料夾，並移除 `node_modules/`、`dist/`、`.angular/`。
2. 初始化 Git 並推送到你的 GitHub 儲存庫：

   ```bash
   git init -b main
   git add .
   git commit -m "Initial commit"
   git remote add origin https://github.com/<你的帳號>/<你的儲存庫名稱>.git
   git push -u origin main
   ```

## 公開前檢查提醒

- 已排除內部簡報檔 `林鈺翔_找牌咖 - 揪團平台.pptx`。
- 已移除 Eclipse 工作區暫存（`.metadata/`、`.settings/`、`.classpath`、`.project`）與編譯產物（`target/`）。
- 已將 `backend/src/main/resources/application.yml` 中的 `jwt.secret` 改為環境變數 `${JWT_SECRET}`。
- **請留意**：後端原始碼的 Java package 與 Maven `groupId` 仍保留 `com.ctbcbank.BIGLAB`，公開前建議確認是否需要重新命名（refactor）。
