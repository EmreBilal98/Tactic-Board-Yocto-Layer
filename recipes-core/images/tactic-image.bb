SUMMARY = "Taktik Tahtasi Ozel Imaj"
LICENSE = "MIT"

# 1. core-image-weston'un her şeyini miras al
require recipes-graphics/images/core-image-weston.bb

IMAGE_INSTALL:append = " qtbase qtwayland qtdeclarative qttools"
IMAGE_INSTALL:append = " weston wayland-protocols"

IMAGE_FEATURES += " debug-tweaks"

IMAGE_INSTALL:append = " fontconfig ttf-dejavu-sans ttf-dejavu-sans-mono ttf-dejavu-serif"
IMAGE_INSTALL:append = " qtbase-dev qtbase-tools qtbase-plugins"

IMAGE_INSTALL:append = " rsync coreutils"

#sqlite driverı
IMAGE_INSTALL:append = " qtbase-plugins sqlite3"

#Türkçe klavye desteği
IMAGE_INSTALL:append = " kbd kbd-keymaps"

#qt tactic-board uygulaması
IMAGE_INSTALL:append = " apptactic-board"

# Hazırladığımız ortam değişkenleri paketi
IMAGE_INSTALL:append = " custom-env"

# Qt6 SDK araçları
TOOLCHAIN_HOST_TASK:append = "nativesdk-qtbase-tools nativesdk-qttools-tools nativesdk-qtbase nativesdk-qttools nativesdk-qtbase-dev nativesdk-qttools-dev nativesdk-qtdeclarative-tools"
TOOLCHAIN_TARGET_TASK:append = " qtbase qtbase-dev qtbase-plugins"
SDKIMAGE_FEATURES:append = " staticdev-pkgs"