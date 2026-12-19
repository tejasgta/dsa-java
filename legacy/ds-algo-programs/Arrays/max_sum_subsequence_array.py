# Program to find max sum of subsequence of an array
n=int(input('Enter the number of elements in array\n'))
list_of_elements=[int(x) for x in input('Enter the elements delimited by space\n').split()]
prefix_=0
ans=list_of_elements[0]
for i in range(0,n):
    if prefix_<0:
        prefix_=0
    prefix_+=list_of_elements[i]
    if prefix_>ans:
        ans=prefix_
print(f"Maximum sum of subsequence of array={ans}")
