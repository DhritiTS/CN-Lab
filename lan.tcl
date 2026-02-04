set ns [new Simulator]

$ns color 1 Blue 
$ns color 2 Red 

set ntrace [open main.tr w]
$ns trace-all $ntrace
set namfile [open main.nam w]
$ns namtrace-all $namfile 

set winFile0 [open WinFile0 w]
set winFile1 [open WinFile1 w]

proc Finish {} {
    global ns ntrace namfile 
    $ns flush-trace 
    close $ntrace 
    close $namfile 
    exec nam main.nam &
    exec xgraph WinFile0 WinFile1 & 
    exit 0 
}

proc PlotWindow {tcpSource file} {
    global ns
    set time 0.1 
    set now [$ns now]
    set cwnd [$tcpSource set cwnd_]
    puts $file "$now $cwnd"
    $ns at [expr $now+$time] "PlotWindow $tcpSource $file"
}

set n0 [$ns node]
set n1 [$ns node]
set n2 [$ns node]
set n3 [$ns node]
set n4 [$ns node]
set n5 [$ns node]

$ns duplex-link $n0 $n2 2Mb 10ms DropTail
$ns duplex-link $n1 $n2 2Mb 10ms DropTail
$ns duplex-link $n2 $n3 1Mb 100ms DropTail

set lan [$ns newLan "$n3 $n4 $n5"05.Mb 40ms LL Queue/DropTail MAC/802_3 Channel]

$ns queue-limit $n2 $n3 20 

set tcp0 [new Agent/TCP]
$ns attach-agent $n0 $tcp0 
set sink0 [new Agent/TCPSink]
$ns attach-agent $n4 $sink0
$ns connect $tcp0 $sink0 
$tcp0 set class_ 1
$tcp0 set packetSize_ 1000
$tcp0 set window_ 8000

set tcp1 [new Agent/TCP]
$ns attach-agent $n5 $tcp1
set sink0 [new Sgent/TCPSink]
$ns attach-agent $n1 $sink0 
$ns connect $tcp1 $sink1 
$tcp1 set class_ 2
$tcp1 set packetSize_ 1000
$tcp1 set window_ 8000

set ftp0 [new Application/FTP]
$ftp0 attach-agent $tcp0 
set ftp1 [new Application/FTP]
$ftp1 attach-agent $tcp1 

$ns at 0.1 "$ftp0 start"
$ns at 0.1 "PlotWindow $tcp0 $winFile0"
$ns at 0.5 "$ftp1 start"
$ns at 0.5 "PlotWindow $tcp1 $winFile1"
$ns at 25.0 "$ftp0 stop"
$ns at 25.1 "$ftp1 stop"
$ns at 25.2 "Finish"

$ns run 