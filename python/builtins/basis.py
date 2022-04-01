class A(object):
    def __init__(self, num):
        self.num = num
        self.start_num = -1

    def __iter__(self):
        """
        @summary: 迭代器，生成迭代对象时调用，返回值必须是对象自己,然后for可以循环调用next方法
        """
        print("__iter__")
        return self

    def __next__(self):
        """
        @summary: 每一次for循环都调用该方法（必须存在）
        """
        self.start_num += 1
        if self.start_num >= self.num:
            raise StopIteration()
        return self.start_num


if __name__ == '__main__':
    # 内置函数range()常用于遍历数字序列，该函数可以生成算术级数：

    # class range(stop)
    # class range(start, stop[, step])
    print(type(range(5)))
    r1 = range(5)
    print(r1.__len__())
    print(len(r1))
    print(r1.start, r1.stop, r1.step)
    print('----')
    for i in range(5):
        print(i)

    # for … in … 这个语句其实做了两件事。
    # 第一件事是获得一个可迭代器，即调用了__iter__()函数。 第二件事是循环的过程，循环调用__next__()函数。
    for i in A(10):
        print(i)

    # repr()函数将对象转化为供解释器读取的形式。
    # https: // www.runoob.com / python / python - func - repr.html
    # 参数：object 返回值：返回一个对象的 string 格式。
    s = 'RUNOOB'
    s1 = "RUNOOB"
    print(repr(s))
    print(repr(s1))

    dict = {'a': 'b', 'c': 'd', 'e': 'f'}
    dict = repr(dict)
    print(dict)

    # reversed函数返回一个反转的迭代器。
    # https: // www.runoob.com / python3 / python3 - func - reversed.html
    # 参数 seq -- 要转换的序列，可以是 tuple, string, list 或 range。
    seqString = "abcdefg"
    print(type(reversed(seqString)))
    for x in reversed(seqString):
        print(x)
    # 字符串
    seqString = 'Runoob'
    print(list(reversed(seqString)))

    # 元组
    seqTuple = ('R', 'u', 'n', 'o', 'o', 'b')
    print(list(reversed(seqTuple)))

    # range
    seqRange = range(5, 9)
    print(list(reversed(seqRange)))

    # 列表
    seqList = [1, 2, 4, 3, 5]
    print(list(reversed(seqList)))
    # 返回number舍入到小数点后ndigits位精度的值。 如果ndigits被省略或为None，则返回最接近输入值的整数。
    v = round(2.676, 2)
    print(v)

    # pow(base, exp[, mod])
    print(pow(10, 2, mod=7))
    print(pow(38, -1, mod=97))

    obj = object()
    """"
    返回一个不带特征的新对象。object 是所有类的基类。它带有所有 Python 类实例均通用的方法。本函数不接受任何参数。
    
    注解 由于 object 没有 __dict__，因此无法将任意属性赋给 object 的实例。
    """
    # obj.x = 23 error

    """
    oct(x)
    将一个整数转变为一个前缀为“0o”的八进制字符串。结果是一个合法的 Python 表达式。
    如果 x 不是 Python 的 int 对象，那它需要定义 __index__() 方法返回一个整数。一些例子：
    """
    oct(8)
