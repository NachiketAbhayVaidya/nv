CN practical examination — Java 11+
All socket programs use localhost. Start server in terminal 1, then client in terminal 2. Commands are relative to the indicated folder.
Wireshark: capture on loopback (Npcap loopback on Windows), filter tcp.port or udp.port by the port listed below. For physical peer-to-peer capture, replace localhost with the server LAN IP and allow the port through the firewall. No actual Packet Tracer or Wireshark captures are included.

Q1_Line_Encoding: Parts a-c. Input 1010; unipolar output 1 0 1 0. Levels are textual; Manchester uses 1=low-high; differential uses transition at start for 0.
  cd Q1_Line_Encoding
  javac LineEncoding.java
  java LineEncoding

Q2 (a,b): no Java required. Connect 2–4 PCs to a switch with straight-through cables; assign 192.168.1.10–13/24. For wireless use an AP with matching SSID/security. Ping peers. Run ping, pathping, ipconfig /all (or ifconfig), arp -a, netstat -an, nbtstat -n, nslookup example.com, route print (or ip route), tracert (or traceroute), nmap on your own lab subnet. In Packet Tracer assign switch ports using interface fa0/1, switchport mode access, switchport access vlan 1; repeat for other ports. Configure router interface with ip address 192.168.1.1 255.255.255.0 and no shutdown; set PC gateways accordingly.

Q3_Hamming: Even parity, single-bit correction. Input 1000001 then 3; syndrome 3.
  cd Q3_Hamming
  javac Hamming.java
  java Hamming

Q4_CRC: CRC detects errors; correction is only a unique single-bit candidate, otherwise retransmit. Example data 1101, generator 1011, codeword 1101001.
  cd Q4_CRC
  javac CRC.java
  java CRC

Q5_One_Bit_ARQ: UDP simulation; enter 6 frames. Frame 1 is deliberately lost once; timeout triggers retransmission. Window is 1 or 4. (port 3305)
  Terminal 1: cd Q5_One_Bit_ARQ/server
  javac Server.java
  java Server
  Terminal 2: cd Q5_One_Bit_ARQ/client
  javac Client.java
  java Client

Q6_Go_Back_N: UDP simulation; enter 6 frames. Frame 1 is deliberately lost once; timeout triggers retransmission. Window is 1 or 4. (port 3306)
  Terminal 1: cd Q6_Go_Back_N/server
  javac Server.java
  java Server
  Terminal 2: cd Q6_Go_Back_N/client
  javac Client.java
  java Client

Q7_Selective_Repeat: UDP simulation; enter 6 frames. Frame 1 is deliberately lost once; timeout triggers retransmission. Window is 1 or 4. (port 3307)
  Terminal 1: cd Q7_Selective_Repeat/server
  javac Server.java
  java Server
  Terminal 2: cd Q7_Selective_Repeat/client
  javac Client.java
  java Client

Q8 OSPFv2 and Q9 RIP: Packet Tracer only. Use two routers with LANs 192.168.1.0/24 and 192.168.2.0/24 and transit 10.0.0.0/30. Assign router LAN .1 and transit 10.0.0.1/2; enable interfaces. OSPF: router ospf 1; network 10.0.0.0 0.0.0.3 area 0; network 192.168.X.0 0.0.0.255 area 0. RIP: router rip; version 2; no auto-summary; network 10.0.0.0; network 192.168.X.0. Replace X with local LAN number. Verify show ip route, show ip ospf neighbor (OSPF), and ping remote PC.

Q10_TCP/a_Hello: Client enters Hello; server replies Hello. (port 3310)
  Terminal 1: cd Q10_TCP/a_Hello/server
  javac Server.java
  java Server
  Terminal 2: cd Q10_TCP/a_Hello/client
  javac Client.java
  java Client

Q10_TCP/b_File_Transfer: Enter path to an existing file of the requested type; server saves received_FILENAME. (port 3311)
  Terminal 1: cd Q10_TCP/b_File_Transfer/server
  javac Server.java
  java Server
  Terminal 2: cd Q10_TCP/b_File_Transfer/client
  javac Client.java
  java Client

