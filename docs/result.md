# Tài liệu tổng hợp: Git và quy trình làm việc nhóm

## 1. Mục tiêu

Tài liệu này giải thích các khái niệm và quy trình Git trong `require.md`, dùng ví dụ từ repository Spring Boot `practice-api`. Mục đích là giúp bạn hiểu vì sao và khi nào dùng từng lệnh; bạn tự chạy các lệnh và thực hiện bài tập trên repository của mình.

Git là hệ thống quản lý phiên bản phân tán (DVCS). Nó lưu lại lịch sử thay đổi của dự án, cho phép tạo các nhánh làm việc song song và kết hợp thay đổi của nhiều người.

**Git không phải GitHub/GitLab:**

- **Git** là công cụ chạy trên máy tính, quản lý lịch sử và các phiên bản của source code.
- **GitHub/GitLab** là dịch vụ lưu trữ repository từ xa, hỗ trợ cộng tác như Pull Request/Merge Request, review, phân quyền và CI.
- Có thể dùng Git mà không có GitHub; GitHub cần Git (hoặc giao thức tương thích) để trao đổi lịch sử.

## 2. Các khái niệm nền tảng

### 2.1. Repository và ba khu vực làm việc

Một repository là thư mục dự án có lịch sử Git. Trong quy trình thông thường, thay đổi đi qua ba khu vực:

1. **Working Directory (thư mục làm việc):** file bạn đang xem và sửa.
2. **Staging Area / Index (vùng chuẩn bị):** danh sách các thay đổi đã chọn để đưa vào commit kế tiếp.
3. **Local Repository (kho Git cục bộ):** nơi lưu các commit đã tạo trên máy.

Luồng cơ bản:

```text
Sửa file -> git add -> Staging Area -> git commit -> Local Repository
```

`git add` không tự tạo commit; nó chọn nội dung sẽ được chụp lại. Vì vậy, có thể stage một số file hoặc một phần thay đổi thay vì gom tất cả.

### 2.2. Commit

Commit là một mốc trong lịch sử, chứa snapshot các nội dung đã stage, thông tin tác giả/thời gian và thông điệp mô tả. Mỗi commit có mã định danh (hash) và thường trỏ tới commit cha.

Commit nên nhỏ, tập trung vào một thay đổi có ý nghĩa và có message rõ ràng. Commit chưa được push chỉ nằm trong lịch sử local; commit đã push có thể được đồng đội dựa vào.

### 2.3. Local và Remote Repository

- **Local repository:** bản repository trên máy của bạn.
- **Remote repository:** repository ở dịch vụ hoặc máy chủ khác, thường được đặt tên ngắn là `origin`.
- **Remote-tracking branch**, ví dụ `origin/main`: mốc local cho biết trạng thái remote gần nhất mà Git đã biết. Nó được cập nhật bằng `fetch`/`pull`, không nhất thiết phản ánh remote tức thời.

`git push` gửi commit từ local lên remote. `git fetch` tải thông tin và commit mới về nhưng không tự tích hợp vào branch đang làm việc. `git pull` là thao tác lấy thông tin rồi tích hợp (thường là merge; có thể cấu hình rebase).

### 2.4. Branch, merge, tag và remote

- **Branch (nhánh):** tên di động trỏ tới một commit. Nhánh giúp phát triển tính năng hoặc sửa lỗi độc lập mà không làm gián đoạn nhánh chính.
- **Merge:** tích hợp lịch sử của một nhánh vào nhánh hiện tại. Merge có thể fast-forward hoặc tạo merge commit.
- **Tag:** tên thường dùng để đánh dấu một commit phát hành cụ thể, ví dụ `v1.0.0`. Tag không phải branch: tag thường đứng yên tại commit đã đánh dấu.
- **Remote:** tên đại diện cho một repository ở nơi khác cùng thông tin URL, ví dụ `origin`.

## 3. Các lệnh Git cơ bản

Các ví dụ bên dưới dùng `main` và `origin`; hãy thay bằng tên branch/remote thực tế của repository nếu khác.

### 3.1. Tạo hoặc lấy repository

```bash
git init
```

Khởi tạo repository Git trong thư mục hiện tại. Dùng khi bắt đầu quản lý một thư mục dự án mới; lệnh này không tải code từ nơi khác.

```bash
git clone <repository-url>
```

