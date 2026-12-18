# -*- coding: utf-8 -*-
# 生成 finalsword 的海晶锭与两种流体贴图
import os
import random
from PIL import Image

base = os.path.dirname(os.path.abspath(__file__))
assets = os.path.join(base, "res", "assets", "finalsword", "textures")
os.makedirs(os.path.join(assets, "item"), exist_ok=True)
os.makedirs(os.path.join(assets, "fluid"), exist_ok=True)

# ---------- 海晶锭 16x16（沿用海洋锭的锭形轮廓，换蓝紫/青色） ----------
shape = [
    "................",
    "................",
    "..........oo....",
    ".......ooo++o...",
    "....ooo++++++o..",
    ".ooo+++++##+++o.",
    "o#+++##+++++##+o",
    "o+####+++###+o+o",
    "o++######++oo++o",
    "o+++##++oooo+++o",
    "o+++#+oooo+++oo.",
    ".o++++ooo+ooo...",
    "..o++ooooo......",
    "...oooo.........",
    "................",
    "................",
]
palette = {
    "o": (24, 16, 58, 255),
    "+": (86, 68, 172, 255),
    "#": (190, 174, 255, 255),
}
img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
px = img.load()
for y, row in enumerate(shape):
    for x, ch in enumerate(row):
        if ch in palette:
            px[x, y] = palette[ch]
# 顶部与中间做一点青色高光
for (x, y, c) in [(7, 4, (150, 232, 255, 255)), (8, 5, (150, 232, 255, 255)),
                  (7, 7, (220, 246, 255, 255)), (9, 8, (150, 232, 255, 255)),
                  (4, 6, (120, 200, 250, 255)), (11, 9, (120, 200, 250, 255)),
                  (5, 10, (110, 92, 200, 255))]:
    px[x, y] = c
img.save(os.path.join(assets, "item", "sea_crystal_ingot.png"))


def make_fluid(name, dark, mid, bright, light, seed):
    rng = random.Random(seed)
    for kind in ("still", "flowing"):
        im = Image.new("RGBA", (16, 16))
        p = im.load()
        for y in range(16):
            for x in range(16):
                t = y / 15.0
                # 纵向波动
                wave = 0.5 + 0.5 * __import__("math").sin((x * 0.9 + y * 1.7) + seed)
                v = 0.25 + 0.45 * wave + 0.3 * rng.random()
                if kind == "flowing":
                    v += 0.18 * (1 if (x + y) % 5 < 2 else -0.3)
                if v > 0.86:
                    col = light
                elif v > 0.62:
                    col = bright
                elif v > 0.38:
                    col = mid
                else:
                    col = dark
                p[x, y] = (col[0], col[1], col[2], 255)
        # 几条亮纹
        for y in range(16):
            xx = (y * 5 + seed) % 16
            if kind == "flowing":
                p[xx, y] = (light[0], light[1], light[2], 255)
            else:
                p[xx, y] = (bright[0], bright[1], bright[2], 255)
        im.save(os.path.join(assets, "fluid", f"{name}_{kind}.png"))


make_fluid("molten_ocean", (12, 60, 84), (24, 122, 148), (70, 196, 210), (190, 248, 250), 3)
make_fluid("molten_sea_crystal", (42, 26, 104), (98, 74, 196), (160, 132, 250), (226, 214, 255), 7)
print("textures ok")
