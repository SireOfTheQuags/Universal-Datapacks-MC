# Universal-Datapacks-MC
Simple universal datapack loader for Minecraft

## Downloading the code on another computer

If you are setting up on a different computer and need to pull the repository:

1. Install [Git](https://git-scm.com/).
2. Open the command terminal and navigate to the target directory (e.g., `D:` and then `cd D:\Something`).
3. Run the clone command:
   `git clone https://github.com/SireOfTheQuags/Universal-Datapacks-MC`. Inside this directory a folder 'Universal-Datapacks-MC' will be created.

## Maintenance

Every Monday, GitHub builds the mod for every Minecraft release
from 26.1 onward and uploads versions that aren't on Modrinth yet.

**Run manually:** Actions → build → Run workflow.

**Required Fabric Loader version:** This mod requires version 0.20.1 or higher. `loader_version` in
`UniversalPacks/gradle.properties` is what the current mod is built with. 

Version numbers are done automatically: `1.0.<commits touching UniversalPacks since
.github/release-base last changed>`. Don't squash or force-push.

To restart at 1.0.0, delete all versions on Modrinth, then make any edit to
`.github/release-base`, commit, and run the build.

**After an update:** add a datapack to `datapacks` in the game directory,
create a new world and check that it loads. A green build does not prove the
mod works.

**If a build fails:** open the red run and read the failed step. For build
errors, check the Loom, Loader and Gradle versions or the Java code. For
Modrinth errors, check `MODRINTH_TOKEN` and `MODRINTH_PROJECT_ID`.
