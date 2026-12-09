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

       CI / build (21) (pull_request)
    CI / build (21) (pull_request)Successful in 16s
    Required
    CI / build (25) (pull_request)
    CI / build (25) (pull_request)Successful in 10s
    Required

Copilot can watch this pull request

Copilot can monitor this pull request for failed Actions workflows and merge conflicts and fix them automatically.

j'ai pris un test qui couvre du parse donc je suis reste dans la limite si autre test ca aurait ete cassé

# TP 09 — Image Docker → GHCR


| Mesure                                        | Valeur |
   | --------------------------------------------- | ------ |
   | taille de `demo-cicd:local` (étape 3)         |     443 mb/109mb      |
   | taille de `maven:3.9-eclipse-temurin-25`      |    694mb/ 181 mb    |
   | contexte avant `.dockerignore` (étape 5)      |    6.14/8.82    |
   | contexte après `.dockerignore`                |        |
   | premier build en CI (étape 7)                 |        |
   | second build en CI                            |        |
   | visibilité du paquet à sa création (étape 12) |        |

   je sais pas 
   si pom cache on va telecharge les dependance
   build plus long quand erreur ds pom

   curl: (22) The requested URL returned error: 503
    ##[error]/health KO
    ##[error]Process completed with exit code 1.


    
latest
sha-b4bf134
Published 3 minutes ago · Digest …
sha256:169f12235304a6e8f7be52cc72f3c80a5dce9a76d62c5130ce93bbfff6e3adc5
`latest` et `sha-b4bf134` (digest `sha256:169f1223…`).
-`latest` changera à la prochaine fusion sur `main` ; `sha-b4bf134` restera fixe.