package com.zxy.t710.utils;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiManager;
import android.net.wifi.WifiNetworkSuggestion;
import android.util.Log;

import androidx.core.app.ActivityCompat;

import com.zxy.t710.App;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

public class ConnectedDevicesFetcher {

    public static String getConnectedDevicesIPs() {
     //   List<String> connectedIPs = new ArrayList<>();

        try {
            // 执行ip neigh命令
            Process process = Runtime.getRuntime().exec("ip neigh");
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));

            String line;
            while ((line = reader.readLine()) != null) {
                // 正则表达式匹配IP地址
                String ipPattern = "([0-9]{1,3}\\.){3}[0-9]{1,3}";
                java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(ipPattern);
                java.util.regex.Matcher matcher = pattern.matcher(line);

                while (matcher.find()) {
                    String ip = matcher.group();

//                    if (!ip.equals(getLocalIPAddress())) {

                    //    connectedIPs.add(ip);
                   if(PingIP(ip)) {
                       Log.i("PingIP",ip);
                       return ip;
                   }
//                    }

                }
            }
            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
public static boolean PingIP(String ip){
    try {
        // 执行ip neigh命令
        Process process = Runtime.getRuntime().exec("ping -s 56 -w 1 "+ip);
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {

            if(line.contains("ttl=64")){
                Log.i("CONNECT",ip);
                return true;
            }
        }
    }catch (Exception e){
        return false;
    }
    return false;
}
//    private static String getLocalIPAddress() {
//        try {
//            for (NetworkInterface intf : NetworkInterface.getNetworkInterfaces()) {
//                for (java.net.InetAddress addr : intf.getInetAddresses()) {
//                    if (!java.net.InetAddress.getLocalHost().equals(addr)) {
//                        return addr.getHostAddress();
//                    }
//                }
//            }
//        } catch (java.net.SocketException ex) {
//            ex.printStackTrace();
//        }
//        return null;
//    }

    public static String getIP(Context context) {
        String ip = "";
        try {

            // 判断是否是有线网络
            boolean eth0 = false;
            boolean wifi = false;
            boolean mobile = false;
            ConnectivityManager manager = (ConnectivityManager) context
                    .getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo networkInfo = manager.getActiveNetworkInfo();
            if (networkInfo != null && networkInfo.isConnected()) {
                String type = networkInfo.getTypeName();
                if (type.equalsIgnoreCase("Ethernet")) {
                    eth0 = true;
                } else if (type.equalsIgnoreCase("WIFI")) {
                    wifi = true;
                } else if (type.equalsIgnoreCase("MOBILE")) {
                    mobile = true;
                }
            }

            // 在有些设备上wifi和有线同时存在，获得的ip会有两个
            Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces();
            if (en == null) {
                return ip;
            }
            while (en.hasMoreElements()) {
                NetworkInterface element = en.nextElement();
                Enumeration<InetAddress> inetAddresses = element.getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress inetAddress = inetAddresses.nextElement();
                    if (!inetAddress.isLoopbackAddress() && (inetAddress instanceof Inet4Address)) {
                        ip = inetAddress.getHostAddress().toString();
                        if (eth0) {
                            if (element.getDisplayName().equals("eth0")) {
                                return ip;
                            }
                        } else if (wifi) {
                            if (element.getDisplayName().equals("wlan0")) {
                                return ip;
                            }
                        } else if (mobile) {
                            return ip;
                        }
                        break;
                    }
                }
            }
        } catch (SocketException ex) {
            ex.printStackTrace();
        }
        return ip;
    }
}