CREATE TABLE cart
(
    id           UUID NOT NULL,
    date_created DATE NOT NULL,
    CONSTRAINT pk_cart PRIMARY KEY (id)
);

CREATE TABLE cart_item
(
    id         BIGINT GENERATED ALWAYS AS IDENTITY NOT NULL,
    cart_id    UUID    NOT NULL,
    product_id BIGINT  NOT NULL,
    quantity   INTEGER NOT NULL,
    CONSTRAINT pk_cart_item PRIMARY KEY (id)
);

ALTER TABLE cart_item
    ADD CONSTRAINT fk_cart_item_on_cart FOREIGN KEY (cart_id) REFERENCES cart (id) ON DELETE NO ACTION;

CREATE INDEX fk_cart_item_on_cart ON cart_item (cart_id);

ALTER TABLE cart_item
    ADD CONSTRAINT fk_cart_item_on_product FOREIGN KEY (product_id) REFERENCES products (id) ON DELETE NO ACTION;

CREATE INDEX fk_cart_item_on_product ON cart_item (product_id);