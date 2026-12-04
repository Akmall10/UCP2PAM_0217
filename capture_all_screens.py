import subprocess
import time

adb_path = r"C:\Users\lenovo\AppData\Local\Android\Sdk\platform-tools\adb.exe"

def adb(cmd):
    subprocess.run([adb_path] + cmd, check=True)

def cap(name):
    time.sleep(1)
    adb(["shell", "screencap", "-p", f"/sdcard/{name}.png"])
    adb(["pull", f"/sdcard/{name}.png", f"E:/SEMESTER5/PAM/UCP2 PAM/screenshots/{name}.png"])
    print(f"Captured {name}.png")

# 1. Login Screen
adb(["shell", "am", "force-stop", "com.example.ternakku"])
adb(["shell", "am", "start", "-n", "com.example.ternakku/.MainActivity"])
time.sleep(2)
cap("login")

# 2. Register Screen
# Tap 'Belum punya akun? Register di sini'
adb(["shell", "input", "tap", "540", "1870"])
cap("register")

# Go back to login
adb(["shell", "input", "keyevent", "4"])
time.sleep(1)

# Type email
adb(["shell", "input", "tap", "200", "420"])
adb(["shell", "input", "text", "akmal@gmail.com"])

# Type password
adb(["shell", "input", "tap", "200", "510"])
adb(["shell", "input", "text", "123456"])

# Click Login button
adb(["shell", "input", "tap", "540", "590"])
time.sleep(3)

# 3. Dashboard Screen
cap("dashboard")

# 4. Add Hewan Screen (Tap FAB + at bottom right)
adb(["shell", "input", "tap", "900", "2200"])
time.sleep(1)
cap("add_hewan")

# Fill form: Nama (Riki), Jenis (Kambing), Tanggal Lahir (2003-10-11), Harga (15000000)
adb(["shell", "input", "tap", "200", "320"]) # Nama
adb(["shell", "input", "text", "Riki"])
adb(["shell", "input", "tap", "200", "410"]) # Jenis
adb(["shell", "input", "text", "Kambing"])
adb(["shell", "input", "tap", "200", "510"]) # Tgl lahir
adb(["shell", "input", "text", "2003-11-11"])
adb(["shell", "input", "tap", "200", "600"]) # Harga
adb(["shell", "input", "text", "15000000"])

# Hide keyboard
adb(["shell", "input", "keyevent", "4"])
time.sleep(1)

# Click Tambah Hewan button
adb(["shell", "input", "tap", "540", "680"])
time.sleep(2)

# Dashboard with item
cap("dashboard")

# 5. Detail Hewan Screen (Tap on the item card)
adb(["shell", "input", "tap", "300", "350"])
time.sleep(2)
cap("detail_hewan")

# 6. Edit Hewan Screen (Tap Edit icon at top right)
adb(["shell", "input", "tap", "890", "255"])
time.sleep(1)
cap("edit_hewan")
