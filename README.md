# Advanced Stopwatch

A desktop stopwatch with lap times, written in Java with Swing. An early project for practising object-oriented programming and event handling.

<img src=".github/screenshot.png" alt="The stopwatch with three laps recorded" width="380">

## What it does

- Start, stop, continue and reset
- Shows hours, minutes, seconds and milliseconds
- Records laps in a scrolling list

## How it works

A Swing `Timer` refreshes the display every 10 milliseconds. The elapsed time is always worked out from the system clock rather than by counting ticks, so a slow refresh never makes the stopwatch drift.

## Run it

You need Java 11 or newer.

```bash
git clone https://github.com/Owentech-beep/AdvancedStopWatch.git
cd AdvancedStopWatch
java src/AdvancedStopWatch.java
```

## Ideas for later

Countdown timer, exporting laps, keyboard shortcuts and a dark theme.

Released under the MIT License.

---

Built by **[Owen Makhuwila](https://github.com/Owentech-beep)** · [Portfolio](https://owentech-official-portfolio.vercel.app) · [LinkedIn](https://www.linkedin.com/in/owen-makhuwila-3772a5428/)
