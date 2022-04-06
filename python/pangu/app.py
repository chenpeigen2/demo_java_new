import csv
from pangu import header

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
            v = row[header.index('模块名')].strip()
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
                v = row[header.index('模块名')].strip()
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
                v = row[header.index('模块名')].strip()
                if v in v4:
                    p1 = row[0:header.index('region')]
                    p2 = ['' for i in range(4)]
                    p3 = row[header.index('是否条件编译'):-1]
                    p = p1 + p2 + p3
                    fw_csv.writerow(p)

    # format a standard output
    with open('gather.csv', 'w') as f1:
        fw_csv = csv.writer(f1)
        fw_csv.writerow(header)
        with open('a&b.csv') as f:
            f_csv = csv.reader(f)
            next(f_csv)
            for row in f_csv:
                fw_csv.writerow(row)

        with open('a.csv') as f:
            f_csv = csv.reader(f)
            next(f_csv)
            for row in f_csv:
                fw_csv.writerow(row)

        with open('b.csv') as f:
            f_csv = csv.reader(f)
            next(f_csv)
            for row in f_csv:
                fw_csv.writerow(row)
