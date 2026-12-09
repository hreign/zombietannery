"""Generates the item textures and mod icon from the vanilla texture templates."""
import pathlib

from png import read_png, write_png

ROOT = pathlib.Path(__file__).resolve().parent.parent
VANILLA = pathlib.Path(__file__).resolve().parent
TEXTURE_DIRS = [
    ROOT / "src/26x/resources/assets/zombietannery/textures/item",
    ROOT / "versions/1.21.1/src/main/resources/assets/zombietannery/textures/item",
]
ICON_DIRS = [
    ROOT / "src/26x/resources",
    ROOT / "versions/1.21.1/src/main/resources",
]


def recolor(pixels, mapping):
    return [[mapping.get(px[:3], px[:3]) + (px[3],) for px in row] for row in pixels]


def main():
    for out in TEXTURE_DIRS:
        out.mkdir(parents=True, exist_ok=True)

    hide = recolor(read_png(VANILLA / "rabbit_hide.png"), {
        (0x4E, 0x3A, 0x27): (0x2C, 0x3B, 0x24),
        (0x82, 0x60, 0x41): (0x4F, 0x62, 0x36),
        (0xA8, 0x80, 0x54): (0x6F, 0x84, 0x46),
        (0xB4, 0x8B, 0x5B): (0x87, 0x9B, 0x57),
        (0xC7, 0x9E, 0x67): (0xA6, 0xB9, 0x6C),
    })

    leather = read_png(VANILLA / "leather.png")
    rotten = recolor(leather, {
        (0x3D, 0x1C, 0x10): (0x26, 0x30, 0x1C),
        (0x54, 0x27, 0x16): (0x3A, 0x4B, 0x28),
        (0x89, 0x3B, 0x25): (0x52, 0x62, 0x35),
        (0x9E, 0x49, 0x2A): (0x6B, 0x7C, 0x43),
        (0xC6, 0x5C, 0x35): (0x85, 0x97, 0x54),
        (0xD7, 0x6B, 0x43): (0x9D, 0xAE, 0x66),
    })

    wet = recolor(leather, {
        (0x3D, 0x1C, 0x10): (0x1C, 0x2A, 0x22),
        (0x54, 0x27, 0x16): (0x2C, 0x41, 0x36),
        (0x89, 0x3B, 0x25): (0x3F, 0x5A, 0x4B),
        (0x9E, 0x49, 0x2A): (0x52, 0x70, 0x5E),
        (0xC6, 0x5C, 0x35): (0x6B, 0x8B, 0x76),
        (0xD7, 0x6B, 0x43): (0x84, 0xA6, 0x8E),
    })

    # A few bright pixels to suggest water droplets.
    for x, y, color in [
        (6, 5, (0xB9, 0xE3, 0xCF)),
        (10, 6, (0x9F, 0xD0, 0xB6)),
        (7, 9, (0xA9, 0xD8, 0xBE)),
        (9, 11, (0x8F, 0xC4, 0xA9)),
    ]:
        wet[y][x] = color + (255,)

    # 128x128 mod icon: dark panel with a scaled-up rotten leather.
    icon = [[(0, 0, 0, 0)] * 128 for _ in range(128)]
    for y in range(128):
        for x in range(128):
            border = x < 4 or y < 4 or x >= 124 or y >= 124
            shade = (x + y) // 8 % 3
            base = [(0x23, 0x30, 0x1E), (0x27, 0x35, 0x22), (0x2B, 0x3A, 0x25)][shade]
            icon[y][x] = (base[0], base[1], base[2], 255) if not border else (0x45, 0x5A, 0x35, 255)
    for y in range(16):
        for x in range(16):
            px = rotten[y][x]
            if px[3] == 0:
                continue
            for dy in range(6):
                for dx in range(6):
                    icon[16 + y * 6 + dy][16 + x * 6 + dx] = px

    for out in TEXTURE_DIRS:
        write_png(out / "rotten_hide.png", hide)
        write_png(out / "rotten_leather.png", rotten)
        write_png(out / "wet_rotten_leather.png", wet)
    for out in ICON_DIRS:
        write_png(out / "icon.png", icon)

    print("textures written")


if __name__ == "__main__":
    main()
