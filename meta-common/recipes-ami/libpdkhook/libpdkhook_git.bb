SUMMARY = "PDK Hooks Library"
DESCRIPTION = "This Library contains PDK Hooks Implemention"
LICENSE = "Proprietary"
LIC_FILES_CHKSUM = "file://${AMIBASE}/COPYING.AMI;md5=65a69a674f34a9f30737c9f0abd4fc5c"

#below files of SRC_URI AND SRCREV ARE MODIFIED FROM AMI-GIT TO OCP-GIT
SRC_URI = "git://github.com/ocp-hm-openbmc-opf-ami/libpdkhook.git;protocol=ssh;branch=main"
SRCREV = "85796ea9ca6a7231b808cd9fd8bb839d90060b01"

S = "${WORKDIR}/git"
PV = "1.0+git${SRCPV}"

inherit  meson pkgconfig  systemd

DEPENDS += " \
    boost \
    sdbusplus \
    phosphor-dbus-interfaces \
    phosphor-logging \
    systemd \
    "

do_install:append() {
    install -d ${D}${libdir}
    install -d ${D}${includedir}/
    install -m 0644 ${S}/*.hpp ${D}${includedir}/
}

FILES_${PN}-dev += "${includedir}/*.hpp"
