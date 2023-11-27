drop table if exists MEASUREMENTS;
drop table if exists USERS;
drop table if exists NOTIFICATIONS;
drop table if exists TEMP;

create table USERS
(
    ID       INTEGER auto_increment
        primary key,
    NAME     CHARACTER VARYING(20),
    PASSWORD CHARACTER VARYING(20)
);


create table MEASUREMENTS
(
    ID        INTEGER auto_increment
        primary key,
    USERID    INTEGER not null
        references USERS,
    FLEXVALUE INTEGER not null,
    TIMESTAMP TIMESTAMP default CURRENT_TIMESTAMP
);
create table NOTIFICATIONS
(
    ID      INTEGER auto_increment,
    MESSAGE CHARACTER VARYING(100) not null,
    constraint "NOTIFICATIONS_pk"
        primary key (ID)
);
create table TEMP
(
    TIMESTAMP         TIMESTAMP,
    MEASUREMENT_VALUE INTEGER
);

