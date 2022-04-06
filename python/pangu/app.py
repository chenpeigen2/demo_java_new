import csv

if __name__ == '__main__':
    s1 = set()
    l1 = []
    with open('basic.csv') as f:
        f_csv = csv.reader(f)
        next(f_csv)  # pass the first column
        for row in f_csv:
            v = row[0].strip()
            s1.add(v)
            l1.append(v)

    s2 = set()
    l2 = []
    with open('advanced.csv') as f:
        f_csv = csv.reader(f)
        next(f_csv)  # pass the first column
        for row in f_csv:
            v = row[4].strip()
            s2.add(v)
            l2.append(v)

    # # a = [i for i in s1 if i not in s2]  # s1固有的
    # a1 = [i for i in s1 if i in s2]
    # # b = [i for i in s2 if i not in s1]  # s2 固有的
    # b1 = [i for i in s2 if i in s1]
    # # print(a)
    # print(a1)
    #
    # # print(b)
    # print(b1)

    v1 = s1 & s2
    v2 = s1 ^ s2
    v3 = s1 - s2
    v4 = s2 - s1

    mp = {}

    header = ['项目路径', 'mk 复杂度', 'bp/go 复杂度', 'hide api', 'hide  api + unsupported', 'hide api'
        , 'unsupported api数量', '模块名', '分区', '预装路径'
        , '包名', '交付手段', '路径', 'Owner', '', '条件编译', '条件编译源码',
              '条件编译内容', 'Overrides', 'Requires', '编译环境', 'java_shared_libraries', 'java_static_libraries'
        , 'native_shared_libraries', 'native_static_libraries', 'linked resources', '签名', 'platform_apis', 'region',
              '机型', '分区', '分区path', '是否条件编译', '条件编译维度', '风险的条件编译', '是否System_app', 'System_app原因',
              '目标分区H1 - System共用：只处理SKU相关', '原因',
              'H1改造内容',
              '全年改造内容', '',
              '"迁移Product改造内容（二）不可依赖Native Hidden API"', '"迁移Product改造内容（三）不可依赖Java Hidden API"', 'Gradle编译改造内容'
              ]

    with open('basic.csv') as f:
        f_csv = csv.reader(f)
        next(f_csv)  # pass the first column
        for row in f_csv:
            v = row[0].strip()
            if v in v1:
                mp[v] = row

    with open('a&b.csv', 'w') as f1:
        fw_csv = csv.writer(f1)
        with open('advanced.csv') as f:
            f_csv = csv.reader(f)
            next(f_csv)  # pass the first column
            fw_csv.writerow(header)
            for row in f_csv:
                v = row[4].strip()
                if v in v1:
                    p1 = row[0:header.index('region')]
                    p2 = mp[v][4:8]
                    p3 = row[header.index('是否条件编译'):-1]

                    p = p1 + p2 + p3
                    print(p)
                    fw_csv.writerow(p)

    with open('a.csv', 'w') as f1:
        fw_csv = csv.writer(f1)
        with open('basic.csv') as f:
            f_csv = csv.reader(f)
            next(f_csv)  # pass the first column
            fw_csv.writerow(header)
            for row in f_csv:
                v = row[0].strip()
                if v in v3:
                    p1 = ['' for i in range(header.index('unsupported api数量'))]
                    p2 = [v]
                    p3 = ['' for i in range(header.index('region') - header.index('分区'))]
                    p4 = row[4:8]
                    p5 = ['' for i in range(len(header) - header.index('是否条件编译'))]
                    p = p1 + p2 + p3 + p4 + p5
                    fw_csv.writerow(p)

    with open('b.csv', 'w') as f1:
        fw_csv = csv.writer(f1)
        with open('advanced.csv') as f:
            f_csv = csv.reader(f)
            next(f_csv)  # pass the first column
            fw_csv.writerow(header)
            for row in f_csv:
                v = row[4].strip()
                if v in v4:
                    p1 = row[0:header.index('region')]
                    p2 = ['' for i in range(4)]
                    p3 = row[header.index('是否条件编译'):-1]
                    p = p1 + p2 + p3
                    fw_csv.writerow(p)
