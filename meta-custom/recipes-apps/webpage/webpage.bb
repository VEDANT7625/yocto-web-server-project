DESCRIPTION = "Simple Web Page"
LICENSE = "CLOSED"

SRC_URI = "file://index.html \
           file://styles.css"

S = "${WORKDIR}"

do_install() {
    install -d ${D}/var/www/html
    install -m 0644 ${WORKDIR}/index.html ${D}/var/www/html/
    install -m 0644 ${WORKDIR}/styles.css ${D}/var/www/html/
}

FILES:${PN} += "/var/www/html"
