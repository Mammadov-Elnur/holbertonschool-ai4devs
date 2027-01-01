a = 5
b = 4
def sum(m,n):
	new_variable = m + n
	return new_variable
c = sum(a,b)
a = a * 2
b = b * 3
d = sum(a,b)
e = sum(c,d)
print(e)