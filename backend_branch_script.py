import subprocess
import shutil
import os

project_dir = "E:/SEMESTER5/PAM/UCP2 PAM"
be_source_dir = "E:/SEMESTER5/PAM/UCP 2 VSC/ternak-be"

def run_git(args):
    res = subprocess.run(["git"] + args, cwd=project_dir, capture_output=True, text=True)
    print(f"git {' '.join(args)} -> exit {res.returncode}")
    if res.stdout: print(res.stdout)
    if res.stderr: print(res.stderr)
    return res

# 1. Ensure we are on main and commit updated README.md
run_git(["checkout", "main"])
run_git(["add", "README.md", "screenshots/login.png"])
run_git(["commit", "-m", "docs: memperbarui dokumentasi readme secara lengkap dengan panduan dan endpoint"])
run_git(["push", "origin", "main"])

# 2. Create and checkout orphan branch 'backend'
run_git(["checkout", "--orphan", "backend"])

# 3. Remove all tracked files from git index
run_git(["rm", "-rf", "."])

# 4. Copy backend files to project root
for item in os.listdir(be_source_dir):
    s = os.path.join(be_source_dir, item)
    d = os.path.join(project_dir, item)
    if item in ["node_modules", ".git", "git_script.py", "backend_branch_script.py"]:
        continue
    if os.path.isdir(s):
        if os.path.exists(d):
            shutil.rmtree(d)
        shutil.copytree(s, d)
    else:
        shutil.copy2(s, d)

# 5. Commit backend code
run_git(["add", "-A"])
run_git(["commit", "-m", "feat: dokumentasi source code RESTful backend Node.js Express dan MySQL"])

# 6. Push backend branch to origin
run_git(["push", "-u", "origin", "backend"])

# 7. Switch back to main branch and clean up script files if needed
run_git(["checkout", "main"])
