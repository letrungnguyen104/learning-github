
# Git & GitHub Team Workflow
## Playground — Spring Boot `practice-api`

> **Mục tiêu:** Thực hành quy trình làm việc Git/GitHub theo team trên project Spring Boot `practice-api` (`com.git.practiceapi`).
>
> **Project path:** `D:\LEARNING\Github\practice-api`
>
> **Quy ước:** Ưu tiên sử dụng `git switch` khi thao tác với branch.

---

# 1. INITIAL SETUP & BRANCH MANAGEMENT

## 1.1. Kiểm tra cấu hình Git

```bash
# Cấu hình danh tính
git config --global user.name "Ten Cua Ban"
git config --global user.email "email@example.com"

# Kiểm tra remote repository
git remote -v

# Kiểm tra trạng thái working tree
git status
```

## 1.2. Chuyển nhánh và tạo branch mới

```bash
# Chuyển về main
git switch main

# Cập nhật code mới nhất từ GitHub
git pull origin main

# Tạo branch feature mới
git switch -c feature/hello-endpoint
```

**Giải thích:**

- `git switch main`: Chuyển sang branch main.
- `git pull origin main`: Lấy và tích hợp code mới nhất từ remote.
- `git switch -c`: Tạo branch mới và chuyển sang branch đó ngay lập tức.

## 1.3. Stage, Commit và Push

```bash
# Đưa thay đổi vào staging area
git add .

# Commit thay đổi
git commit -m "feat(greeting): add hello endpoint"

# Push branch lên GitHub
git push -u origin feature/hello-endpoint
```

### Quy ước Commit Message

| Prefix | Ý nghĩa |
|---|---|
| `feat:` | Thêm chức năng mới |
| `fix:` | Sửa lỗi |
| `refactor:` | Tái cấu trúc code |
| `chore:` | Công việc bảo trì |
| `docs:` | Cập nhật tài liệu |

---

# 2. MERGE & PULL REQUEST

## 2.1. Quy trình làm việc nhóm

**Nguyên tắc:**

- Branch chính (`main`, `dev`) thường được bảo vệ.
- Developer tạo branch riêng để phát triển tính năng.
- Sau khi hoàn thành, tạo Pull Request (PR).
- Đồng đội review code trước khi merge.
- CI/CD có thể tự động chạy test và kiểm tra chất lượng code.

**Luồng làm việc:**

```text
Developer
    |
    v
feature/hello-endpoint
    |
    | Push
    v
GitHub Repository
    |
    | Create Pull Request
    v
Code Review + CI
    |
    | Approve & Merge
    v
main / dev
```

## 2.2. Cập nhật code khi PR đang mở

Nếu cần sửa code trong lúc PR vẫn đang mở:

```bash
# Tiếp tục làm việc trên branch đang tạo PR
git switch feature/hello-endpoint

# Chỉnh sửa code
# ...

# Commit thay đổi
git add .
git commit -m "fix(greeting): improve response"

# Push lại branch cũ
git push origin feature/hello-endpoint
```

**Lưu ý:** PR trên GitHub sẽ tự động cập nhật khi có commit mới được push lên đúng branch nguồn.

## 2.3. Merge với --no-ff

Sử dụng `--no-ff` để tạo riêng một Merge Commit, giúp giữ lại ranh giới giữa các nhánh feature trong lịch sử Git.

```bash
# Chuyển về main
git switch main

# Cập nhật code mới nhất
git pull origin main

# Merge feature branch
git merge --no-ff feature/hello-endpoint \
    -m "Merge branch 'feature/hello-endpoint'"

# Push main lên GitHub
git push origin main
```

**So sánh:**

- `git merge`: Có thể Fast-forward nếu lịch sử cho phép.
- `git merge --no-ff`: Luôn tạo Merge Commit khi merge thành công.

---

# 3. BRANCH CLEANUP

## 3.1. Khi nào cần xóa branch?

Sau khi branch đã được merge thành công vào branch đích (`main` hoặc `dev`), có thể xóa branch feature để giữ repository gọn gàng.

Không cần merge ngược từ branch đích sang branch feature đã hoàn thành chỉ để đồng bộ commit.

## 3.2. Xóa branch local và remote

```bash
# Chuyển về main
git switch main

# Cập nhật code mới nhất
git pull origin main

# Xóa branch local (an toàn)
git branch -d feature/hello-endpoint

# Xóa branch trên GitHub
git push origin --delete feature/hello-endpoint

# Kiểm tra danh sách branch
git branch -a
```

### Phân biệt `-d` và `-D`

