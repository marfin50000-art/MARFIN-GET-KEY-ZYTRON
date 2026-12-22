
const { Redis } = require("@upstash/redis");

module.exports = async function handler(req, res) {
  try {
    const redis = Redis.fromEnv();
    await redis.ping();

    return res.status(200).json({
      ok: true,
      service: "MARFIN GET KEY ZYTRON",
      database: "connected"
    });
  } catch (error) {
    return res.status(500).json({
      ok: false,
      database: "disconnected",
      error: error.message
    });
  }
};
