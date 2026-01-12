# Mevcut weston.ini dosyasının sonuna ekleme yapıyoruz
do_install:append() {
    # 1. Dosyanın sonuna bir boşluk bırakalım (ne olur ne olmaz)
    echo "" >> ${D}${sysconfdir}/xdg/weston/weston.ini

    # 2. Keyboard konfigürasyonunu ekleyelim
    echo "[keyboard]" >> ${D}${sysconfdir}/xdg/weston/weston.ini
    echo "keymap_layout=tr" >> ${D}${sysconfdir}/xdg/weston/weston.ini
    
    # İstersen başka ayarlar da ekleyebilirsin:
    # echo "[shell]" >> ${D}${sysconfdir}/xdg/weston/weston.ini
    # echo "locking=false" >> ${D}${sysconfdir}/xdg/weston/weston.ini
}