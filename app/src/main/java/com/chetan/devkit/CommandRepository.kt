package com.chetan.devkit

object CommandRepository {
    val categories = listOf("All", "Linux", "ADB", "Git", "Network", "Kali", "Termux")

    val commands: List<Command> = listOf(
        Command(1, "Linux", "List files with details", "Shows permissions, size, owner and timestamps in long format.", "ls -lah"),
        Command(2, "Linux", "Find file by name", "Searches current directory tree for a file matching the pattern.", "find . -iname \"*.apk\""),
        Command(3, "Linux", "Disk usage of folders", "Displays human-readable size of top folders.", "du -sh * | sort -hr | head"),
        Command(4, "Linux", "Kill process by name", "Finds and terminates all processes matching a name.", "pkill -f process_name"),
        Command(5, "Linux", "Check open ports", "Lists listening TCP/UDP sockets with process info.", "ss -tulpn"),
        Command(6, "Linux", "Watch file changes", "Live-refreshes output of a command every 2 seconds.", "watch -n 2 free -h"),
        Command(7, "ADB", "List connected devices", "Shows all attached Android devices and emulators.", "adb devices"),
        Command(8, "ADB", "Install APK with replace", "Installs or updates an APK keeping existing data.", "adb install -r app.apk"),
        Command(9, "ADB", "Capture screenshot", "Takes a screenshot and saves it to SD card.", "adb exec-out screencap -p > screen.png"),
        Command(10, "ADB", "Record screen video", "Records device display for 30 seconds.", "adb shell screenrecord --time-limit 30 /sdcard/demo.mp4"),
        Command(11, "ADB", "Clear app data", "Resets a package's data and cache.", "adb shell pm clear com.package.name"),
        Command(12, "ADB", "List installed packages", "Finds installed packages matching a keyword.", "adb shell pm list packages | grep keyword"),
        Command(13, "Git", "Check repository status", "Shows modified, staged and untracked files.", "git status -sb"),
        Command(14, "Git", "View commit history graph", "Compact one-line history with branch graph.", "git log --oneline --graph --decorate -15"),
        Command(15, "Git", "Undo last commit keeping changes", "Moves HEAD back one commit and keeps work in staging.", "git reset --soft HEAD~1"),
        Command(16, "Git", "Push new branch to remote", "Publishes local branch and tracks remote origin.", "git push -u origin main"),
        Command(17, "Git", "Stash uncommitted changes", "Saves current changes temporarily and includes untracked files.", "git stash push -u -m \"wip\""),
        Command(18, "Network", "Check public IP", "Fetches your external IP address in plain text.", "curl -s ifconfig.me"),
        Command(19, "Network", "DNS lookup details", "Queries DNS records for a domain.", "dig example.com +short"),
        Command(20, "Network", "Trace network route", "Traces hops from device to destination host.", "traceroute -n example.com"),
        Command(21, "Network", "Test local port connectivity", "Checks if a remote TCP port is open.", "nc -zv host 443"),
        Command(22, "Network", "Capture packets on interface", "Quick tcpdump capture to a pcap file.", "tcpdump -i any -w capture.pcap"),
        Command(23, "Kali", "Start NetHunter chroot", "Launches the Kali chroot session with boot script.", "bootkali"),
        Command(24, "Kali", "Update package lists", "Refreshes apt repositories before installing tools.", "apt update && apt upgrade -y"),
        Command(25, "Kali", "Start Metasploit console", "Initializes msfconsole database and console.", "msfconsole -q"),
        Command(26, "Kali", "Nmap quick service scan", "Detects open ports and service versions on target.", "nmap -sV -T4 target_ip"),
        Command(27, "Kali", "Start Burp Suite", "Launches Burp proxy for local testing.", "burpsuite &"),
        Command(28, "Kali", "Check interface status", "Shows wireless interfaces and monitor mode status.", "iwconfig"),
        Command(29, "Termux", "Grant storage permission", "Allows Termux to access shared storage.", "termux-setup-storage"),
        Command(30, "Termux", "Update Termux packages", "Upgrades all installed Termux packages.", "pkg update && pkg upgrade -y"),
        Command(31, "Termux", "Install common tools", "Installs git, curl, wget, python and openssh.", "pkg install git curl wget python openssh -y"),
        Command(32, "Termux", "Start SSH server", "Runs sshd on port 8022 for remote shell.", "sshd")
    )
}
