inherit module update-rc.d

DESCRIPTION = "LDD scull kernel module"
LICENSE = "CLOSED"

SRC_URI = "git://github.com/gitya780/assignment-7-gitya780.git;protocol=ssh;branch=main \
           file://S98scull"

SRCREV = "9192f5d675a21856808009e64fb8a2e1c218e658"

S = "${WORKDIR}/git"

EXTRA_OEMAKE +=  "-C ${STAGING_KERNEL_DIR} M=${S}/scull KCFLAGS=-I${S}/include"

do_compile() {
    oe_runmake
}

do_install() {
    module_do_install

    install -d ${D}${sysconfdir}/init.d
    install -m 0755 ${WORKDIR}/S98scull ${D}${sysconfdir}/init.d/S98scull
}

INITSCRIPT_NAME = "S98scull"
INITSCRIPT_PARAMS = "defaults 98"

FILES:${PN} += "${sysconfdir}/init.d/S98scull"
