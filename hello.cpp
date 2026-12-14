#include<iostream>
using namespace std;
int main()
{
    int n;
    cout<<"enter the number";
    cin>>n;
    int i=1;
    while(i<=n)
    {
     int j=1;
     while(j<=i)
        {
            cout<<"*";
            j++;
        }
        cout<<endl;
        i++;
    }
    cout<<"Hello World";
    return 0;
}