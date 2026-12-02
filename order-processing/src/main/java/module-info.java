module order.processing {
    requires static lombok;
    requires javafaker;
    requires java.sql;

    exports com.example.order.model;
    exports com.example.order.processing;
    exports com.example.order.exception;
}
