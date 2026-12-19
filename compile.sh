#!/bin/bash
# finalsword 编译脚本（1.20.1 Forge 47.4.28 + TConstruct 3.12.1.231）
set -e
BASE="$(cd "$(dirname "$0")" && pwd)"
L="${MC_LIBS:-/d/pcl/.minecraft/libraries}"
MC=1.20.1-20230612.114412
FG=1.20.1-47.4.28
TC="$BASE/libs/tconstruct.jar"
MA="$BASE/libs/mantle.jar"
TL="${TL_JAR:-$BASE/libs/tinkerslevellingaddon.jar}"
CP="$L/net/minecraftforge/forge/$FG/forge-$FG-client.jar"
CP="$CP:$L/net/minecraftforge/forge/$FG/forge-$FG-universal.jar"
CP="$CP:$L/net/minecraft/client/$MC/client-$MC-srg.jar"
CP="$CP:$L/net/minecraftforge/fmlloader/$FG/fmlloader-$FG.jar"
CP="$CP:$L/net/minecraftforge/javafmllanguage/$FG/javafmllanguage-$FG.jar"
CP="$CP:$L/net/minecraftforge/fmlcore/$FG/fmlcore-$FG.jar"
CP="$CP:$L/org/spongepowered/mixin/0.8.5/mixin-0.8.5.jar"
CP="$CP:$L/net/minecraftforge/forgespi/6.0.0/forgespi-6.0.0.jar"
CP="$CP:$L/net/minecraftforge/eventbus/6.0.5/eventbus-6.0.5.jar"
CP="$CP:$L/net/minecraftforge/coremods/5.2.4/coremods-5.2.4.jar"
CP="$CP:$L/com/electronwill/night-config/core/3.6.4/core-3.6.4.jar"
CP="$CP:$L/com/electronwill/night-config/toml/3.6.4/toml-3.6.4.jar"
CP="$CP:$L/com/mojang/datafixerupper/6.0.8/datafixerupper-6.0.8.jar"
CP="$CP:$L/com/mojang/logging/1.1.1/logging-1.1.1.jar"
CP="$CP:$L/com/mojang/brigadier/1.1.8/brigadier-1.1.8.jar"
CP="$CP:$L/com/google/code/gson/gson/2.10/gson-2.10.jar"
CP="$CP:$L/org/slf4j/slf4j-api/2.0.1/slf4j-api-2.0.1.jar"
CP="$CP:$L/io/netty/netty-buffer/4.1.82.Final/netty-buffer-4.1.82.Final.jar"
CP="$CP:$L/io/netty/netty-common/4.1.82.Final/netty-common-4.1.82.Final.jar"
CP="$CP:$L/org/joml/joml/1.10.8/joml-1.10.8.jar"
CP="$CP:$L/com/google/guava/guava/31.1-jre/guava-31.1-jre.jar"
CP="$CP:$L/com/google/guava/failureaccess/1.0.1/failureaccess-1.0.1.jar"
CP="$CP:$TC:$MA:$TL"
cd "$BASE"
rm -rf classes && mkdir -p classes
JAVAC="${JAVAC:-javac}"
javac_cmd() { "$JAVAC" -proc:none --release 17 -encoding UTF-8 -cp "$CP" -d classes "$@"; }
javac_cmd $(find src -name '*.java') 2> javac.log && ec=0 || ec=$?
cat javac.log
echo "javac exit: $ec"
