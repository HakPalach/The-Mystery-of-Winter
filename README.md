# The Mystery of Winter

An exploration and collection adventure for **Minecraft 1.20.1 / Forge 47.2.0 / Java 17**.

## Core idea
Find 20 unique abandoned homes across different biomes, read Russian-language stories left by their former residents, and photograph each home using Exposure.

## Initial foundation
- Fresh Forge project (`mysteryofwinter`).
- Automatically gives each player a Russian written quest journal on first login.
- The journal lists all 20 investigations from the beginning.
- Original Russian story catalogue for all 20 homes is included at `src/main/resources/data/mysteryofwinter/house_catalog.json`.
- GitHub Actions builds the mod JAR on pushes and pull requests.

## Roadmap
1. Generate the 20 unique structures in appropriate biomes.
2. Give every generated house instance a persistent unique ID.
3. Add its own books, letters, and clues inside.
4. Integrate Exposure's photo API/events so a photograph of the correct structure completes its journal entry.
5. Add journal progress tracking and completion rewards.

Exposure is planned as an optional companion mod. The exact API integration will be implemented after confirming the installed Exposure version and its supported integration hooks. Photo recognition is not implemented in this initial foundation.
