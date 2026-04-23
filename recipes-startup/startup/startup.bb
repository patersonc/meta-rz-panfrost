SUMMARY = "Startup script to export environment variables for weston."
DESCRIPTION = "This script exports environment variables required for weston on system startup."

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

SRC_URI = "file://environment"

S = "${UNPACKDIR}"

do_install() {
	install -d ${D}/etc
	install -m 0755 ${S}/environment ${D}/etc/environment
}

FILES:${PN} += "/etc/environment"
