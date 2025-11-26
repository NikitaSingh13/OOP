"""
-Generators are one of the most powerful and memory-efficient tools in Python,
-generators is a special type of iterators. 
-they use yield keyword to produce a series of values lazily which means they generate
the values on the fly and do not store them in memory

--steps
1. create a generator object 
2. write a function where you can use yield in place of print or return and yes we can have multiple yield at the same time
3.call it with next keyword as it is just an iterator


--usecase
1. useful for reading large files because theyt allow u to process one line at a time withouyt loasing the entire file into memory

"""

# def my_generator():
#     yield 1
#     yield 2
#     yield 3

# gen_obj = my_generator()
# print(next(gen_obj))
# print(next(gen_obj))

# --------------------------------------------

# def square(n):
#     for i in range(n):
#         yield i*i

# gen = square(5)

# print(next(gen))
# print(next(gen))
# print(next(gen))
# print(next(gen))
# print(next(gen))

#---------------------------------------------

