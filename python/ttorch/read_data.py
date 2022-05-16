from torch.utils.data import Dataset

from PIL import Image

import os


class MyData(Dataset):
    pass


if __name__ == '__main__':
    img = Image.open("/Volumes/T7/demo_java/python/dataset/train/ants/5650366_e22b7e1065.jpg")
    img.show()
    print()
