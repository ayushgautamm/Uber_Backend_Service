ALTER TABLE bookingreview
    ADD booking_id BIGINT NULL;

ALTER TABLE booking
    ADD end_time datetime NULL;

ALTER TABLE booking
    ADD start_time datetime NULL;

ALTER TABLE bookingreview
    ADD CONSTRAINT FK_BOOKINGREVIEW_ON_BOOKING FOREIGN KEY (booking_id) REFERENCES booking (id);

ALTER TABLE booking
DROP
COLUMN booking_status;
