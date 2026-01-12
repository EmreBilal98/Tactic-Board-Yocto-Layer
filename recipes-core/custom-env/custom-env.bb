SUMMARY = "Ozel Ortam Degiskenleri (LC_ALL ve QT Font)"
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://environment.sh"

S = "${WORKDIR}"

do_install() {
    # 1. Hedef klasörü oluştur (/etc/profile.d)
    install -d ${D}${sysconfdir}/profile.d
    
    # 2. Dosyayı oraya kopyala (İzni 0755 yani çalıştırılabilir olsun)
    install -m 0755 ${WORKDIR}/environment.sh ${D}${sysconfdir}/profile.d/
}