Tạo một bản sao local từ repository có sẵn, thường gồm lịch sử và cấu hình remote `origin`. Khi đã clone thì không cần chạy `git init` cho cùng repository.

### 3.2. Kiểm tra trạng thái và thay đổi

```bash
git status
git log --oneline --graph --decorate --all
git diff
git diff --staged
```

- `git status`: cho biết branch hiện tại, file chưa được Git theo dõi, file đã sửa và file đã stage.
- `git log`: xem lịch sử commit. Các tùy chọn trên lần lượt rút gọn mỗi commit thành một dòng, vẽ đồ thị, hiện branch/tag và xem tất cả branch.
- `git diff`: so sánh thay đổi chưa stage với nội dung đã commit.
- `git diff --staged`: xem thay đổi đã stage so với commit hiện tại.

Nên kiểm tra `status` và diff trước khi commit để chắc chắn không đưa nhầm file hoặc nội dung vào commit.

### 3.3. Stage và commit

```bash
git add <duong-dan-file>
git add .
git commit -m "feat(api): add greeting endpoint"
```

- `git add <file>`: stage file cụ thể.
- `git add .`: stage các thay đổi phù hợp trong thư mục hiện tại; cần kiểm tra kỹ `git status` trước khi commit.
- `git commit -m`: tạo commit từ nội dung đang stage. Nếu không có gì được stage, commit sẽ không chứa thay đổi đó.

### 3.4. Đồng bộ với remote

```bash
git fetch origin
git pull origin main
git push -u origin feature/my-change
git push
```

- `git fetch origin`: cập nhật thông tin remote-tracking như `origin/main`, không tự sửa branch đang checkout hay file trong working directory.
- `git pull origin main`: lấy branch `main` từ `origin` và tích hợp vào branch hiện tại. Hãy xác nhận đang ở đúng branch trước khi chạy.
- `git push -u origin feature/my-change`: đẩy branch lần đầu và thiết lập upstream để các lần sau có thể dùng `git push`/`git pull` ngắn hơn.
- `git push`: đẩy các commit của branch hiện tại lên upstream đã thiết lập.

### 3.5. Tạo và chuyển branch

```bash
git branch
git branch -a
git switch main
git switch -c feature/greeting
```

- `git branch`: liệt kê branch local; dấu `*` chỉ branch hiện tại.
- `git branch -a`: liệt kê branch local và remote-tracking.
- `git switch <branch>`: chuyển branch.
- `git switch -c <branch>`: tạo branch mới từ commit hiện tại và chuyển sang branch đó.

`git checkout` là lệnh cũ, đa năng hơn: trước đây nó vừa chuyển branch vừa khôi phục file. Các lệnh `switch` (chuyển branch) và `restore` (khôi phục file) giúp thao tác rõ nghĩa hơn. Tài liệu này ưu tiên `git switch`.

### 3.6. Merge và rebase

```bash
git switch main
git merge feature/greeting
git merge --no-ff feature/greeting
```

Merge tích hợp lịch sử của branch được nêu vào **branch hiện tại**. `--no-ff` yêu cầu tạo merge commit thay vì chỉ fast-forward khi có thể; điều này làm rõ ranh giới của nhánh tính năng. Nếu có xung đột, Git dừng để bạn giải quyết trước khi hoàn tất merge.

```bash
git switch feature/greeting
git fetch origin
git rebase origin/main
```

Rebase đặt lại các commit của branch hiện tại lên trên một commit nền mới, tạo lịch sử tuyến tính hơn nhưng thay đổi mã hash của các commit được viết lại. Tránh rebase các commit đã chia sẻ trên branch chung, vì điều đó có thể làm lịch sử của đồng đội lệch nhau. Trong nhóm, hãy theo chính sách của repository; merge thường dễ hiểu và an toàn hơn cho người mới.

### 3.7. Reset và revert

```bash
git reset --soft HEAD~1
git reset HEAD~1
git reset --hard HEAD~1
git revert <commit-hash>
```

- `git reset` di chuyển branch hiện tại về commit khác. `--soft` giữ thay đổi ở staging; mặc định (`--mixed`) bỏ stage nhưng giữ nội dung trong file; `--hard` đưa cả staging và file về commit đích.
- `git reset --hard` có thể làm mất thay đổi chưa commit. Chỉ dùng khi đã hiểu rõ nội dung bị loại bỏ và chắc chắn muốn bỏ chúng.
- `git revert` tạo commit mới đảo ngược thay đổi của commit được chỉ định. Đây thường là lựa chọn phù hợp để hoàn tác commit đã push lên branch dùng chung vì không xóa lịch sử cũ.

