import csv

if __name__ == '__main__':
    with open('basic.csv') as f:
        f_csv = csv.reader(f)
        next(f_csv)  # pass the first column
        s1 = set()
        for row in f_csv:
            v = row[0].strip()
            print(v)
            s1.add(v)

    print("--------------------------------------------")
    s2 = set()
    with open('advanced.csv') as f:
        f_csv = csv.reader(f)
        next(f_csv)  # pass the first column
        for row in f_csv:
            v = row[4].strip()
            # print(v)
            s2.add(v)

    # # a = [i for i in s1 if i not in s2]  # s1固有的
    # a1 = [i for i in s1 if i in s2]
    # # b = [i for i in s2 if i not in s1]  # s2 固有的
    # b1 = [i for i in s2 if i in s1]
    # # print(a)
    # print(a1)
    #
    # # print(b)
    # print(b1)

    print(s1 & s2)
    print(s1 ^ s2)
