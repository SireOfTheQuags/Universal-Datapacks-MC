# Universal-Datapacks-MC
Simple universal datapack loader for Minecraft

## Downloading the code on another computer

If you are setting up on a different computer and need to pull the repository:

1. Install [Git](https://git-scm.com/).
2. Open the command terminal and navigate to the target directory (e.g., `D:` and then `cd D:\Something`).
3. Run the clone command:
   `git clone https://github.com/SireOfTheQuags/Universal-Datapacks-MC`. Inside this directory a folder 'Universal-Datapacks-MC' will be created.

## Maintenance

**Automatic:** every Monday, GitHub builds the mod for every Minecraft release
from 26.1 onward and uploads versions that aren't on Modrinth yet.

**To run manually:** Actions → build → Run workflow.

**To update Fabric Loader for new versions:** change `loader_version` in
`UniversalPacks/gradle.properties`, then commit and push.
This also becomes the required minimum Fabric Loader version. The versions for old loaders will still be available on
Modrinth. Just check the file description.

**Version numbers:** don't manually edit them. The version is `1.0.<number of commits
touching UniversalPacks>`, so any commit in that folder uploads a new set.
The changelog names the Minecraft and Fabric Loader versions.
Older versions stay on Modrinth.

**Don't rewrite Git history** (squash or force-push), as this can lower the
version number and make the build skip uploads.

**After a Minecraft or Fabric update:** add a datapack to `datapacks` in the
game directory, create a new world and check that it loads. A green build does
not prove the mod works.

**If a build fails:**
- Open the red run in Actions and read the failed step.
- Build error: check the Loom version in `build.gradle`, `loader_version` in
  `gradle.properties`, the Gradle version in
  `gradle/wrapper/gradle-wrapper.properties`, or the Java code.
- Modrinth error: check the `MODRINTH_TOKEN` secret and `MODRINTH_PROJECT_ID`
  variable (Settings → Secrets and variables → Actions). The token needs
  Create versions, Read projects and Read versions.

**Note:** deleting a current version on Modrinth makes the next run upload it
again.
