package com.zxy.t710

import android.app.AlertDialog
import android.content.*
import android.net.wifi.WifiManager
import android.net.wifi.WifiManager.LocalOnlyHotspotReservation
import android.os.Bundle
import android.os.Handler
import android.os.Message
import android.text.TextUtils
import android.util.Log
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.zxy.t710.net.MyData
import com.zxy.t710.service.MySocketService
import com.zxy.t710.service.OnmsgListener
import com.zxy.t710.utils.ConnectedDevicesFetcher
import kotlinx.android.synthetic.main.activity_main.*
import java.lang.ref.WeakReference


class MainActivity : AppCompatActivity() {
    private var handler = MyHandler(this@MainActivity)
    private class MyHandler(activity: MainActivity) : Handler() {
        private val mActivity: WeakReference<MainActivity>
        init {
            mActivity = WeakReference<MainActivity>(activity)
        }
        override fun handleMessage(msg: Message) {
            super.handleMessage(msg)
            val activity = mActivity.get()
            if (activity != null) {
                if(msg.what==101){
                    //连接socket
                    activity.init()
                }
                else if (msg.what==102){

                }
                else if (msg.what==103){

                }else if(msg.what==104){

                }
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
            initView()
//        var ming = ByteArray(1280)
//        ming[0]=0x01
//        ming[1]=0x02
//        ming[2]=0x03
//        ming[3]=0x04
//        ming[4]=0x05
//        ming[5]=0x06
      //  file:///android_asset/rand_outtest1.dat
//        var rand_dat = "/data/zxy/rand_outtest1.dat"//Environment.getExternalStorageDirectory().getAbsolutePath()+"/rand_outtest1.dat"
//       // var file = File("/data/zxy/rand_outtest1.dat")
//        Log.i("jiami","源数据")
//        Log.i("jiami",HexFormatUtils.encodeHexStr(ming))
//       var ix =  JniUtils.enc_data(rand_dat, ming,200,"1234567890abcedf")
//        Log.i("jiami","加密")
//
//        Log.i("jiami",HexFormatUtils.encodeHexStr(ix))
//       var ix2 =  JniUtils.dec_data(rand_dat, ix,204,"1234567890abcedf")
//       Log.i("jiemi","解密")
//       Log.i("jiami",HexFormatUtils.encodeHexStr(ix2))
        // 开始服务发现
        // 初始化NsdManager
       var ip = ConnectedDevicesFetcher.getConnectedDevicesIPs()
        MyData.isConnect = true
//        for (i in 0..ip.size-1) {
//            Log.i("boxIP", "boxIP==" + ip[i])
//        }
        MyData.boxIP =ip //ip[ip.size-1]//zxy
        init()


    }

    private fun initView() {
        swipeRefreshLayout.setOnRefreshListener {
            refreshData()
        }
        radioGroup20.setOnCheckedChangeListener { radioGroup, i ->
            if (radioGroup20.checkedRadioButtonId==R.id.radioGroupButton23){
                quyull.visibility=View.VISIBLE
            }else{
                quyull.visibility=View.GONE
            }
        }
        //4G频率
        set1.setOnClickListener {
           setLTEPW()
        }
        set2.setOnClickListener {
            setBDPW()
        }


        set6.setOnClickListener {
            setWIFIServer()
        }

        set7.setOnClickListener {
            setWIFIport()
        }
        set_username.setOnClickListener {
            setMQTT_USERNAME()
        }
        set_pwd.setOnClickListener {
            setMQTT_PWD()
        }
        set_clientID.setOnClickListener {
            setMQTT_CLIENTID()
        }
        set_subscribe.setOnClickListener {
            setMQTT_SUBSCRIBE()
        }
        set_pushtopic.setOnClickListener {
            setMQTT_TOPIC()
        }
        set_flag.setOnClickListener {
            setMQTT_FLAG()
        }

        set28.setOnClickListener {
            setQUYU()
        }
        set9.setOnClickListener {
            setModel()
        }
        set10.setOnClickListener {
            setBDID()
        }
        set11.setOnClickListener {
            setCLIENTID()
        }

        set12.setOnClickListener {
            setJIAMI()
        }
        radioGroup3.setOnCheckedChangeListener { radioGroup, i ->
            if (radioGroup3.checkedRadioButtonId==R.id.radioGroupButton5)
            {
                miyao_ll.visibility= View.GONE
                Log.i("radioGroup3","00")
            }else{
                Log.i("radioGroup3","11")
                miyao_ll.visibility= View.VISIBLE
            }
        }
        img_left0.setOnClickListener {
            when(wifi_client.text.toString()){
                "密钥0" ->{
                    wifi_client.text= "密钥5"
                }
                "密钥1" ->{
                    wifi_client.text= "密钥0"
                }
                "密钥2" ->{
                    wifi_client.text= "密钥1"
                }
                "密钥3" ->{
                    wifi_client.text= "密钥2"
                }
                "密钥4" ->{
                    wifi_client.text= "密钥3"
                }
                "密钥5" ->{
                    wifi_client.text= "密钥4"
                }
            }
        }

        img_right0.setOnClickListener {
            when(wifi_client.text.toString()){
                "密钥0" ->{
                    wifi_client.text= "密钥1"
                }
                "密钥1" ->{
                    wifi_client.text= "密钥2"
                }
                "密钥2" ->{
                    wifi_client.text= "密钥3"
                }
                "密钥3" ->{
                    wifi_client.text= "密钥4"
                }
                "密钥4" ->{
                    wifi_client.text= "密钥5"
                }
                "密钥5" ->{
                    wifi_client.text= "密钥0"
                }
            }
        }
        set13.setOnClickListener {
            set4GOnOff()
        }
        set14.setOnClickListener {
            setBDOnOff()
        }
        set15.setOnClickListener {
            set4GLTEOnOff()
        }
        enterwifi.setOnClickListener {
            enterwifi.isClickable=false
            setLTEPW()
            setBDPW()
            setWIFIServer()
            setWIFIport()
           setMQTT_USERNAME()
           setMQTT_PWD()
           setMQTT_CLIENTID()
           setMQTT_SUBSCRIBE()
           setMQTT_TOPIC()
           setMQTT_FLAG()
            setQUYU()
            setModel()
            setBDID()
            setCLIENTID()
            setJIAMI()
            set4GOnOff()
            setBDOnOff()
            set4GLTEOnOff()
            handler.postDelayed(Runnable {
                enterwifi.isClickable=true
            },3000)

        }
        resetData.setOnClickListener {
            var  byte_data = ByteArray(4)
            byte_data[0] = 0x80.toByte()
            byte_data[1] = 0x1E
            byte_data[2] = 0x00
            byte_data[3] =
                    (byte_data[0] + byte_data[1] + byte_data[2]).toByte()
            sendData(byte_data)
        }
        power_off.setOnClickListener {
            var  byte_data = ByteArray(4)
            byte_data[0] = 0x80.toByte()
            byte_data[1] = 0x1D
            byte_data[2] = 0x00
            byte_data[3] =
                    (byte_data[0] + byte_data[1] + byte_data[2]).toByte()
            sendData(byte_data)
        }
        deleteKey.setOnClickListener {
            val builder: AlertDialog.Builder = AlertDialog.Builder(this@MainActivity)
// 设置Dialog的标题
            builder.setTitle("警告！！！")
// 设置Dialog的消息
            builder.setMessage("您确定要删除密钥？")
// 设置确定按钮，并添加点击事件监听器
            builder.setPositiveButton("确定", DialogInterface.OnClickListener { dialog, which ->
                // 用户点击了确定按钮后的操作
//                    App.MIYAOINDEX.clear()
//                    var file = File("/data/zxy/rand_outtest1.dat")
//                    if(file.exists()){
//                        file.delete()
//                    }
                setDelete();
            })
// 设置取消按钮，并添加点击事件监听器
            builder.setNegativeButton("取消", DialogInterface.OnClickListener { dialog, which ->
                // 用户点击了取消按钮后的操作
                dialog.dismiss() // 关闭Dialog
            })
// 创建AlertDialog对象并显示
            var dialog: AlertDialog = builder.create()
            dialog.show()
        }
    }

    private fun setLTEPW(){
        var pw = et_lte.text.toString().trim()
        if(pw.length>=1) {
            var isNumeric = TextUtils.isDigitsOnly(pw)
            if(isNumeric){
                var  byte_data = ByteArray(8)
                byte_data[0]=0x80.toByte()
                byte_data[1]=0x01
                byte_data[2]=0x04
                var datas = HexFormatUtils.IntToByte(Integer.parseInt(pw))
                byte_data[3]=datas[0]
                byte_data[4]=datas[1]
                byte_data[5]=datas[2]
                byte_data[6]=datas[3]
                byte_data[7]=(byte_data[0]+byte_data[1]+byte_data[2]+byte_data[3]+byte_data[4]+byte_data[5]+byte_data[6]).toByte()
                sendData(byte_data)
            }
        }
    }

    private fun setBDPW(){
        var pw = et_beidou.text.toString().trim()
        if(pw.length>=1) {
            var isNumeric = TextUtils.isDigitsOnly(pw)
            if(isNumeric){
                var  byte_data = ByteArray(8)
                byte_data[0]=0x80.toByte()
                byte_data[1]=0x02
                byte_data[2]=0x04
                var datas = HexFormatUtils.IntToByte(Integer.parseInt(pw))
                byte_data[3]=datas[0]
                byte_data[4]=datas[1]
                byte_data[5]=datas[2]
                byte_data[6]=datas[3]
                byte_data[7]=(byte_data[0]+byte_data[1]+byte_data[2]+byte_data[3]+byte_data[4]+byte_data[5]+byte_data[6]).toByte()
                sendData(byte_data)
            }
        }
    }

    private fun setWIFIServer(){
        var pw = et_wifi_server.text.toString().trim()
        if(pw.length>1) {
            var ips = pw.split(".")
            var  byte_data = ByteArray(8)
            byte_data[0]=0x80.toByte()
            byte_data[1]=0x04
            byte_data[2]=0x04
            byte_data[3]=Integer.parseInt(ips[0]).toByte()
            byte_data[4]=Integer.parseInt(ips[1]).toByte()
            byte_data[5]=Integer.parseInt(ips[2]).toByte()
            byte_data[6]=Integer.parseInt(ips[3]).toByte()
            byte_data[7]=(byte_data[0]+byte_data[1]+byte_data[2]+byte_data[3]+byte_data[4]+byte_data[5]+byte_data[6]).toByte()
            sendData(byte_data)
        }
    }
    private fun setWIFIport(){
        var pw = et_wifi_server_port.text.toString().trim()
        if(pw.length>1) {
            var isNumeric = TextUtils.isDigitsOnly(pw)
            if(isNumeric) {
                var byte_data = ByteArray(8)
                byte_data[0] = 0x80.toByte()
                byte_data[1] = 0x05
                byte_data[2] = 0x04
                var datas = HexFormatUtils.IntToByte(Integer.parseInt(pw))
                byte_data[3]=datas[0]
                byte_data[4]=datas[1]
                byte_data[5]=datas[2]
                byte_data[6]=datas[3]
                byte_data[7] =
                    (byte_data[0] + byte_data[1] + byte_data[2] + byte_data[3] + byte_data[4] + byte_data[5] + byte_data[6]).toByte()
                sendData(byte_data)
            }
        }
    }
    private fun setMQTT_USERNAME(){
        var pw = et_lte_server_username.text.toString().trim().toByteArray()
        if(pw.size>=1) {
            var checksum = 0
            var byte_data = ByteArray( pw.size+4)
            byte_data[0] = 0x80.toByte()
            byte_data[1] = 0x16
            byte_data[2] = pw.size.toByte()
            System.arraycopy(pw, 0, byte_data, 3, pw.size)
            for (i in 0..byte_data.size-2){
                checksum+=byte_data[i]
            }
            byte_data[byte_data.size-1] = checksum.toByte()
            sendData(byte_data)
        }
    }
    private fun setMQTT_PWD(){
        var pw = et_lte_server_pwd.text.toString().trim().toByteArray()
        if(pw.size>=1) {
            var checksum = 0
            var byte_data = ByteArray( pw.size+4)
            byte_data[0] = 0x80.toByte()
            byte_data[1] = 0x17
            byte_data[2] = pw.size.toByte()
            System.arraycopy(pw, 0, byte_data, 3, pw.size)
            for (i in 0..byte_data.size-2){
                checksum+=byte_data[i]
            }
            byte_data[byte_data.size-1] = checksum.toByte()
            sendData(byte_data)
        }
    }

    private fun setMQTT_CLIENTID(){
        var pw = et_lte_server_clientID.text.toString().trim().toByteArray()
        if(pw.size>=1) {
            var checksum = 0
            var byte_data = ByteArray( pw.size+4)
            byte_data[0] = 0x80.toByte()
            byte_data[1] = 0x18
            byte_data[2] = pw.size.toByte()
            System.arraycopy(pw, 0, byte_data, 3, pw.size)
            for (i in 0..byte_data.size-2){
                checksum+=byte_data[i]
            }
            byte_data[byte_data.size-1] = checksum.toByte()
            sendData(byte_data)
        }
    }
    private fun setMQTT_SUBSCRIBE(){
        var pw = et_lte_server_subscribe.text.toString().trim().toByteArray()
        if(pw.size>=1) {
            var checksum = 0
            var byte_data = ByteArray( pw.size+4)
            byte_data[0] = 0x80.toByte()
            byte_data[1] = 0x19
            byte_data[2] = pw.size.toByte()
            System.arraycopy(pw, 0, byte_data, 3, pw.size)
            for (i in 0..byte_data.size-2){
                checksum+=byte_data[i]
            }
            byte_data[byte_data.size-1] = checksum.toByte()
            sendData(byte_data)
        }
    }
    private fun setMQTT_TOPIC(){
        var pw = et_lte_server_pushtopic.text.toString().trim().toByteArray()
        if(pw.size>=1) {
            var checksum = 0
            var byte_data = ByteArray( pw.size+4)
            byte_data[0] = 0x80.toByte()
            byte_data[1] = 0x1A
            byte_data[2] = pw.size.toByte()
            System.arraycopy(pw, 0, byte_data, 3, pw.size)
            for (i in 0..byte_data.size-2){
                checksum+=byte_data[i]
            }
            byte_data[byte_data.size-1] = checksum.toByte()
            sendData(byte_data)
        }
    }
    private fun  setMQTT_FLAG(){
        var byte_data = ByteArray(4)
        byte_data[0] = 0x80.toByte()
        if(radioGroupflag.checkedRadioButtonId==R.id.radioGroupButton15){
            byte_data[1] = 0x1B
        }else{
            byte_data[1] = 0x1C
        }
        byte_data[2] = 0x00
        byte_data[3] =
            (byte_data[0] + byte_data[1] + byte_data[2]).toByte()
        sendData(byte_data)
    }
    private fun setQUYU(){
        var byte_data = ByteArray(5)
        byte_data[0] = 0x80.toByte()
        byte_data[1] = 0x06

        if(radioGroup20.checkedRadioButtonId==R.id.radioGroupButton24){
            byte_data[2] = 0x0A
            byte_data[3] = 0x02
        }else {
            byte_data[2] = 0x09
            if (radioGroup2.checkedRadioButtonId == R.id.radioGroupButton3) {
                byte_data[3] = 0x02
            } else {
                byte_data[3] = 0x04
            }
        }
        byte_data[4] =
            (byte_data[0] + byte_data[1] + byte_data[2] + byte_data[3]).toByte()
        sendData(byte_data)
    }
    private fun  setModel(){
        var byte_data = ByteArray(5)
        byte_data[0] = 0x80.toByte()
        byte_data[1] = 0x07
        byte_data[2] = 0x01
        if(radioGroup1.checkedRadioButtonId==R.id.radioGroupButton0){
            byte_data[3] = 0x01
        }else{
            byte_data[3] = 0x00
        }
        byte_data[4] =
            (byte_data[0] + byte_data[1] + byte_data[2] + byte_data[3]).toByte()
        sendData(byte_data)
    }
    private fun setBDID(){
        var pw = et_beidou_id.text.toString().trim()
        if(pw.length>=1) {
            var isNumeric = TextUtils.isDigitsOnly(pw)
            if(isNumeric) {
                var byte_data = ByteArray(8)
                byte_data[0] = 0x80.toByte()
                byte_data[1] = 0x08
                byte_data[2] = 0x04
                var datas = HexFormatUtils.IntToByte(Integer.parseInt(pw))
                byte_data[3]=datas[0]
                byte_data[4]=datas[1]
                byte_data[5]=datas[2]
                byte_data[6]=datas[3]
                byte_data[7] =
                    (byte_data[0] + byte_data[1] + byte_data[2] + byte_data[3] + byte_data[4] + byte_data[5] + byte_data[6]).toByte()
                sendData(byte_data)
            }
        }
    }
    private fun setCLIENTID(){
        var pw = et_clent_id.text.toString().trim()
        if(pw.length>=1) {
            var isNumeric = TextUtils.isDigitsOnly(pw)
            if(isNumeric) {
                var byte_data = ByteArray(8)
                byte_data[0] = 0x80.toByte()
                byte_data[1] = 0x0C
                byte_data[2] = 0x04
                var datas = HexFormatUtils.IntToByte(Integer.parseInt(pw))
                byte_data[3]=datas[0]
                byte_data[4]=datas[1]
                byte_data[5]=datas[2]
                byte_data[6]=datas[3]
                byte_data[7] =
                    (byte_data[0] + byte_data[1] + byte_data[2] + byte_data[3] + byte_data[4] + byte_data[5] + byte_data[6]).toByte()
                sendData(byte_data)
            }
        }
    }
    private fun setJIAMI(){
        var byte_data = ByteArray(9)
        byte_data[0] = 0x80.toByte()
        byte_data[1] = 0x0E
        byte_data[2] = 0x05
        if(radioGroup3.checkedRadioButtonId==R.id.radioGroupButton5){
            byte_data[3] = 0x00
        }else{
            byte_data[3] = 0x01
        }
        byte_data[4] = 0x00
        byte_data[5] = 0x00
        byte_data[6] = 0x00
        when(wifi_client.text.toString()){
            "密钥0"->byte_data[7] = 0x00
            "密钥1"->byte_data[7] = 0x01
            "密钥2"->byte_data[7] = 0x02
            "密钥3"->byte_data[7] = 0x03
            "密钥4"->byte_data[7] = 0x04
            "密钥5"->byte_data[7] = 0x05
        }
        byte_data[8] =
                (byte_data[0] + byte_data[1] + byte_data[2] + byte_data[3] + byte_data[4] + byte_data[5] + byte_data[6]+ byte_data[7]).toByte()
        sendData(byte_data)
    }

    private fun  set4GOnOff(){
        var byte_data = ByteArray(4)
        byte_data[0] = 0x80.toByte()
        if(radioGroup4.checkedRadioButtonId==R.id.radioGroupButton7){
            byte_data[1] = 0x10
        }else{
            byte_data[1] = 0x11
        }
        byte_data[2] = 0x00
        byte_data[3] =
            (byte_data[0] + byte_data[1] + byte_data[2]).toByte()
        sendData(byte_data)
    }
    private fun  set4GLTEOnOff(){
        var byte_data = ByteArray(4)
        byte_data[0] = 0x80.toByte()
        if(radioGroup6.checkedRadioButtonId==R.id.radioGroupButton11){
            byte_data[1] = 0x12
        }else{
            byte_data[1] = 0x13
        }
        byte_data[2] = 0x00
        byte_data[3] =
            (byte_data[0] + byte_data[1] + byte_data[2]).toByte()
        sendData(byte_data)
    }
    private fun  setBDOnOff(){
        var byte_data = ByteArray(4)
        byte_data[0] = 0x80.toByte()
        if(radioGroup5.checkedRadioButtonId==R.id.radioGroupButton9){
            byte_data[1] = 0x14
        }else{
            byte_data[1] = 0x15
        }
        byte_data[2] = 0x00
        byte_data[3] =
            (byte_data[0] + byte_data[1] + byte_data[2]).toByte()
        sendData(byte_data)
    }

    private fun  setDelete(){
        var byte_data = ByteArray(5)
        byte_data[0] = 0x80.toByte()
        byte_data[1] = 0x1F
        byte_data[2] = 0x01
        byte_data[3] = 0x01
        byte_data[4] =
            (byte_data[0] + byte_data[1] + byte_data[2] + byte_data[3]).toByte()
        sendData(byte_data)
    }
    private fun refreshData() {
        initData()
        handler.postDelayed(Runnable {
            swipeRefreshLayout.isRefreshing=false
        },1500)

    }

    private fun initData(){
        var byte_data = ByteArray(5)
        byte_data[0] = 0x88.toByte()
        byte_data[1] = 0x0a
        byte_data[2] = 0x0b
        byte_data[3] = 0x0c
        byte_data[4] = 0x0d
        sendData(byte_data)
    }
    override fun onResume() {
        super.onResume()
 //       Connect.onBrodacastSend(handler)//套字节
//        init()
    }
    var onmsg = object : OnmsgListener {
        override fun onReceive(data: String) {
            if(data.equals("connected")){
                //初始化
                initData()
            }
        }

        override fun onReceiveByte(data: ByteArray) {
          //  runOnUiThread { get_data.text = HexFormatUtils.formatHexString(data) }
            Log.i("收到：",HexFormatUtils.formatHexString(data!!))
            if(data[0]==0x89.toByte()){
                var datares = ByteArray(data[1].toInt())
                System.arraycopy(data, 2, datares, 0, datares.size)
                et_lte_server_username.setText(String(datares))
            }else if(data[0]==0x89.toByte()){
                var datares = ByteArray(data[1].toInt())
                System.arraycopy(data, 2, datares, 0, datares.size)
                et_lte_server_username.setText(String(datares))
            }
            else  if(data[0]==0x8A.toByte()){
                var datares = ByteArray(data[1].toInt())
                System.arraycopy(data, 2, datares, 0, datares.size)
                et_lte_server_pwd.setText(String(datares))
            }else  if(data[0]==0x8B.toByte()){
                var datares = ByteArray(data[1].toInt())
                System.arraycopy(data, 2, datares, 0, datares.size)
                et_lte_server_clientID.setText(String(datares))
            }else  if(data[0]==0x8C.toByte()){
                var datares = ByteArray(data[1].toInt())
                System.arraycopy(data, 2, datares, 0, datares.size)
                et_lte_server_subscribe.setText(String(datares))
            }else  if(data[0]==0x8D.toByte()){
                var datares = ByteArray(data[1].toInt())
                System.arraycopy(data, 2, datares, 0, datares.size)
                et_lte_server_pushtopic.setText(String(datares))
            }else  if(data[0]==0x8E.toByte()){
              if(data[1].toInt()==0){
                  radioGroupButton15.isChecked=true
              }else{
                  radioGroupButton16.isChecked=true
              }

            }else  if(data[0]==0x8F.toByte()){
                var bat = data[1].toInt()//电池
                var LTE = data[2].toInt()
                var BD = data[3].toInt()
                var BDW = data[4].toInt()
                var LTEtxt = "/4G网络:"
                if (LTE==0){
                    LTEtxt+="不可用"
                }else{
                    LTEtxt+="可用"
                }
                var BDtxt = "/北斗区域通信:"
                if (BD==0){
                    BDtxt+="不可用"
                }else{
                    BDtxt+="可用"
                }
                var BDWtxt = "/北斗全球通信:"
                if (BDW==0){
                    BDWtxt+="不可用"
                }else{
                    BDWtxt+="可用"
                }
                var bytes = ByteArray(4)
                bytes[0]= data[5]
                bytes[1]= data[6]
                bytes[2]= data[7]
                bytes[3]= data[8]
                var lat = HexFormatUtils.bytesToLong(bytes).toDouble()/1000000
                bytes[0]= data[9]
                bytes[1]= data[10]
                bytes[2]= data[11]
                bytes[3]= data[12]
                var lng = HexFormatUtils.bytesToLong(bytes).toDouble()/1000000
                var mqtt = data[13]
                if(mqtt.toInt()==1){
                    phone_state.setText("终端状态：电量:"+bat+"%"+LTEtxt+BDtxt+BDWtxt+"longitude:"+lng+" latitude:"+lat+"   MQTT服务器:已连接")
                }else{
                    phone_state.setText("终端状态：电量:"+bat+"%"+LTEtxt+BDtxt+BDWtxt+"longitude:"+lng+" latitude:"+lat+"   MQTT服务器:已断开")
                }

            }
                else if (data[0]==0x88.toByte()){
                    var  byte_data = ByteArray(4)
                    //4g频率
                    byte_data[0]=data[1]
                    byte_data[1]=data[2]
                    byte_data[2]=data[3]
                    byte_data[3]=data[4]
                    et_lte.setText(HexFormatUtils.Byte2Int(byte_data).toString())
                    //北斗频率
                    byte_data[0]=data[5]
                    byte_data[1]=data[6]
                    byte_data[2]=data[7]
                    byte_data[3]=data[8]
                    et_beidou.setText(HexFormatUtils.Byte2Int(byte_data).toString())
                    //wifi频率
                    byte_data[0]=data[9]
                    byte_data[1]=data[10]
                    byte_data[2]=data[11]
                    byte_data[3]=data[12]
//                    et_wifi.setText(HexFormatUtils.Byte2Int(byte_data).toString())
//                    //4g地址
//                    et_lte_server.setText((data[13].toInt() and 0xff).toString()+"."+(data[14].toInt() and 0xff).toString()+"."+(data[15].toInt() and 0xff).toString()+"."+(data[16].toInt() and 0xff).toString())
                    //4g端口
                    byte_data[0]=data[17]
                    byte_data[1]=data[18]
                    byte_data[2]=data[19]
                    byte_data[3]=data[20]
//                    et_lte_server_port.setText(HexFormatUtils.Byte2Int(byte_data).toString())
                    //wifi地址
                    et_wifi_server.setText((data[21].toInt() and 0xff).toString()+"."+(data[22].toInt() and 0xff).toString()+"."+(data[23].toInt() and 0xff).toString()+"."+(data[24].toInt() and 0xff).toString())
                    //wifi 端口
                    byte_data[0]=data[25]
                    byte_data[1]=data[26]
                    byte_data[2]=data[27]
                    byte_data[3]=data[28]
                    et_wifi_server_port.setText(HexFormatUtils.Byte2Int(byte_data).toString())
                    //区域
                    if(data[29]==0x02.toByte()){
                        radioGroupButton3.isChecked=true
                    }else{
                        radioGroupButton4.isChecked=true
                    }
                    //自动
                    if(data[30]==0x00.toByte()){
                        radioGroupButton1.isChecked=true
                    }else{
                        radioGroupButton0.isChecked=true
                    }
                //北斗id
                    byte_data[0]=data[31]
                    byte_data[1]=data[32]
                    byte_data[2]=data[33]
                    byte_data[3]=data[34]
                    et_beidou_id.setText(HexFormatUtils.Byte2Int(byte_data).toString())
                    //终端id
                    byte_data[0]=data[35]
                    byte_data[1]=data[36]
                    byte_data[2]=data[37]
                    byte_data[3]=data[38]
                    et_clent_id.setText(HexFormatUtils.Byte2Int(byte_data).toString())
                    //加密
                    if(data[39]==0x00.toByte()){
                        radioGroupButton5.isChecked=true
                    }else{
                        radioGroupButton6.isChecked=true
                    }
                    //密钥
                    //4GONOFF
                    if(data[41]==0x00.toByte()){
                        radioGroupButton8.isChecked=true
                    }else{
                        radioGroupButton7.isChecked=true
                    }
                    //4G数据ONOFF
                    if(data[42]==0x00.toByte()){
                        radioGroupButton12.isChecked=true
                    }else{
                        radioGroupButton11.isChecked=true
                    }
                    //BDONOFF
                    if(data[43]==0x00.toByte()){
                        radioGroupButton10.isChecked=true
                    }else{
                        radioGroupButton9.isChecked=true
                    }
                //QUYUAUTO
                if(data[44].toInt()==10){
                    radioGroupButton24.isChecked=true
                }else{
                    radioGroupButton23.isChecked=true
                }
                }
        }

    }
    private fun init() {
        //socket
        if(MyData.isConnect){
            App.serverInt = Intent(App.context, MySocketService::class.java)
            MySocketService.onmsg=onmsg
            App.startServer()
        }
//        send_data.setOnClickListener {
//            sendData("12345678星期天".toByteArray())
//        }
    }

    private fun sendData(s: ByteArray) {
        Log.i("MainActivity",HexFormatUtils.formatHexString(s))
//        var  byte_data = ByteArray(s.size+4)
//        byte_data[0]=0x7F
//        byte_data[1]=0x7F
//        byte_data[byte_data.size-1]=0x7E
//        byte_data[byte_data.size-2]=0x7E
//        System.arraycopy(s, 0, byte_data, 2, s.size);
//        Log.i("MainActivity",HexFormatUtils.formatHexString(byte_data))
        MySocketService.socketClient.sendData(s)
    }





}