Q12_TCP_Media/a_Audio: Enter path to an existing file of the requested type; server saves received_FILENAME. (port 3314)
  Terminal 1: cd Q12_TCP_Media/a_Audio/server
  javac Server.java
  java Server
  Terminal 2: cd Q12_TCP_Media/a_Audio/client
  javac Client.java
  java Client

Q12_TCP_Media/b_Video: Enter path to an existing file of the requested type; server saves received_FILENAME. (port 3315)
  Terminal 1: cd Q12_TCP_Media/b_Video/server
  javac Server.java
  java Server
  Terminal 2: cd Q12_TCP_Media/b_Video/client
  javac Client.java
  java Client

Q11_TCP_Calculator/a_Arithmetic: Input 8, +, 2; result 10.0. (port 3312)
  Terminal 1: cd Q11_TCP_Calculator/a_Arithmetic/server
  javac Server.java
  java Server
  Terminal 2: cd Q11_TCP_Calculator/a_Arithmetic/client
  javac Client.java
  java Client

Q11_TCP_Calculator/b_Trigonometry: Input sin, 30; result approximately 0.5. (port 3313)
  Terminal 1: cd Q11_TCP_Calculator/b_Trigonometry/server
  javac Server.java
  java Server
  Terminal 2: cd Q11_TCP_Calculator/b_Trigonometry/client
  javac Client.java
  java Client

Q13_UDP_File_Transfer: Enter four existing paths in order: script, text, audio, video. Uses acknowledged 1024-byte chunks. (port 3316)
  Terminal 1: cd Q13_UDP_File_Transfer/server
  javac Server.java
  java Server
  Terminal 2: cd Q13_UDP_File_Transfer/client
  javac Client.java
  java Client

Q14: Wireshark practical only. Capture ping and TCP/UDP experiments; expand Ethernet II (MAC addresses, EtherType), IPv4 (addresses, TTL, protocol), TCP (ports, sequence, ACK, flags), UDP (ports, length, checksum). Repeat on wired and wireless interfaces; wireless link headers depend on capture mode.
Q15: Packet Tracer only. Split 192.168.1.0/24 into /26 networks .0, .64, .128, .192; usable ranges .1–.62, .65–.126, .129–.190, .193–.254. Configure router interfaces and PCs with mask 255.255.255.192 and appropriate gateways; verify same-subnet and routed pings.

Q16_DNS_Optional: Optional: PDF excludes Q16. DNS returns hostnames, not full URLs. Input localhost; output loopback address.
  cd Q16_DNS_Optional
  javac DNSLookup.java
  java DNSLookup

Q17_Packet_Analysis: Wireshark: select Ethernet II packet, copy bytes as hex stream, paste one line. Supports untagged Ethernet II and IPv4 TCP/UDP. Example 00112233445566778899aabb08004500001c0000000040110000c0a80101c0a8010204d2003500080000 gives UDP ports 1234 and 53.
  cd Q17_Packet_Analysis
  javac PacketAnalysis.java
  java PacketAnalysis

Q18_TCP_Chat: Two-peer full-duplex chat with sender thread and main receiver. Type hello on either side; exit ends chat. (port 3318)
  Terminal 1: cd Q18_TCP_Chat/server
  javac Server.java
  java Server
  Terminal 2: cd Q18_TCP_Chat/client
  javac Client.java
  java Client

Q19_UDP_Chat: Two-peer threaded UDP chat; client listens on 3320. Start both before typing. Type exit to quit. (port 3319)
  Terminal 1: cd Q19_UDP_Chat/server
  javac Server.java
  java Server
  Terminal 2: cd Q19_UDP_Chat/client
  javac Client.java
  java Client

Validation: all 29 Java source files individually compiled with javac --release 11. No Java comments. Runtime and external lab captures are not comprehensively tested.

Student-style revision: simple variable names, direct socket setup and explicit closing for basic TCP exercises. Sliding window programs have separate logic for each protocol. More complex programs retain helper methods where needed. All 29 files compile with javac --release 11; no source comments.