| Lệnh | Ý nghĩa |
|---|---|
| `git branch -d` | Xóa an toàn, từ chối nếu branch chưa được merge |
| `git branch -D` | Xóa cưỡng bức, kể cả khi branch chưa được merge |

> **Khuyến nghị:** Ưu tiên `-d`. Chỉ sử dụng `-D` khi thực sự muốn loại bỏ branch chưa merge.

---

# 4. PLAYGROUND: MERGE CONFLICT

## 4.1. Mục tiêu thực hành

Tạo tình huống Merge Conflict có chủ đích trên file:

```text
src/main/java/com/git/practiceapi/controller/GreetingController.java
```

Tại phương thức:

```java
public String hello()
```

**Kịch bản:**

```text
                 main
                   |
          -------------------
          |                 |
          v                 v
    feature/greeting-v2   (merge vào main)
          |
          v
    return "Hello v2..."

                   main
                    |
                    v
          hotfix/greeting-message
                    |
                    v
            return "Hotfix..."

                    |
                    v
             Merge origin/main
                    |
                    v
              CONFLICT!
```

## 4.2. Bước 1 — Tạo branch A và merge vào main

Tạo branch:

```bash
git switch main
git pull origin main

git switch -c feature/greeting-v2
```

Sửa phương thức `hello()`:

```java
return "Hello v2 - Team Git Practice";
```

Commit và push:

```bash
git add src/main/java/com/git/practiceapi/controller/GreetingController.java

git commit -m "feat(greeting): update hello message to v2"

git push -u origin feature/greeting-v2
```

Merge vào main:

```bash
git switch main

git merge --no-ff feature/greeting-v2 \
    -m "Merge branch 'feature/greeting-v2'"

git push origin main
```

**Kết quả:** `main` đã có phiên bản greeting v2.

## 4.3. Bước 2 — Tạo branch B và sửa cùng dòng code

Tạo branch hotfix từ main:

```bash
git switch main

git switch -c hotfix/greeting-message
```

Sửa cùng phương thức `hello()`:

```java
return "Hotfix hello message";
```

Commit thay đổi:

```bash
git add src/main/java/com/git/practiceapi/controller/GreetingController.java

git commit -m "fix(greeting): update hello message for hotfix"
```

**Lưu ý:** Branch B được tạo từ `main` sau khi branch A đã merge.

## 4.4. Bước 3 — Kích hoạt Merge Conflict

Trong khi đang đứng trên branch B:

```bash
git switch hotfix/greeting-message

# Lấy thông tin mới nhất từ remote
git fetch origin

# Merge main vào branch hiện tại
git merge origin/main
```

Git sẽ phát hiện hai branch cùng chỉnh sửa một dòng code và không thể tự quyết định phiên bản nào được giữ lại.

Kết quả conflict trong `GreetingController.java`:

```text
<<<<<<< HEAD
        return "Hotfix hello message";
=======
        return "Hello v2 - Team Git Practice";
>>>>>>> origin/main
```

**Ý nghĩa các marker:**

| Marker | Ý nghĩa |
|---|---|
| `<<<<<<< HEAD` | Nội dung hiện tại của branch đang đứng |
| `=======` | Phân cách hai phiên bản |
| `>>>>>>> origin/main` | Nội dung từ branch được merge vào |

## 4.5. Bước 4 — Giải quyết Conflict

**Thao tác:**

1. Mở `GreetingController.java`.
2. Chọn nội dung đúng theo yêu cầu nghiệp vụ.
3. Xóa toàn bộ marker conflict.
4. Lưu file.
5. Kiểm tra code sau khi sửa.

Ví dụ chọn phiên bản hotfix:

```java
return "Hotfix hello message";
```

### Kiểm tra biên dịch

```powershell
.\mvnw.cmd test-compile
```

### Hoàn tất Merge Commit

```bash
git add src/main/java/com/git/practiceapi/controller/GreetingController.java

git commit -m "fix: resolve merge conflict in GreetingController"
```

Push branch:

```bash
git push -u origin hotfix/greeting-message
```

### Tạo Pull Request

Trên GitHub:

```text
hotfix/greeting-message  --->  main
```

Sau khi PR được review và merge thành công:

```bash
# Chuyển về main
git switch main

# Cập nhật code
git pull origin main

# Xóa branch local
git branch -d hotfix/greeting-message

# Xóa branch remote nếu chưa xóa trên GitHub
git push origin --delete hotfix/greeting-message
```

---

# 5. BRANCHING STRATEGY: DEV & MAIN

## 5.1. Mô hình branch

Sử dụng `dev` làm branch tích hợp và kiểm thử trước khi phát hành lên production.

