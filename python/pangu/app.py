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
    print(v1)
    v2 = s1 ^ s2
    print(v2)

    with open('s1&s2.txt', 'w') as f:
        for v in v1:
            f.write(v + '\n')

    with open('s1^s2.txt', 'w') as f:
        for v in v2:
            f.write(v + '\n')
