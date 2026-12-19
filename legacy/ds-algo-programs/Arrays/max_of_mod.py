"""
Program
Find maximum value of expression | A[i]-[j] |+| i-j | for i!=j

Solution-> Time Complexity -> O(n)
|A[i]-[j]| = |A[j]-[i] |
|i-j|=|j-i|
|A[i]-[j]| + |i-j| = |A[j]-[i]| + |j-i|
  S(i,j)           =      S(j,i)
So if we consider terms for which i<j, then i>j terms would also get covered.
Considering terms where i<j:
Case 1: A[i] < A[j]
S=|A[i]-A[j]| + |i-j|
 =(A[j]-A[i]) + (j-i)
 = (A[j]+j) - (A[i]+i)
max(S)=max(A[j]+j)-min(A[i]+i)

Case 2: A[i] > A[j]
S=|A[i]-A[j]| + |i-j|
 =(A[i]-A[j]) + (j-i)
 = (A[i]-i) - (A[j]-j)
max(S)=max(A[i]-i) - min(A[j]-j)

So we will find max and min 
For all k 0->n:
A[k]+k and A[k]-k

"""

n=int(input('Enter number of terms\n'))
A=[int(x) for x in input('Enter terms delimited by space\n').split()]
max1=A[0]
max2=A[0]
min1=A[0]
min2=A[0]
for i in range(0,n):
    max1=max(A[i]+i,max1)
    min1=min(A[i]+i,min1)
    max2=max(A[i]-i,max2)
    min2=min(A[i]-i,min2)
print(max(max1-min1,max2-min2))