#!/data/data/com.termux/files/usr/bin/bash

# مسیر پروژه
cd ~/Android/SuperMinimalHider

# Commit و Push تغییرات
git add .
git commit -m "Trigger APK build"
git push

echo "[*] تغییرات Push شد. صبر کنید تا GitHub Actions اجرا شود..."

# صبر کوتاه و بررسی آخرین Run
sleep 10
run_id=$(gh run list --limit 1 --json databaseId -q '.[0].databaseId')
echo "[*] آخرین Run ID: $run_id"

# دانلود Artifact
gh run download $run_id --artifact SuperMinimalHiderAPK -D ~/Android/SuperMinimalHider/apk

echo "[✓] APK دانلود شد در ~/Android/SuperMinimalHider/apk"
