# 用户表
create table user
(
    id   bigint primary key,
    name varchar(30)
);


# 博客表
create table blog
(
    user_id    bigint primary key comment '代表用户表id',
    fans_count bigint comment '代表总粉丝数',
    like_count bigint comment '代表总获赞数',
    foreign key (user_id) references user (id)
);

# 文章article表
create table article
(
    article_id bigint primary key comment '文章id 每一个文章都有独立的id',
    user_id    bigint comment '对应用户id',
    content    varchar(300) comment '文章内容',
    like_count bigint   default 0 comment '文章点赞总数 用到触发器监听插入删除事件',
    timestamp  datetime default current_timestamp comment '发布文章当前的时间戳',
    foreign key (user_id) references user (id)
);

# 文章获赞表
create table article_like
(
    article_id bigint comment '文章id',
    user_id    bigint comment 'user表用户id',
    good       int comment '1代表已经点赞，若用户取消点赞则直接删除整条数据',
    primary key (article_id, user_id),
    foreign key (user_id) references user (id),
    foreign key (article_id) references article (article_id)
);


#  角色表
create table role
(
    rid bigint auto_increment primary key comment '角色id',
    rname varchar(20) comment '角色名称'
);

# 权限表
create table permssion(
    pid bigint auto_increment primary key comment '权限id',
    pname varchar(20) comment '权限名'
);

# 用户角色表
create table user_role(
    uid bigint,
    rid bigint
);

# 角色权限表
create table role_perission(
    rid bigint,
    pid bigint
);

insert into role values (1,'普通用户');
insert into role values (2,'创作者');
insert into role values (3,'企业用户');
insert into role values (4,'管理员');
insert into role values (5,'内容审核员');

insert into permssion values (1,'文章基础点赞');
insert into permssion values (2,'文章评论');
insert into permssion values (3,'文章浏览');
insert into permssion values (4,'文章收藏');
insert into permssion values (5,'查看审核通过的内容');
insert into permssion values (6,'内容创作');
insert into permssion values (7,'编辑文章');
insert into permssion values (8,'删除文章');
insert into permssion values (9,'互动管理');
insert into permssion values (10,'查看自身内容审核进度');
insert into permssion values (11,'批量创作');
insert into permssion values (12,'员工管理');
insert into permssion values (13,'商业变现');
insert into permssion values (14,'查看企业内容审核统计');
# 全量接口权限
insert into permssion values (15,'管控用户');
insert into permssion values (16,'管控内容');
insert into permssion values (17,'系统配置');
insert into permssion values (18,'分配审核员权限');

insert into permssion values (19,'内容审核');
insert into permssion values (20,'审核日志查询权限');
insert into permssion values (21,'查看AI审核辅助结果');

insert into role_permission values (1,1);
insert into role_permission values (1,2);
insert into role_permission values (1,3);
insert into role_permission values (1,4);
insert into role_permission values (1,5);

insert into role_permission values (2,6);
insert into role_permission values (2,7);
insert into role_permission values (2,8);
insert into role_permission values (2,9);
insert into role_permission values (2,10);

insert into role_permission values (3,11);
insert into role_permission values (3,12);
insert into role_permission values (3,13);
insert into role_permission values (3,14);

insert into role_permission values (4,1);
insert into role_permission values (4,2);
insert into role_permission values (4,3);
insert into role_permission values (4,4);
insert into role_permission values (4,5);
insert into role_permission values (4,6);
insert into role_permission values (4,7);
insert into role_permission values (4,8);
insert into role_permission values (4,9);
insert into role_permission values (4,10);
insert into role_permission values (4,11);
insert into role_permission values (4,12);
insert into role_permission values (4,13);
insert into role_permission values (4,14);
insert into role_permission values (4,15);
insert into role_permission values (4,16);
insert into role_permission values (4,17);
insert into role_permission values (4,18);

insert into role_permission values (5,19);
insert into role_permission values (5,20);
insert into role_permission values (5,21);


#  三表联查 查询rid=2的角色id，角色名，权限，权限名
select role.rid,role.rname,role_permission.pid,permission.pname from role
    join role_permission on role_permission.rid = role.rid join
    permission on permission.pid = role_permission.pid where role.rid = 2;

# 创建触发器来监听文章获赞表,将文章表的like_count字段总数增加或者减少
# 点赞的触发器
create trigger likecount_up
    after insert
    on article_like
    for each row
begin
    update article set like_count = like_count + 1 where new.article_id = article.article_id
end;

# 取消点赞的触发器
create trigger likecount_down
    after delete
    on article_like
    for each row
begin
    update article set like_count = like_count - 1 where old.article_id = article.article_id;
end;

#粉丝数据表
create table fans
(
    follower bigint not null comment '关注人',
    followee bigint not null comment '被关注人',
    primary key (follower, followee)
);


DELIMITER //
CREATE TRIGGER likecount_up
    AFTER INSERT
    ON article_like
    FOR EACH ROW
BEGIN
    UPDATE article
    SET like_count = like_count + 1
    WHERE article.article_id = NEW.article_id;
END //
CREATE TRIGGER likecount_down
    AFTER DELETE
    ON article_like
    FOR EACH ROW
BEGIN
    UPDATE article
    SET like_count = like_count - 1
    WHERE article.article_id = OLD.article_id;
END //
DELIMITER ;