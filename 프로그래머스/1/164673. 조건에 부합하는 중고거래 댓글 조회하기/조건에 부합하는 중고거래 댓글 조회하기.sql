# -- 코드를 입력하세요
SELECT TITLE, t1.BOARD_ID, REPLY_ID, t2.WRITER_ID, t2.CONTENTS, date_format(t2.CREATED_DATE, "%Y-%m-%d")as CREATED_DATE
from USED_GOODS_BOARD as t1
inner join USED_GOODS_REPLY as t2
on t1.BOARD_ID = t2.BOARD_ID
where t1.created_date like '2022-10%'
order by t2.CREATED_DATE asc
, t1.TITLE asc