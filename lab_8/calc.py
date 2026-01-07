import math
import struct

def calculate(x):
    """Обчислює тангенс заданого значення x."""
    try:
        return (1 / math.tan(x)) / math.sin(7*x - 1)
    except ValueError as e:
        raise ValueError(f"Помилка обчислення тангенса: {e}")

def write_to_text_file(filename, data):
    """Записує дані у текстовий файл."""
    with open(filename, "w", encoding="utf-8") as file:
        for x, y in data:
            file.write(f"x: {x}, y: {y}\n")

def read_from_text_file(filename):
    """Зчитує дані з текстового файлу."""
    with open(filename, "r", encoding="utf-8") as file:
        return file.readlines()

def write_to_binary_file(filename, data):
    """Записує дані у двійковий файл."""
    with open(filename, "wb") as file:
        for x, y in data:
            file.write(struct.pack("ff", x, y))

def read_from_binary_file(filename):
    """Зчитує дані з двійкового файлу."""
    results = []
    with open(filename, "rb") as file:
        while chunk := file.read(8): 
            x, y = struct.unpack("ff", chunk)
            results.append((x, y))
    return results