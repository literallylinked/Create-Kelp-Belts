# Create: Kelp & Belts

Never spend hours searching for an ocean just to start your first Create contraption! **Create: Kelp & Belts** is a lightweight, data-driven Create addon that adds balanced, progression-friendly ways to craft and automate **Kelp**, **Dried Kelp**, and **Mechanical Belts** from early-game foraging to late-game Create factories.

Works out of the box with **JEI**, **REI**, and **EMI**, and includes built-in optional recipes for **Farmer's Delight**.

---

## Supported Versions & Loaders

| Minecraft Version | NeoForge | Forge | Fabric | Quilt |
| :--- | :---: | :---: | :---: | :---: |
| **1.21.1** | ✅ | — | ✅ | ✅ |
| **1.20.1** | N/A | ✅ | ✅ | ✅ |
| **1.19.2** | N/A | ✅ | ✅ | ✅ |
| **1.18.2** | N/A | ✅ | ✅ | ✅ |

---

## Recipes Added

### 🌿 Kelp (`minecraft:kelp`)

| Method | Ingredients | Output |
| :--- | :--- | :--- |
| **Crafting Grid** | `2x Seagrass` + `1x Green Dye` | `4x Kelp` |
| **Mechanical Mixer** | `2x Seagrass` + `1x Bone Meal` + `250 mB Water` | `8x Kelp` |
| **Bulk Washing** | `1x Vine` | `2x Kelp` |
| **Bulk Washing** | `1x Dried Kelp Block` | `9x Kelp` |
| **Basin Compacting** | `4x Leaves` + `250 mB Water` | `4x Kelp` |
| **Millstone** | `1x Moss Block` | `2x Kelp` (+50% chance for `1x Kelp`) |
| **Deployer** | `1x Seagrass` + `1x Bone Meal` | `3x Kelp` |
| **Bulk Haunting** | `1x Sugar Cane` | `2x Kelp` |

---

### 🍂 Dried Kelp (`minecraft:dried_kelp`)

| Method | Ingredients | Output |
| :--- | :--- | :--- |
| **Crafting Grid** | `2x Dead Bush` | `2x Dried Kelp` |
| **Heated Mixing** | `4x Seagrass` + `1x Charcoal` *(Heated Basin)* | `6x Dried Kelp` |
| **Mechanical Press** | `1x Moss Carpet` | `1x Dried Kelp` |
| **Mechanical Press** *(Farmer's Delight)* | `1x Straw` | `1x Dried Kelp` |
| **Crushing Wheels** | `1x Hay Bale` | `4x Dried Kelp` (+25% chance for `2x Dried Kelp`) |
| **Deployer** | `1x Kelp` + `1x Coal / Charcoal` | `2x Dried Kelp` |
| **Mechanical Saw** | `1x Bamboo Block` *(1.20+)* / `1x Bamboo` *(1.18–1.19)* | `4x Dried Kelp` |

---

### ⚙️ Mechanical Belts (`create:belt_connector`)

| Method | Ingredients | Output |
| :--- | :--- | :--- |
| **Shaped Crafting** | `3x Leather` + `3x String` | `1x Mechanical Belt` |
| **Shaped Crafting** | `3x Wool` + `1x Slimeball` | `1x Mechanical Belt` |
| **Shaped Crafting** *(Farmer's Delight)* | `3x Canvas` + `2x Andesite Alloy` | `2x Mechanical Belt` |
| **Mechanical Mixer** | `4x Dried Kelp` + `1x Slimeball` + `100 mB Lava` | `4x Mechanical Belt` |
| **Basin Compacting** | `3x Paper` + `2x Dried Kelp` + `1x Honey Bottle` | `3x Mechanical Belt` + `1x Glass Bottle` |
| **Sequenced Assembly** | `1x Leather` -> Press -> Deploy `Andesite Alloy` -> Press | `2x Mechanical Belt` |

---

## Dependencies & Compatibility
* **Required:** [Create](https://modrinth.com/mod/create) (on Forge / NeoForge) or [Create Fabric](https://modrinth.com/mod/create-fabric) (on Fabric / Quilt)
* **Optional:** [Farmer's Delight](https://modrinth.com/mod/farmers-delight) *(bonus Straw and Canvas recipes load automatically when detected and are safely skipped if absent)*
* **Recipe Viewers:** Fully compatible with **JEI**, **REI**, and **EMI**

---

## Changelog

### v1.0.1
- **Sequenced Assembly Belt Line:** Added a 3-step Sequenced Assembly recipe (**Mechanical Saw -> Mechanical Press -> Deployer with Andesite Alloy**, 2 loops) that converts `1x Dried Kelp Block` into `6x Mechanical Belt`.
- **Multi-Loader Parity:** Updated all NeoForge, Forge, Fabric, and Quilt builds (`1.18.2` – `1.21.1`) with full **JEI**, **REI**, and **EMI** recipe viewer support.

### v1.0.0
- **Initial Release:** Added 21 crafting and Create machine recipes for **Kelp**, **Dried Kelp**, and **Mechanical Belts**, plus optional **Farmer's Delight** integration across Minecraft `1.18.2` – `1.21.1`.

---

## License
This project is licensed under the **MIT License**.