Nếu chỉ muốn bỏ stage một file, có thể dùng `git restore --staged <file>`; lệnh này không xóa nội dung đã sửa trong working directory.

### 3.8. Stash và cherry-pick

```bash
git stash push -m "tam dung cong viec"
git stash list
git stash pop
```

Stash cất tạm thay đổi chưa commit để working directory sạch, thường dùng khi cần chuyển việc/branch. `pop` áp dụng lại stash gần nhất và xóa stash đó nếu áp dụng thành công; nếu có xung đột, cần giải quyết như các xung đột khác. File chưa được Git theo dõi không được đưa vào stash mặc định; dùng `git stash push -u` nếu thực sự cần lưu cả các file đó.

```bash
git cherry-pick <commit-hash>
```

Cherry-pick áp dụng thay đổi của một commit cụ thể lên branch hiện tại và tạo một commit mới. Hữu ích khi chỉ cần chuyển một bản sửa nhỏ giữa các branch; không nên dùng thay cho quy trình tích hợp cả một nhánh khi không cần thiết.

### 3.9. Tag

```bash
git tag -a v1.0.0 -m "Release 1.0.0"
git push origin v1.0.0
```

Tag có thể đánh dấu phiên bản đã phát hành. Tag annotated (`-a`) lưu thông tin và thông điệp đầy đủ hơn tag nhẹ. Tạo tag không tự đẩy tag lên remote; cần push riêng hoặc dùng `git push origin --tags` nếu muốn đẩy các tag.

## 4. Quy trình làm việc với Git trong dự án

Luồng thường gặp khi phát triển một tính năng:

1. **Clone repository** (hoặc cập nhật repository đã có).
2. **Cập nhật branch đích** để bắt đầu từ code mới nhất.
3. **Tạo branch riêng** cho tính năng hoặc lỗi cần sửa.
4. **Thực hiện thay đổi**, kiểm tra diff và chạy các kiểm tra phù hợp.
5. **Commit theo từng phần hợp lý**, với message mô tả mục đích.
6. **Push branch** lên remote.
7. **Tạo Pull Request (GitHub) hoặc Merge Request (GitLab)**, mô tả thay đổi và branch đích.
8. **Review:** đồng đội đọc code, đặt câu hỏi hoặc đề nghị chỉnh sửa. Các commit mới push lên đúng branch nguồn sẽ được đưa vào PR/MR đang mở.
9. **CI/test và phê duyệt:** xử lý góp ý và bảo đảm các kiểm tra bắt buộc đạt.
10. **Merge vào branch đích** theo chính sách của dự án.
11. **Đồng bộ local** với branch đích và xóa branch đã hoàn thành nếu không còn cần.

Ví dụ lệnh cho một branch tính năng:

```bash
git switch main
git pull origin main
git switch -c feature/greeting-endpoint

# Chỉnh sửa, sau đó xem trạng thái và nội dung
git status
git diff
git add <file-da-sua>
git diff --staged
git commit -m "feat(api): update greeting response"
git push -u origin feature/greeting-endpoint
```

Sau đó tạo PR trên nền tảng Git hosting; không cần tự merge vào `main` nếu nhóm yêu cầu merge qua PR. Khi PR đã được merge:

```bash
git switch main
git pull origin main
git branch -d feature/greeting-endpoint
```

Nếu branch remote chưa được xóa tự động và nhóm muốn dọn branch đó:

```bash
git push origin --delete feature/greeting-endpoint
```

## 5. Quy ước quản lý source code

### 5.1. Đặt tên branch

Tên branch nên ngắn, dễ hiểu, dùng chữ thường và dấu gạch ngang. Một số tiền tố phổ biến:

- `feature/<mo-ta>`: phát triển chức năng.
- `bugfix/<mo-ta>` hoặc `fix/<mo-ta>`: sửa lỗi thông thường.
- `hotfix/<mo-ta>`: sửa lỗi khẩn cấp trên phiên bản đang phát hành.
- `release/<phien-ban>`: chuẩn bị phát hành.

Đây là quy ước phổ biến chứ không phải yêu cầu bắt buộc của Git. Hãy dùng quy ước của repository/team nếu đã có.

