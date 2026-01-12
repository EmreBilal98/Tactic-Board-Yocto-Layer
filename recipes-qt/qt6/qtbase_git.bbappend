DEPENDS:append:pn-qtbase = "mesa virtual/libgles2 virtual/egl virtual/libdrm libxkbcommon fontconfig harfbuzz icu openssl udev"

PACKAGECONFIG:pn-qtbase:append = " printsupport widgets gui egl eglfs"


# SQLite png ve jpeg kütüphanesini derleme ortamına dahil et (Zorunlu)
DEPENDS:append:pn-qtbase = " sqlite3 libpng jpeg"

# Qt konfigürasyonuna SQLite png ve jpeg desteğini ekle
PACKAGECONFIG:pn-qtbase:append = " sql-sqlite png jpeg"