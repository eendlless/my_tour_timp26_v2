module ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires eu.hansolo.tilesfx;
    requires java.sql;
    requires org.xerial.sqlitejdbc;
    requires com.github.librepdf.openpdf;
    requires java.desktop;


    opens ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent to javafx.fxml;
    exports ru.vsu.cs.timp26.lomanov_s_n.crm_turagent.crm_turagent;
}