## TP 07


 markdown
   | Run     | Heure | Durée | Lien du run |
   | ------- | ----- | ----- | ----------- |
   | prévu   |  14h27     |5       | —           |
   | 1er run |       |    23s   |             |
   | 2e run  |       |       |             |

Cache restored successfully
Cache restored from key: setup-java-Linux-x64-maven-d487742443d557c93d7fb93a80484cbf4450c57ce808688bc68ea41629cddc6f


[ERROR] Failed to execute goal org.apache.maven.plugins:maven-compiler-plugin:3.15.0:compile (default-compile) on project demo-cicd: Fatal error compiling: error: release version 25 not supported -> [Help 1]
[ERROR] 
[ERROR] To see the full stack trace of the errors, re-run Maven with the -e switch.
[ERROR] Re-run Maven using the -X switch to enable full debug logging.
[ERROR] 
[ERROR] For more information about the errors and possible solutions, please read the following articles:
[ERROR] [Help 1] http://cwiki.apache.org/confluence/display/MAVEN/MojoExecutionException
Error: Process completed with exit code 1.


"0.1.0-SNAPSHOT"

## TP 08

test 
arrange: rien à préparer ici
act: version.parse("1.4.2")
assert: major minor et patch qui valent 1,4 et 2

buid à 80% si endessous ca echoue

| Moment  | Tests | Couverture `Version` | Couverture `App` |
   | ------- | ----- | -------------------- | ---------------- |
   | étape 2 |   4    |         72%          |  0                |
   | étape 6 |   7    |           78%          |    0              |
   | étape 8 |   8    |          86%            |            0      |


   Rule violated for class org.sebsy.cicd.Version: instructions covered ratio is 0.78, but expected minimum is 0.80

   nextPatch non couvert

pour bug
    Total bugs: 1
[ERROR] High: Comparison of String parameter using == or != in org.sebsy.cicd.Version.sameLabel(String, String) [org.sebsy.cicd.Version] At Version.java:[line 68] ES_COMPARING_PARAMETER_STRING_WITH_EQ
[INFO] 