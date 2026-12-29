# Universal-Datapacks-MC
Simple universal datapack loader for Minecraft

## Downloading the code on another computer

If you are setting up on a different computer and need to pull the repository:

1. Install [Git](https://git-scm.com/).
2. Open the command terminal and navigate to the target directory (e.g., `D:` and then `cd D:\Something`).
3. Run the clone command:
   `git clone https://github.com/SireOfTheQuags/Universal-Datapacks-MC`. Inside this directory a folder 'Universal-Datapacks-MC' will be created.

## Maintaining

**Automatic:** every Monday, GitHub builds the mod for every Minecraft release
from 26.1 onward and uploads new versions to Modrinth.

**To run manually:** Actions → build → Run workflow.

**Release a code or Fabric change:**
1. Make your change.
2. Raise `version = '1.0.0'` in `UniversalPacks/build.gradle` (e.g. to `1.0.1`).
3. Commit and push. Old versions stay on Modrinth.

**Minimum Fabric Loader for players:** `fabricloader` in
`UniversalPacks/src/main/resources/fabric.mod.json`.

**After a new Minecraft release:** add a datapack to `datapacks` in the game
directory, create a new world and check that it loads. A green build does not
prove the mod works.

**If a build fails:**
- Open the red run in Actions and read the failed step.
- Build error: check the Loom/Loader versions in `build.gradle`, the Gradle
  version in `gradle/wrapper/gradle-wrapper.properties`, or the Java code.
- Modrinth error: check the `MODRINTH_TOKEN` secret and `MODRINTH_PROJECT_ID`
  variable (Settings → Secrets and variables → Actions). The token needs
  Create versions, Read projects and Read versions.

**Note:** versions deleted on Modrinth are uploaded again on the next run.
