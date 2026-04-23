package com.netauth.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/subnet")
    public String subnet() {
        return "subnet";
    }

    // 👉 এইখানে method বসবে (class এর ভিতরে)
    @PostMapping("/calculate")
    public String calculate(@RequestParam String ip, Model model) {

        try {
            String[] parts = ip.split("/");
            String ipAddr = parts[0];
            int prefix = Integer.parseInt(parts[1]);

            String[] octets = ipAddr.split("\\.");
            int ipInt = (Integer.parseInt(octets[0]) << 24) |
                    (Integer.parseInt(octets[1]) << 16) |
                    (Integer.parseInt(octets[2]) << 8)  |
                    Integer.parseInt(octets[3]);

            int mask = -1 << (32 - prefix);

            int network = ipInt & mask;
            int broadcast = network | ~mask;

            String networkIP = String.format("%d.%d.%d.%d",
                    (network >> 24) & 0xFF,
                    (network >> 16) & 0xFF,
                    (network >> 8) & 0xFF,
                    network & 0xFF);

            String broadcastIP = String.format("%d.%d.%d.%d",
                    (broadcast >> 24) & 0xFF,
                    (broadcast >> 16) & 0xFF,
                    (broadcast >> 8) & 0xFF,
                    broadcast & 0xFF);

            String result = "Network IP: " + networkIP +
                    " | Broadcast IP: " + broadcastIP;

            model.addAttribute("result", result);

        } catch (Exception e) {
            model.addAttribute("result", "Invalid Input!");
        }

        return "subnet";
    }
}