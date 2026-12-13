# ✨ DeltaSave

> *"The power of saving shines within you..."*

**DeltaSave** is a DELTARUNE-inspired checkpoint save system for Minecraft servers. Place sacred save blocks across your world, let players preserve their progress, roll back mistakes, and carry their adventure forward — all wrapped in a sleek, themed GUI experience.

---

## 💾 Installation

1. Download the latest .jar file
2. Drop the downloaded .jar into your server's `plugins/` directory.
3. Restart your server to generate necessary configuration files. If you're updating from a previous version, delete the old config.yml to generate the fresh version with new options.
4. Customize `config.yml` to your liking and restart your server again.

---

## 🏃‍♂️ Quick Start

1. Install the plugin using the [installation instructions](#-installation).
2. Give yourself some save blocks using `/givesaveblock "<locname>" <chapter>`.
3. Scatter the save blocks around your RPG map.
4. Ask your friends to play your RPG game!

---

## 🌟 Features

### 💾 Checkpoint Save System
The heart of DeltaSave — a full-state save and load system that captures everything:

* 📍 **Location** — World, coordinates, and rotation
* ❤️ **Health & Food** — Including max health and saturation
* 🎒 **Full Inventory** — All 36 slots plus armor
* 🧪 **Potion Effects** — Every active effect preserved
* 🎮 **Gamemode** — Saved and restored seamlessly
* ⏱️ **Playtime** — Accumulated across all sessions

### 🔮 Save Blocks
Admins can craft unique save blocks tied to a **location name** and **chapter**. Players interact with these beacons to open the Save Menu — no commands needed. Save blocks are automatically scanned and unregistered if ever destroyed, keeping your world clean.

> Standing on a save block? You might receive a message from the save gods.

### 📌 Predictable Load Locations
By default, loading puts players back exactly where they saved. To send everyone who saves at a save block to one fixed spot instead, stand there and run `/setloadloc "<Name>"` with the block's location name. It applies to every save block with that name, including saves already made there. `/save` and `/invissave` always keep the exact location.

### 🧱 Block Change Rollback
DeltaSave tracks every block placed and broken since the last save — held in memory for zero-lag gameplay. On `/load`, those changes are **non-destructively rolled back**, undoing only what happened after the last checkpoint. Intentional world changes stay safe on disk.

### 📦 Chapter-Based Storage
Every save block is assigned a chapter. The higher the chapter, the more storage pages a player unlocks — **18 slots per chapter**, scaling infinitely. Storage persists across sessions and server restarts.

### 🖥️ GUI Interface
A beautiful, DELTARUNE-styled inventory GUI accessible from any save block:

| Menu | Description |
|---|---|
| **SAVE** | Save your current state and close the menu |
| **CHECK** | View your health, location, playtime, and block stats |
| **STORAGE** | Access your chapter-scaled persistent storage |
| **DELETE SAVE** | Two-step deletion with timed confirmation |

### 🔄 Auto Join & Respawn
* Players who rejoin are **automatically loaded** to their last checkpoint
* On death, players **respawn at their last save** — no manual intervention needed
* New players with no save are teleported to the configurable **default spawn**

---

## 📜 Commands

| Command | Usage | Description | Example |
|---|---|---|---|
| `/save` | `/save <player>` | 💾 Save your (or another player's) game state | `/save HideSun1372` |
| `/invissave` | `/invissave <player>` | 🤫 Save a player's game without them noticing (works from console and command blocks) | `/invissave HideSun1372` |
| `/load` | `/load <player>` | 📂 Load from last checkpoint and roll back unsaved changes | `/load HideSun1372` |
| `/deletesave` | `/deletesave <player>` | 🗑️ Delete a save file (double-confirm for self) | `/deletesave HideSun1372` |
| `/saveinfo` | `/saveinfo <player>` | 🔍 View detailed save data — location, health, playtime, blocks | `/saveinfo HideSun1372` |
| `/storage` | `/storage <player>` | 📦 Open a player's persistent storage inventory on their screen | `/storage HideSun1372` |
| `/givesaveblock` | `/givesaveblock "<locname>" <chapter> <opt: player>` | 🔮 Create a named save block beacon item | `/givesaveblock "Ice Realm - Beginning" 2 HideSun1372`
| `/setdefaultspawn` | `/setdefaultspawn` | 🌍 Set the server's default spawn from your current position | `/setdefaultspawn` |
| `/setloadloc` | `/setloadloc "<locname>"` | 📌 Set where players load after saving at the named save block | `/setloadloc "Ice Realm - Beginning"` |
| `/togglebeacongui` | `/togglebeacongui` | 🚫 Toggle blocking of the vanilla beacon GUI | `/togglebeacongui` |
| `/scannow` | `/scannow` | 🔎 Instantly scan for and unregister missing save blocks | `/scannow`

---

## 🔌 Developer API

Other plugins can silently save a player's game, for example when a boss fight starts. Add `depend: [DeltaSave]` (or `softdepend`) to your `plugin.yml`, then call this from the main server thread:

```java
DeltaSavePlugin deltaSave = DeltaSavePlugin.getPlugin(DeltaSavePlugin.class);
boolean saved = deltaSave.invisSave(player);
```

No message or sound is sent, and the player is not healed on the spot. The save records full health and hunger, so loading it restores both. It returns `false` if the player is offline or dead, or if the save file couldn't be written.

---

## ⚙️ Configuration

`config.yml` gives you full control over DeltaSave's behavior:

```yaml
prefix: "§6[SAVE] §r"               # Chat message prefix
block-beacon-gui: true              # Block vanilla beacon GUI on right-click
scan-interval: 1200                 # Save block integrity scan frequency (ticks)
beacon-message-cooldown: 140        # Cooldown between motivational messages (ticks)
delete-confirm-timeout-gui: 160     # GUI delete confirmation window (ticks)
delete-confirm-timeout-command: 160 # Command delete confirmation window (ticks)
```

Fully customize every **message**, **sound effect**, and **beacon flavor text** straight from the config.

---

## 🔐 Permissions

| Permission | Description                                                             |
|---|---|
| `deltasave.admin` | Allows DeltaSave commands to be used instead of just using save blocks. |

### Server Operators will automatically get `deltasave.admin` permission until revoked.

---

## 📂 Data Storage

| File | Contents |
|---|---|
| `saves/<uuid>.yml` | Full player save state |
| `storage/<uuid>.yml` | Chapter-scaled persistent item storage |
| `saveblocks.yml` | Registry of all placed save block locations |
| `loadlocations.yml` | Load locations and the save block names handed out |

---

## 🔗 Dependencies

Nothing. **DeltaSave is a standalone plugin.**

However, for permissions control, it would be beneficial to add permissions plugins such as [**LuckPerms**](https://luckperms.net/) or [**UltraPermissions**](https://ultrapermissions.com/).

---

## 🛠️ Compatibility

* **Minecraft API:** `1.21.4`
* **Latest Plugin Version:** `1.5`

---

* Built with **DETERMINATION**.

*Disclaimer: DeltaSave is an independent fan-made plugin. It is not affiliated, endorsed by, or associated with Toby Fox and the DELTARUNE team in any way.*
