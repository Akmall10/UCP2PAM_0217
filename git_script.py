import subprocess

def run_git(args):
    res = subprocess.run(["git"] + args, cwd="E:/SEMESTER5/PAM/UCP2 PAM", capture_output=True, text=True)
    print(f"git {' '.join(args)} -> exit {res.returncode}")
    if res.stdout:
        print(res.stdout)
    if res.stderr:
        print(res.stderr)

run_git(["init"])
run_git(["config", "user.name", "Akmall10"])
run_git(["config", "user.email", "akmall@example.com"])

run_git(["add", "build.gradle.kts", "settings.gradle.kts", "gradle.properties", "gradle/", "gradlew", "gradlew.bat"])
run_git(["commit", "-m", "chore: inisialisasi struktur proyek dan konfigurasi gradle"])

run_git(["add", "app/src/main/AndroidManifest.xml"])
run_git(["commit", "-m", "feat: menambahkan internet permission dan cleartext traffic"])

run_git(["add", "app/build.gradle.kts"])
run_git(["commit", "-m", "chore: menambahkan dependency retrofit, okhttp, dan compose"])

run_git(["add", "app/src/main/java/com/example/ternakku/data/AuthModels.kt"])
run_git(["commit", "-m", "feat: membuat data model autentikasi"])

run_git(["add", "app/src/main/java/com/example/ternakku/data/HewanModels.kt"])
run_git(["commit", "-m", "feat: membuat data model katalog hewan"])

run_git(["add", "app/src/main/java/com/example/ternakku/network/SessionManager.kt", "app/src/main/java/com/example/ternakku/network/AuthInterceptor.kt"])
run_git(["commit", "-m", "feat: mengimplementasikan session manager dan auth interceptor"])

run_git(["add", "app/src/main/java/com/example/ternakku/network/ApiService.kt"])
run_git(["commit", "-m", "feat: membuat retrofit api service endpoint backend"])

run_git(["add", "app/src/main/java/com/example/ternakku/network/RetrofitClient.kt"])
run_git(["commit", "-m", "feat: mengonfigurasi retrofit client dengan base url backend"])

run_git(["add", "app/src/main/java/com/example/ternakku/util/FormatUtils.kt"])
run_git(["commit", "-m", "feat: membuat utility format mata uang rupiah"])

run_git(["add", "app/src/main/java/com/example/ternakku/viewmodel/AuthViewModel.kt"])
run_git(["commit", "-m", "feat: membuat auth viewmodel untuk login dan register"])

run_git(["add", "app/src/main/java/com/example/ternakku/viewmodel/HewanViewModel.kt"])
run_git(["commit", "-m", "feat: membuat hewan viewmodel untuk manajemen crud hewan"])

run_git(["add", "app/src/main/java/com/example/ternakku/ui/Screen.kt"])
run_git(["commit", "-m", "feat: membuat navigasi screen routes"])

run_git(["add", "app/src/main/java/com/example/ternakku/ui/LoginScreen.kt", "app/src/main/java/com/example/ternakku/ui/RegisterScreen.kt"])
run_git(["commit", "-m", "feat: membuat ui screen login dan register"])

run_git(["add", "app/src/main/java/com/example/ternakku/ui/DashboardScreen.kt"])
run_git(["commit", "-m", "feat: membuat dashboard screen katalog hewan"])

run_git(["add", "app/src/main/java/com/example/ternakku/ui/AddEditHewanScreen.kt", "app/src/main/java/com/example/ternakku/ui/DetailHewanScreen.kt", "app/src/main/java/com/example/ternakku/MainActivity.kt"])
run_git(["commit", "-m", "feat: membuat form tambah/edit, detail, dan dialog konfirmasi hapus"])

run_git(["add", "README.md", "screenshots/", "app/src/res/", ".idea/"])
run_git(["add", "-A"])
run_git(["commit", "-m", "docs: menambahkan dokumentasi readme dan screenshot aplikasi"])

run_git(["branch", "-M", "main"])
run_git(["remote", "add", "origin", "https://github.com/Akmall10/UCP2PAM_0217.git"])