### 5.2. Commit message

Message cần trả lời ngắn gọn commit này làm gì. Một mẫu phổ biến là:

```text
<loai>(<pham-vi>): <mo-ta-ngan>
```

Ví dụ:

- `feat(api): add greeting endpoint`
- `fix(auth): handle expired token`
- `docs(git): explain branch workflow`
- `refactor(controller): simplify response handling`
- `test(api): cover greeting response`

Một số loại thường dùng: `feat` (tính năng), `fix` (sửa lỗi), `docs` (tài liệu), `test` (kiểm thử), `refactor` (tái cấu trúc), `chore` (bảo trì). Quan trọng nhất là nhất quán và mô tả đúng thay đổi.

### 5.3. `.gitignore` và chọn file đưa vào repository

`.gitignore` liệt kê các file hoặc thư mục Git nên bỏ qua khi chưa được theo dõi. Trong dự án này, `.gitignore` đã bỏ qua `target/`, thư mục build/IDE và `HELP.md`.

Thường nên đưa lên repository:

- Source code, test, cấu hình mẫu không chứa bí mật.
- `pom.xml`, Maven wrapper scripts và tài liệu dự án.
- Các thay đổi cần thiết để người khác có thể build/chạy dự án.

Thường không nên đưa lên:

- File build sinh ra như `target/`.
- File cấu hình IDE cá nhân, cache, log và file tạm.
- Mật khẩu, token, private key hoặc cấu hình môi trường chứa bí mật.

`.gitignore` không tự ngừng theo dõi file đã được commit trước đó. Nếu một file nhạy cảm đã push lên remote, hãy coi bí mật đó là đã bị lộ: thu hồi/thay credential trước; chỉ xóa file khỏi commit mới là chưa đủ để xóa nó khỏi lịch sử.

### 5.4. Phiên bản và tag

Branch dùng cho công việc đang thay đổi; tag dùng để đánh dấu một điểm cụ thể, thường là bản phát hành. Quy ước phiên bản như `v1.2.3` cần tuân theo cách dự án quản lý release. Tag nên trỏ đúng commit đã được kiểm thử/phát hành và cần được push nếu muốn người khác thấy trên remote.

## 6. Xử lý tình huống thường gặp

### 6.1. Merge Conflict

Conflict xảy ra khi Git không thể tự kết hợp các thay đổi, chẳng hạn hai branch sửa cùng đoạn code theo cách khác nhau. Conflict không đồng nghĩa repository bị hỏng.

Quy trình xử lý:

1. Dùng `git status` để xác định các file đang conflict.
2. Mở từng file và hiểu cả hai thay đổi trong ngữ cảnh nghiệp vụ.
3. Chọn hoặc kết hợp nội dung đúng; xóa các marker `<<<<<<<`, `=======`, `>>>>>>>`.
4. Kiểm tra file sau khi sửa và chạy test/build thích hợp.
5. Stage file đã giải quyết rồi hoàn tất merge/rebase theo trạng thái Git.

Marker thường có dạng:

```text
<<<<<<< HEAD
nội dung của branch hiện tại
=======
nội dung từ branch đang được tích hợp
>>>>>>> ten-branch
```

Trong merge, `HEAD` là branch hiện tại; phía dưới `=======` là thay đổi từ branch được merge. Không chọn một phía máy móc nếu cả hai bên đều chứa logic cần giữ. Nếu muốn hủy merge đang dở, dùng `git merge --abort` (chỉ khi Git đang ở trạng thái merge có thể abort).

### 6.2. Commit nhầm nhưng chưa push

Trước tiên kiểm tra `git status` và log. Nếu chỉ cần chỉnh nội dung commit gần nhất, có thể dùng `git commit --amend` khi commit chưa được chia sẻ. Nếu muốn bỏ commit nhưng giữ thay đổi, reset mềm hoặc mixed có thể phù hợp. Hãy chọn đúng chế độ reset và tránh `--hard` nếu chưa chắc chắn, vì nó có thể xóa thay đổi khỏi working directory.

Không nên viết lại lịch sử đã chia sẻ mà chưa trao đổi với nhóm.

### 6.3. Hoàn tác commit đã push

Với branch dùng chung, thường dùng:

```bash
git revert <commit-hash>
git push
```

