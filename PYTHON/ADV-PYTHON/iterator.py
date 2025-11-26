"""
iteratoors are advanced concepts that allow for efficient loopinh
and memory management. iteratots provide a way to access elements of a collection sequentially without wxposing the underlying character

Large data / memory efficiency
Iterators can generate items one by one without storing the whole list in memory. Example: reading a huge file line by line.
"""


list = [1,2, 3, 4,5]
iterator = iter(list)
print(next(iterator))
print(next(iterator))
