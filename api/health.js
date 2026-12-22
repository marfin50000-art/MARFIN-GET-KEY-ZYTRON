
module.exports = async function handler(req, res) {
  try {
    const url = process.env.UPSTASH_REDIS_REST_URL;
    const token = process.env.UPSTASH_REDIS_REST_TOKEN;

    if (!url || !token) {
      throw new Error("Redis environment variables belum lengkap");
    }

    const response = await fetch(url + "/ping", {
      headers: {
        Authorization: "Bearer " + token
      }
    });

    const data = await response.json();

    if (!response.ok || data.result !== "PONG") {
      throw new Error("Redis connection failed");
    }

    return res.status(200).json({
      ok: true,
      service: "MARFIN GET KEY ZYTRON",
      database: "connected"
    });
  } catch (error) {
    return res.status(500).json({
      ok: false,
      error: error.message
    });
  }
};
