const {cmd}=require('./_db');
module.exports=async(req,res)=>{try{await cmd('PING');res.status(200).json({ok:true,service:'MARFIN GET KEY',database:'connected'});}catch(e){res.status(500).json({ok:false,error:e.message});}};
