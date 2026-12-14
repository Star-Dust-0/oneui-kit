#!/usr/bin/env python3
"""Captures the demo screen in light and dark, plus the dialog and the scrolled title fold.

Writes PNGs to evidence/ and evidence/crash.txt, which holds only this app's crash buffer so an
unrelated system app crashing on the emulator does not fail the run.
"""
import os
import subprocess
import sys
import time

PKG = "dev.oneui.demo"
LAUNCH = PKG + "/.MainActivity"
OUT = "evidence"
APK = os.environ.get("APK_PATH", "demo-debug.apk")


def adb(*args, binary=False):
    return subprocess.run(("adb",) + args, capture_output=True, text=not binary, check=False)


def shell(command):
    return adb("shell", command)


def shot(name):
    path = os.path.join(OUT, name + ".png")
    data = adb("exec-out", "screencap", "-p", binary=True).stdout or b""
    with open(path, "wb") as handle:
        handle.write(data)
    print("captured", name, len(data), "bytes", flush=True)


def set_night(enabled):
    shell("cmd uimode night " + ("yes" if enabled else "no"))
    time.sleep(3)


def restart(dialog=False):
    shell("am force-stop " + PKG)
    time.sleep(1)
    if dialog:
        shell("am start -n " + LAUNCH + " --ez demo_dialog true")
    else:
        shell("am start -n " + LAUNCH)
    time.sleep(6)


def write_crash_log():
    raw = adb("logcat", "-b", "crash", "-d", binary=True).stdout or b""
    text = raw.decode("utf-8", "replace")
    mine = [line for line in text.splitlines() if PKG in line]
    path = os.path.join(OUT, "crash.txt")
    with open(path, "w") as handle:
        handle.write("\n".join(mine))
    print("crash lines for this app:", len(mine), flush=True)


def main():
    os.makedirs(OUT, exist_ok=True)
    print(adb("devices").stdout, flush=True)
    adb("install", "-r", APK)

    for dark in (False, True):
        mode = "dark" if dark else "light"
        set_night(dark)
        restart()
        shot("demo-" + mode)
        shell("input swipe 540 1600 540 700 300")
        time.sleep(2)
        shot("demo-scrolled-" + mode)
        restart(dialog=True)
        shot("demo-dialog-" + mode)

    write_crash_log()
    set_night(False)
    print("done", flush=True)


if __name__ == "__main__":
    try:
        main()
    except Exception as error:  # noqa: BLE001
        print("capture failed:", error, file=sys.stderr, flush=True)
        raise
