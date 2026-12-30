# Longsword Plugin — Minecraft 1.21.1 (Paper)

A Paper plugin that adds a **Longsword**: an iron sword with +1 block reach and
area-of-effect knockback on hit.

---

## Features

| Feature | Detail |
|---|---|
| Extra reach | +1 block beyond vanilla melee |
| AOE knockback | Pushes mobs within 2.5 blocks of your target |
| Craftable | See recipe below |
| Give command | `/longsword` (op only) |

---

## Crafting Recipe

```
[ ] [I] [ ]
[I] [S] [I]
[ ] [S] [ ]
```

`I` = Iron Ingot · `S` = Stick

---

## Build

Requires **Java 21** and **Maven**.

```bash
cd longsword-plugin
mvn package
```

The compiled `.jar` lands in `target/longsword-1.0.0.jar`.
Drop it into your server's `plugins/` folder and restart.

---

## Permissions

| Node | Default | Description |
|---|---|---|
| `longsword.give` | op | Use `/longsword` to get the item |
