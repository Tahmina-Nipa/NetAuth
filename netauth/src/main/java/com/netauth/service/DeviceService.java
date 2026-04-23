package com.netauth.service;

import com.netauth.model.Device;
import java.util.*;

public class DeviceService {
private static List<Device> devices = new ArrayList<>();

public static void add(Device d){devices.add(d);}
public static List<Device> getAll(){return devices;}
}
