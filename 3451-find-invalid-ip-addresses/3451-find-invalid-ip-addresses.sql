select ip, count(*) as invalid_count from logs where
    -- check 1
    SUBSTRING_INDEX(ip,'.',1)>255
    OR SUBSTRING_INDEX(ip,'.',1) REGEXP '^0[0-9]'
    -- check 2
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip,'.',2),'.',-1)>255
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip,'.',2),'.',-1)REGEXP '^0[0-9]'
    -- check 3
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip,'.',3),'.',-1)>255
    OR SUBSTRING_INDEX(SUBSTRING_INDEX(ip,'.',3),'.',-1)REGEXP '^0[0-9]'
    -- check 4
    OR SUBSTRING_INDEX(ip,'.',-1)>255
    OR SUBSTRING_INDEX(ip,'.',-1)REGEXP '^0[0-9]'
    -- check no. of dots
    OR LENGTH(ip) - LENGTH(replace(ip,'.',''))!=3

    GROUP BY ip
    order by invalid_count DESC, ip DESC