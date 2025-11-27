package com.zxy.t710.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.util.Log
import com.vilyever.socketclient.SocketClient
import com.vilyever.socketclient.helper.SocketClientDelegate
import com.vilyever.socketclient.helper.SocketPacketHelper
import com.vilyever.socketclient.helper.SocketResponsePacket
import com.vilyever.socketclient.util.CharsetUtil
import com.zxy.t710.HexFormatUtils
import com.zxy.t710.net.MyData
import com.zxy.t710.utils.PreferenceManager

//客户端
class MySocketService : Service() {
    companion object {
        lateinit var socketClient: SocketClient
        lateinit var onmsg: OnmsgListener
    }

  //  lateinit var  server:ServerSocket
    lateinit var pm: PreferenceManager

    private var delegate: SocketClientDelegate? = null


    override fun onBind(intent: Intent): IBinder {
        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun onCreate() {
        pm = PreferenceManager.getInstance(this@MySocketService)
        super.onCreate()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        initSocket()

        return super.onStartCommand(intent, flags, startId)
    }



    private fun initSocket() {
        socketClient=SocketClient()
        socketClient.address.remoteIP = MyData.boxIP //设置IP,这里设置的是本地IP

        socketClient.address.remotePort = MyData.port //设置端口

        socketClient.address.connectionTimeout = 15 * 1000 //设置超时时间
       // socketClient.setCharsetName(CharsetUtil.UTF_8);//设置编码格式，默认为UTF-8
      //  socketClient.charsetName = "GBK" //设置编码格式，默认为UTF-8
      //  socketClient.getHeartBeatHelper().setSendData(CharsetUtil.stringToData("ls", CharsetUtil.UTF_8));
     //   socketClient.getHeartBeatHelper().setHeartBeatInterval(200); // 设置自动发送心跳包的间隔时长，单位毫秒
        socketClient.getSocketPacketHelper().setReadStrategy(SocketPacketHelper.ReadStrategy.AutoReadToTrailer);

        socketClient.getSocketPacketHelper().setReceiveTrailerData(byteArrayOf(0x7E,0x7E));
       socketClient.getSocketPacketHelper().setReceiveHeaderData(byteArrayOf(0x7F,0x7F))

        socketClient.getSocketPacketHelper().setSendTrailerData(byteArrayOf(0x7E,0x7E));
        socketClient.getSocketPacketHelper().setSendHeaderData(byteArrayOf(0x7F,0x7F))
        socketClient.connect() // 连接，异步进行


        //常用回调配置
        // 对应removeSocketClientDelegate

        //常用回调配置
        // 对应removeSocketClientDelegate
        delegate = object : SocketClientDelegate {
            /**
             * 连接上远程端时的回调
             */
            override fun onConnected(client: SocketClient) {
                Log.d("melog", "socket连接成功")
                //launcher.callExternalInterface("gameSocketConnectSuccess", "success");
                if(onmsg!=null){
                    onmsg.onReceive("connected")
                }
            }

            /**
             * 与远程端断开连接时的回调
             */
            override fun onDisconnected(client: SocketClient) {
                Log.d("melog", "socket连接断开")
                // 可在此实现自动重连
                socketClient.connect()
                //launcher.callExternalInterface("socketClose", "close");
            }

            /**
             * 接收到数据包时的回调
             */
            override fun onResponse(client: SocketClient, responsePacket: SocketResponsePacket) {
                val message = responsePacket.data // 获取按默认设置的编码转化的String，可能为null
                Log.i("接收服务端消息：", HexFormatUtils.encodeHexStr(message))

                if(onmsg!=null){
                    onmsg.onReceiveByte(message)
                }
                //launcher.callExternalInterface("socketDataHandler", message);
            }
        }
        socketClient.registerSocketClientDelegate(delegate)
    }

    //发送消息
    private fun socketSendMessage(info: String) {
        val status = java.lang.String.valueOf(socketClient.state)
        if (socketClient != null && status === "Connected") {
            socketClient.sendData(info.toByteArray()) // 发送byte[]消息
        }
    }

    //前台请求gamesocket连接状态
    private fun requestGameSocketConnectFlg() {
        val status = java.lang.String.valueOf(socketClient.state)
        //launcher.callExternalInterface("gameSocketFlg", status);
    }

    //前台主动断开gamesocket
    private fun closeGameSocket() {
        if (socketClient != null) {
            socketClient.removeSocketClientDelegate(delegate)
            socketClient.disconnect()
        }
    }

    override fun onDestroy() {

        super.onDestroy()
    }
}