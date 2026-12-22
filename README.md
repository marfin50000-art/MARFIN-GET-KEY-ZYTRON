# MARFIN GET KEY — ZYTRON

Website starter untuk menerbitkan dan memvalidasi lisensi. Deploy ke Vercel.

## Environment Variables (Vercel → Settings → Environment Variables)
- `UPSTASH_REDIS_REST_URL` — URL REST database Upstash
- `UPSTASH_REDIS_REST_TOKEN` — token REST Upstash
- `ADMIN_TOKEN` — token rahasia admin yang kuat

Tambahkan ketiganya untuk Production lalu redeploy.

## Catatan penting
Website ini menyediakan backend dan panel pengelolaan key. APK yang diunggah belum otomatis terkunci oleh website. Agar aktivasi benar-benar wajib sebelum aplikasi dibuka, source project Android harus diubah agar memanggil endpoint `/api/activate` dan memblokir akses saat validasi gagal. APK hasil jadi saja tidak cukup untuk integrasi yang aman.
