# MAYANK STREAM — Android Project

Ye abhi starter version hai: Firebase login + authorized demo video player + official streaming platform links.

**Dhyan rahe:** Netflix/Prime/Crunchyroll/JioHotstar ke paid shows ko bina permission free stream nahi kar sakte. App ke andar sirf tumhare paas rights/permission wale videos add hone chahiye. Is starter mein ek sample demo video hai.

## Firebase setup (login ke liye zaroori)
1. https://console.firebase.google.com/ par project banao.
2. Authentication → Get started → Sign-in method → Email/Password enable karo.
3. Project settings → Your apps → Android app add karo.
4. Package name bilkul `com.mayank.stream` rakho.
5. `google-services.json` download karke `app/` folder ke andar upload karo.
6. Authentication → Users → Add user se doston ke email/password banao. App mein public sign-up nahi hai.
7. Firebase console ka access kisi ko mat dena. Password GitHub code mein mat likhna.

## APK banana (phone se GitHub)
1. ZIP extract karo.
2. GitHub par `mayank-stream-android` naam ka repository banao.
3. Is folder ke andar ki saari files/folders repository ke root mein upload karo. `.github/workflows/build-apk.yml` bhi upload hona chahiye.
4. `google-services.json` ko `app/` folder mein upload karna hoga. Is file ko public repository mein rakhne ke bajay private repo use karna safer hai; Firebase project restrictions bhi set karo.
5. GitHub repo → Actions → `Build MAYANK STREAM APK` → Run workflow.
6. Build complete hone par workflow run ke bottom mein Artifacts se `MAYANK-STREAM-debug-apk` download karo.
7. ZIP extract karke `app-debug.apk` phone mein install karo.

## Notes
- Ye debug APK hai, Play Store release-signed APK nahi.
- Free tier limits aur internet availability apply hoti hain.
- Demo video internet se stream hota hai; offline video download feature nahi hai.
- Multi-language catalogue/metadata and admin content-management screen are future additions, not included in this starter.
