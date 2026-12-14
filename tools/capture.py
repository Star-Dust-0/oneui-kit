#!/usr/bin/env python3
"""Captures the demo screen in light and dark, plus the dialog and the scrolled title fold.

Writes PNGs to evidence/ and evidence/crash.txt, which holds only this app's crash buffer so an
unrelated system app crashing on the emulator does not fail the run.
"""
import os
import re
import subprocess
import sys
import time

PKG = "dev.oneui.demo"
LAUNCH = PKG + "/.MainActivity"
OUT = "evidence"
APK = os.environ.get("APK_PATH", "demo-debug.apk")
DIALOG_BUTTONS = ("Wait", "Close app", "OK", "Allow")


def adb(*args, binary=False):
    return subprocess.run(("adb",) + args, capture_output=True, text=not binary, check=False)


def shell(command):
    return adb("shell", command)


def shot(name, tries=4):
    """Captures the screen, never over a system dialog: an ANR sheet dims the whole frame and
    covers the very thing the capture is for."""
    for attempt in range(tries):
        dismiss_system_dialogs()
        if focused_package():
            break
        print("another window is in front before", name, "attempt", attempt + 1, flush=True)
        time.sleep(3)
    else:
        print("capturing", name, "while the app is not in front", flush=True)
    path = os.path.join(OUT, name + ".png")
    data = adb("exec-out", "screencap", "-p", binary=True).stdout or b""
    with open(path, "wb") as handle:
        handle.write(data)
    print("captured", name, len(data), "bytes", flush=True)
    dump_ui_text(name)


def dump_ui_text(tag):
    """Saves the uiautomator tree beside the frame: the bounds in it are the only way to tell a
    wrong token from a box that something else stretched."""
    xml = dump_ui()
    path = os.path.join(OUT, "ui-" + tag + ".xml")
    with open(path, "w") as handle:
        handle.write(xml)
    lines = []
    for match in re.finditer(r'text="([^"]*)"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"', xml):
        text, x1, y1, x2, y2 = match.group(1), *(int(v) for v in match.groups()[1:])
        if text:
            lines.append(f"{text!r} bounds=[{x1},{y1}][{x2},{y2}] h={y2 - y1}px w={x2 - x1}px")
    with open(os.path.join(OUT, "ui-" + tag + ".txt"), "w") as handle:
        handle.write("\n".join(lines) + "\n")
    print("ui dump", tag, len(lines), "labelled nodes", flush=True)


def set_night(enabled):
    shell("cmd uimode night " + ("yes" if enabled else "no"))
    time.sleep(3)


def dump_ui():
    shell("uiautomator dump /sdcard/ui.xml")
    return shell("cat /sdcard/ui.xml").stdout or ""


def tap(x, y, pause=1.5):
    shell("input tap %d %d" % (int(x), int(y)))
    time.sleep(pause)


def dismiss_system_dialogs():
    """Taps away launcher ANR and permission dialogs so they never land in a capture."""
    for _ in range(4):
        xml = dump_ui()
        hit = None
        for label in DIALOG_BUTTONS:
            match = re.search(
                r'text="%s"[^>]*bounds="\[(\d+),(\d+)\]\[(\d+),(\d+)\]"' % re.escape(label), xml)
            if match:
                x1, y1, x2, y2 = (int(v) for v in match.groups())
                hit = ((x1 + x2) / 2, (y1 + y2) / 2)
                break
        if hit is None:
            return
        print("dismissing a system dialog", flush=True)
        tap(*hit)


def focused_package():
    """Only the current focus counts: mFocusedApp still names our app while a dialog sits on
    top of it, which is how an ANR sheet ends up inside a screenshot."""
    out = shell("dumpsys window windows | grep -m1 mCurrentFocus").stdout or ""
    return PKG in out


def restart(dialog=False):
    shell("am force-stop " + PKG)
    time.sleep(1)
    if dialog:
        shell("am start -n " + LAUNCH + " --ez demo_dialog true")
    else:
        shell("am start -n " + LAUNCH)
    time.sleep(5)
    dismiss_system_dialogs()
    time.sleep(1)
    print("app focused:", focused_package(), flush=True)


def write_crash_log():
    raw = adb("logcat", "-b", "crash", "-d", binary=True).stdout or b""
    text = raw.decode("utf-8", "replace")
    mine = [line for line in text.splitlines() if PKG in line]
    with open(os.path.join(OUT, "crash.txt"), "w") as handle:
        handle.write("\n".join(mine))
    print("crash lines for this app:", len(mine), flush=True)


def main():
    os.makedirs(OUT, exist_ok=True)
    print(adb("devices").stdout, flush=True)
    adb("install", "-r", APK)

    # Let the launcher finish starting so it does not raise an ANR dialog over the captures.
    shell("input keyevent KEYCODE_HOME")
    time.sleep(20)
    dismiss_system_dialogs()

    for dark in (False, True):
        mode = "dark" if dark else "light"
        set_night(dark)
        restart()
        shot("demo-" + mode)
        shell("input swipe 540 1600 540 700 300")
        time.sleep(2)
        dismiss_system_dialogs()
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
