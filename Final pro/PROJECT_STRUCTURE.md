# Project Structure and Packaging

## Where the Code Lives

The **project source** is in the **parent directory** of this "Final pro" folder:

- **Backend:** `../src/main/java/`, `../src/main/resources/`, `../pom.xml`
- **Frontend:** `../frontend/`
- **Maven wrapper:** `../mvnw`, `../mvnw.cmd`, `../.mvn/`

This folder ("Final pro") contains **only documentation**. The runnable project is one level up.

---

## Unwanted Folders & Files (Exclude When Packaging)

When you zip or deliver the project, **exclude** the following so the package stays clean and small:

| Exclude | Reason |
|---------|--------|
| **target/** | Maven build output; can be regenerated with `mvn compile` or `mvn package` |
| **.idea/** | IntelliJ IDEA project settings; user-specific |
| **.git/** | Version control history (optional to exclude) |
| **.mvn/wrapper/maven-wrapper.jar** | Binary; can be re-downloaded by Maven |
| **node_modules/** | If present under `frontend/`; run `npm install` to regenerate |

**Keep:** `src/`, `frontend/` (except node_modules if present), `pom.xml`, `mvnw`, `mvnw.cmd`, `.mvn/maven-wrapper.properties`, `.gitignore`, and this **Final pro** folder.

---

## Recommended Deliverable Layout

```
SLM1.1/                    (or your project root name)
├── Final pro/             ← All documentation (this folder)
│   ├── README.md
│   ├── DOCUMENTATION.md
│   ├── SETUP_AND_RUN.md
│   ├── API_REFERENCE.md
│   ├── CONCEPTS_REFERENCE.md
│   └── PROJECT_STRUCTURE.md
├── src/
├── frontend/
├── pom.xml
├── mvnw
├── mvnw.cmd
├── .mvn/
└── .gitignore
```

Do **not** include `target/` or `.idea/` in the zip.

---

## Removing unwanted folders manually

Before packaging, you can delete build and IDE folders:

- **Windows (CMD):** `rmdir /S /Q target` and `rmdir /S /Q .idea`
- **PowerShell:** `Remove-Item -Recurse -Force target, .idea` (if they exist)
- **IDE:** Close the project, delete the `target` and `.idea` folders from the project root, then reopen.
