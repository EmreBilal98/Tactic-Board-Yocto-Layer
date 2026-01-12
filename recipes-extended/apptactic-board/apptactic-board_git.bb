# Recipe created by recipetool
# This is the basis of a recipe and may need further editing in order to be fully functional.
# (Feel free to remove these comments when editing.)

# WARNING: the following LICENSE and LIC_FILES_CHKSUM values are best guesses - it is
# your responsibility to verify that the values are complete and correct.
SUMMARY = "Taktik Tahtasi QML Uygulamasi"
LICENSE = "CLOSED"
LIC_FILES_CHKSUM = "file://build/Desktop_Qt_6_9_2-Debug/.qtc/package-manager/LICENSE.conan;md5=71aee2551f0ef50993e0a5f6ae12ee58"

SRC_URI = "git://github.com/EmreBilal98/Tactic-Board.git;protocol=https;branch=main"


# Bu, "GitHub'daki en son commit neyse onu indir" demektir.
# Hata almanı engeller.
SRCREV = "${AUTOREV}"

# Versiyon
PV = "1.0+git${SRCPV}"

S = "${WORKDIR}/git"

# 2. Derleme için gerekli paketler (Build-Time)
DEPENDS = "qtbase qtdeclarative qtdeclarative-native qtshadertools-native"

# 3. Çalışma zamanı için gerekli paketler (Run-Time)
# SQLite plugin ve QML modülleri buraya!
RDEPENDS:${PN} = "qtbase-plugins sqlite3 qtdeclarative-qmlplugins"

# NOTE: unable to map the following CMake package dependencies: Qt6
inherit qt6-cmake

# Specify any options you want to pass to cmake using EXTRA_OECMAKE:
EXTRA_OECMAKE = ""