```text
                  main
                   ^
                   |
              PR / Release
                   |
                   |
                   dev
              ^    ^    ^
              |    |    |
          feature feature bugfix
```

### Luồng làm việc chuẩn

```text
feature/xxx
     |
     | Pull Request
     v
    dev
     |
     | Integration Test
     |
     | Pull Request / Release
     v
    main
```

## 5.2. Sau khi merge dev vào main

Ví dụ:

```text
main: A --- B --- C --- M
                       /
dev:  A --- B --- C ---
```

Trong đó:

- `M` là Merge Commit khi merge `dev` vào `main`.
- `main` có thể đi trước `dev` một commit.
- Đây là trạng thái bình thường.
- Không cần merge ngược chỉ để hai branch có cùng commit hash.

## 5.3. Trường hợp Hotfix trên main

Nếu có lỗi nghiêm trọng trên production, có thể tạo hotfix từ `main`.

Sau khi sửa lỗi và merge hotfix vào `main`, cần đưa thay đổi đó sang `dev`.

```bash
# Chuyển sang dev
git switch dev

# Cập nhật dev
git pull origin dev

# Merge thay đổi từ main vào dev
git merge origin/main

# Push dev
git push origin dev
```

**Mục đích:** Đảm bảo `dev` cũng chứa bản sửa lỗi đã được phát hành trên `main`, tránh lỗi xuất hiện trở lại ở lần release tiếp theo.

---

# 6. USEFUL GIT COMMANDS

## 6.1. Git Stash — Lưu tạm thay đổi

Khi đang làm việc trên một branch nhưng cần chuyển sang branch khác:

```bash
# Lưu thay đổi hiện tại
git stash

# Chuyển branch
git switch <branch-khac>

# Quay lại branch cũ
git switch <branch-cu>

# Khôi phục thay đổi
git stash pop
```

## 6.2. Git Revert — Hoàn tác commit

Sử dụng khi muốn hoàn tác một commit đã được push lên branch chung:

```bash
git revert <commit-hash>
```

**Lưu ý:** `git revert` tạo một commit mới để đảo ngược thay đổi, không xóa commit cũ khỏi lịch sử.

## 6.3. Git Log — Xem lịch sử commit

```bash
git log --oneline --graph --decorate --all
```

Giải thích:

- `--oneline`: Hiển thị mỗi commit trên một dòng.
- `--graph`: Hiển thị sơ đồ phân nhánh.
- `--decorate`: Hiển thị tên branch và tag.
- `--all`: Hiển thị lịch sử của tất cả branch.

---

# 7. QUICK REFERENCE

| Nhu cầu | Lệnh |
|---|---|
| Chuyển branch | `git switch <branch>` |
| Tạo branch mới | `git switch -c <branch>` |
| Cập nhật branch | `git pull origin <branch>` |
| Lấy thông tin remote | `git fetch origin` |
| Stage tất cả | `git add .` |
| Commit | `git commit -m "message"` |
| Push branch lần đầu | `git push -u origin <branch>` |
| Push branch | `git push` |
| Merge thông thường | `git merge <branch>` |
| Merge tạo commit riêng | `git merge --no-ff <branch>` |
| Xóa branch local | `git branch -d <branch>` |
| Xóa branch remote | `git push origin --delete <branch>` |
| Liệt kê branch | `git branch -a` |
| Xem lịch sử | `git log --oneline --graph --decorate --all` |
| Lưu tạm thay đổi | `git stash` |
| Khôi phục stash | `git stash pop` |
| Hoàn tác commit | `git revert <commit-hash>` |

---

# 8. BEST PRACTICES

1. Luôn cập nhật branch đích trước khi tạo branch mới.
2. Mỗi feature hoặc bugfix nên có branch riêng.
3. Không push trực tiếp lên `main` nếu repository sử dụng Pull Request.
4. Commit message phải ngắn gọn, mô tả đúng mục đích thay đổi.
5. Tạo PR để đồng đội review trước khi merge.
6. Kiểm tra build và test trước khi hoàn tất PR.
7. Xử lý Merge Conflict cẩn thận, không chọn code một cách máy móc.
8. Xóa branch đã merge để giữ repository sạch sẽ.
9. Sử dụng `git revert` thay vì viết lại lịch sử của branch chung.
10. Đồng bộ hotfix từ `main` sang `dev` sau khi phát hành.

---

**END OF PLAYGROUND**

Project: `practice-api`  
Package: `com.git.practiceapi`  
Environment: Windows + PowerShell + Spring Boot + Maven Wrapper  
Preferred branch command: `git switch`
