1. Mục tiêu
Nắm vững các kiến thức và thao tác Git cơ bản, hiểu quy trình quản lý source code và phối hợp làm việc nhóm thông qua Git trong dự án thực tế.

2. Nội dung thực hiện
2.1. Tìm hiểu kiến thức cơ bản về Git

Git là gì? Phân biệt Git và GitHub/GitLab.
Tìm hiểu Repository, Working Directory, Staging Area, Commit.
Tìm hiểu Local Repository và Remote Repository.
Tìm hiểu các khái niệm Branch, Merge, Tag, Remote.
2.2. Các thao tác Git cơ bản

Thực hành và nắm rõ cách sử dụng các câu lệnh:

git init, git clone
git status, git log, git diff
git add, git commit
git push, git pull, git fetch
git branch, git checkout, git switch
git merge, git rebase
git reset, git revert
git stash
git cherry-pick
2.3. Quy trình làm việc với Git trong dự án

Tìm hiểu và thực hành quy trình phát triển phần mềm sử dụng Git:

Clone source code từ Repository.
Tạo branch mới để phát triển chức năng hoặc sửa lỗi.
Thực hiện thay đổi source code và commit theo từng nhóm nghiệp vụ.
Push branch lên Remote Repository.
Tạo Pull Request/Merge Request.
Review source code và tiếp nhận góp ý.
Merge code vào branch đích sau khi được phê duyệt.
Đồng bộ source code mới nhất từ Remote Repository.
2.4. Quy ước quản lý source code

Tìm hiểu quy ước đặt tên branch (feature, bugfix, hotfix, release).
Tìm hiểu quy tắc đặt tên commit message.
Tìm hiểu cách tổ chức và quản lý .gitignore.
Phân biệt các loại file cần và không cần đưa lên Repository.
Tìm hiểu cách quản lý phiên bản source code bằng Tag.
2.5. Xử lý các tình huống thường gặp

Thực hành xử lý các tình huống:

Merge Conflict khi nhiều người cùng chỉnh sửa một file.
Khôi phục source code khi commit nhầm.
Hoàn tác một commit đã push lên Remote.
Xử lý khi branch local bị lỗi thời so với Remote.
Xử lý trường hợp commit nhầm file cấu hình hoặc file không cần thiết.
Đồng bộ code khi làm việc trên nhiều branch.
3. Bài tập thực hành
Thực hiện một quy trình làm việc Git mô phỏng dự án thực tế:

Clone một Repository được cung cấp.
Tạo branch cá nhân theo quy ước đặt tên.
Thực hiện một thay đổi nhỏ trong source code.
Commit với nội dung rõ ràng, đúng quy ước.
Push branch lên Remote Repository.
Tạo Pull Request/Merge Request.
Thực hành xử lý Merge Conflict với một thành viên khác.
Hoàn thành việc merge code và đồng bộ lại branch.