`revert` tạo commit mới đảo ngược thay đổi, vì thế lịch sử vẫn minh bạch và đồng đội không phải đồng bộ lại lịch sử bị viết lại. Nếu commit chứa bí mật, cần thu hồi/thay bí mật ngay cả khi đã revert.

### 6.4. Branch local lỗi thời so với remote

`git fetch origin` cập nhật thông tin remote. Sau đó, ở branch của mình, có thể tích hợp branch đích theo quy ước nhóm:

```bash
git fetch origin
git merge origin/main
```

Hoặc dùng rebase nếu nhóm cho phép và bạn hiểu việc viết lại commit của branch cá nhân:

```bash
git rebase origin/main
```

Nếu branch có thay đổi chưa commit, hãy commit hoặc stash trước. Không chạy pull một cách mù quáng: xem branch hiện tại và hiểu pull sẽ tích hợp từ branch remote nào.

### 6.5. Commit nhầm file cấu hình hoặc file không cần thiết

- Nếu file chỉ đang stage, bỏ stage bằng `git restore --staged <file>`.
- Nếu file chưa từng được theo dõi, thêm quy tắc phù hợp vào `.gitignore`.
- Nếu file đã được commit, cần tạo commit loại bỏ/điều chỉnh file; `.gitignore` không xóa file khỏi lịch sử đã có.
- Nếu file chứa credential, thu hồi/thay credential trước rồi xử lý lịch sử theo hướng dẫn của nhóm.

Trước khi commit, dùng `git status` và `git diff --staged` để kiểm tra danh sách và nội dung sẽ được lưu.

### 6.6. Đồng bộ khi làm việc trên nhiều branch

Mỗi branch có thể có lịch sử và nội dung riêng. Trước khi chuyển branch, kiểm tra thay đổi chưa commit; commit hoặc stash chúng nếu cần. Khi muốn đưa thay đổi từ branch này sang branch khác, dùng merge cho một nhánh hoặc cherry-pick cho một commit cụ thể, theo quy trình nhóm. Sau khi branch được merge vào đích, cập nhật branch local từ remote rồi mới dọn branch đã hoàn thành.

## 7. Bài tập thực hành đề xuất

Phần này là trình tự để bạn tự thực hiện, không phải các thao tác đã được chạy thay.

1. Clone repository được cung cấp; kiểm tra `git remote -v`, `git status` và `git log`.
2. Cập nhật branch đích theo hướng dẫn của nhóm.
3. Tạo branch cá nhân, ví dụ `feature/<ten>-<thay-doi>`.
4. Thực hiện một thay đổi nhỏ trong source code của `practice-api` (ví dụ nội dung response của endpoint `/api/hello`).
5. Xem `git diff`, stage đúng file, kiểm tra `git diff --staged`, rồi commit với message rõ ràng.
6. Push branch lên remote và tạo PR/MR nhắm vào branch đích được yêu cầu.
7. Tiếp nhận review: chỉnh sửa trên cùng branch, commit và push để PR/MR cập nhật.
8. Cùng một thành viên khác tạo tình huống hai branch sửa cùng đoạn để quan sát conflict; phối hợp chọn nội dung đúng và chạy kiểm tra.
9. Hoàn thành merge qua PR/MR theo quy định, cập nhật branch đích local và xóa branch không còn cần.

Sau khi thực hành, bạn nên tự giải thích được: thay đổi đang ở working directory, staging area hay commit; branch nào đang checkout; thay đổi đã có trên remote chưa; và cách hoàn tác an toàn trong tình huống đó.

## 8. Thói quen tốt

1. Kiểm tra `git status` trước và sau các thao tác quan trọng.
2. Bắt đầu branch mới từ branch đích đã được cập nhật.
3. Dùng branch riêng cho từng tính năng hoặc lỗi.
4. Stage có chọn lọc và xem `git diff --staged` trước khi commit.
5. Tạo commit nhỏ, message rõ ràng, chạy test phù hợp.
6. Dùng PR/MR để review và tích hợp theo quy định của nhóm.
7. Với lịch sử đã chia sẻ, ưu tiên `git revert` thay vì viết lại lịch sử.
8. Giải quyết conflict theo nghiệp vụ, không chỉ theo cú pháp.
9. Không commit bí mật; nếu lỡ push thì thu hồi credential.
10. Xóa branch đã merge khi không còn cần, nhưng không dùng xóa cưỡng bức nếu chưa hiểu hậu quả.