package com.netauth.model;

public class Device {
private String name;
private String ip;
private String mac;

public Device(String name, String ip, String mac){
this.name=name;
this.ip=ip;
this.mac=mac;
}

public String getName(){return name;}
public String getIp(){return ip;}
public String getMac(){return mac;}
}
