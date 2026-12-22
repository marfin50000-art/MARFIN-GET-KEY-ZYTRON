const base=process.env.UPSTASH_REDIS_REST_URL;
const token=process.env.UPSTASH_REDIS_REST_TOKEN;
async function cmd(...args){if(!base||!token)throw new Error('Database belum dikonfigurasi');const r=await fetch(base,{method:'POST',headers:{Authorization:`Bearer ${token}`,'Content-Type':'application/json'},body:JSON.stringify(args)});if(!r.ok)throw new Error('Database error');const j=await r.json();if(j.error)throw new Error(j.error);return j.result;}
module.exports={cmd};
