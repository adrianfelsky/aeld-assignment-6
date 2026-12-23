# See https://git.yoctoproject.org/poky/tree/meta/files/common-licenses
LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "git://git@github.com/adrianfelsky/aeld-assignments-adrianfelsky.git;protocol=ssh;branch=assignment-6-part-1"

PV = "1.0+git${SRCPV}"
SRCREV = "ad63d4ab62545ee85eb303715c31403d8a41bd33"

FILES:${PN} += "${bindir}/aesdsocket ${sysconfdir}/init.d/aesdsocket-start-stop"

TARGET_LDFLAGS += "-pthread -lrt"

inherit update-rc.d
INITSCRIPT_PACKAGES = "${PN}"
INITSCRIPT_NAME:${PN} = "aesdsocket-start-stop"
INITSCRIPT_PARAMS:${PN} = "defaults 99"

do_configure () {
	:
}

do_compile () {
	oe_runmake -C ${S}/server
}

do_install () {
	install -d ${D}${bindir}
	install -m 0755 ${S}/server/aesdsocket ${D}${bindir}/
	install -d ${D}${sysconfdir}/init.d
	install -m 0755 ${S}/server/aesdsocket-start-stop ${D}${sysconfdir}/init.d/
}
