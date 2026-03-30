create table movie_test
(
    m_no number(3) primary key,
    m_title varchar2(30 char) not null,
    m_actor varchar2(30 char)not null,
    m_img varchar2(200 char) not null,
    m_story varchar2(500 char)not null

);

create sequence movie_test_seq;

insert into movie_test values(movie_test_seq.nextval, '매트릭스','키아누','a.jpg','가상세계이야기');
insert into movie_test values(movie_test_seq.nextval, '인셉션','디카프리오','b.jpg','꿈속세계이야기');
insert into movie_test values(movie_test_seq.nextval, '인터스텔라','매튜 맥커너히','c.jpg','우주여행이야기');
insert into movie_test values(movie_test_seq.nextval, '어벤져스','로버트 다우니 주니어','d.jpg','히어로연합이야기');
insert into movie_test values(movie_test_seq.nextval, '타이타닉','디카프리오','e.jpg','사랑과침몰이야기');
insert into movie_test values(movie_test_seq.nextval, '기생충','송강호','f.jpg','계급사회이야기');
insert into movie_test values(movie_test_seq.nextval, '올드보이','최민식','g.jpg','복수이야기');
insert into movie_test values(movie_test_seq.nextval, '다크나이트','크리스찬 베일','h.jpg','배트맨이야기');
insert into movie_test values(movie_test_seq.nextval, '겨울왕국','이디나 멘젤','i.jpg','자매와마법이야기');
insert into movie_test values(movie_test_seq.nextval, '라라랜드','라이언 고슬링','j.jpg','꿈과사랑이야기');
insert into movie_test values(movie_test_seq.nextval, '조커','호아킨 피닉스','k.jpg','광기의탄생이야기');


select * from movie_test;