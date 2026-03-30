create table login_test(

    l_id varchar2(30 char) primary key,
    l_pw varchar2(30 char) not null,
    l_name varchar2(30 char) not null

);

insert into login_test values('mz1004', 'mz1004', 'mzmz');
insert into login_test values('aa', 'aa', 'AAAA');
insert into login_test values('songplum', 'songplum', 'aaaa');

select * from login_test where l_id='songplum';
select * from login_test where l_id='mz1004';
select * from login_test where l_id='aa';

