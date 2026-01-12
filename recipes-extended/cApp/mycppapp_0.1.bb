SUMMARY = "This is a test  c++ app"
DESCRIPTION = "this is a test c++ app "
SECTION = "examples"
LICENSE = "CLOSED"

SRC_URI = "file://myCApp.c"

S = "${WORKDIR}"

do_compile () {
	${CXX} ${CXXFLAGS} ${LDFLAGS} myCApp.c -o myCApp
}

do_install () {
	install -d ${D}${bindir}
	install -m 0775 myCApp ${D}${bindir}/
}
