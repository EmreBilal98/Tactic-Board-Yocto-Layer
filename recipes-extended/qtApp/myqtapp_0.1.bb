SUMMARY = "My Qt6 App"
LICENSE = "CLOSED"

SRC_URI = "file://myQTApp.cpp \
           file://CMakeLists.txt \
"

S = "${WORKDIR}"

inherit qt6-cmake

DEPENDS += "qtbase qtwayland"

RDEPENDS:${PN} += "qtbase qtwayland"

do_install:append () {
	install -d ${D}${bindir}
	install -m 0775 myQTApp ${D}${bindir}/
}

FILES_${PN} += "${bindir}/myQTApp"



