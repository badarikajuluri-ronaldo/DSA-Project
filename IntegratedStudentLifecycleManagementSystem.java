#include <stdio.h>
#include <stdlib.h>
#include <string.h>

#define MAX 100
#define TABLE_SIZE 10

/* ================= STUDENT STRUCTURE ================= */

typedef struct {
    int id;
    char name[50];
    float marks;
} Student;

Student students[MAX];
int n = 0;

/* ================= DISPLAY ================= */

void displayStudents() {
    if(n==0){
        printf("No records\n");
        return;
    }

    for(int i=0;i<n;i++) {
        printf("ID:%d Name:%s Marks:%.2f\n",
        students[i].id,students[i].name,students[i].marks);
    }
}

/* ================= ADD STUDENT ================= */

void addStudent() {

    printf("Enter ID: ");
    scanf("%d",&students[n].id);

    printf("Enter Name: ");
    scanf("%s",students[n].name);

    printf("Enter Marks: ");
    scanf("%f",&students[n].marks);

    n++;
}

/* ================= LINEAR SEARCH ================= */

int linearSearch(int id) {

    for(int i=0;i<n;i++)
        if(students[i].id==id)
            return i;

    return -1;
}

/* ================= BINARY SEARCH ================= */

int binarySearch(int id) {

    int low=0,high=n-1;

    while(low<=high){

        int mid=(low+high)/2;

        if(students[mid].id==id)
            return mid;

        else if(students[mid].id<id)
            low=mid+1;

        else
            high=mid-1;
    }

    return -1;
}

/* ================= BUBBLE SORT ================= */

void bubbleSort(){

    for(int i=0;i<n-1;i++)
        for(int j=0;j<n-i-1;j++)
            if(students[j].id>students[j+1].id){

                Student temp=students[j];
                students[j]=students[j+1];
                students[j+1]=temp;
            }
}

/* ================= INSERTION SORT ================= */

void insertionSort(){

    for(int i=1;i<n;i++){

        Student key=students[i];
        int j=i-1;

        while(j>=0 && students[j].id>key.id){
            students[j+1]=students[j];
            j--;
        }

        students[j+1]=key;
    }
}

/* ================= SELECTION SORT ================= */

void selectionSort(){

    for(int i=0;i<n-1;i++){

        int min=i;

        for(int j=i+1;j<n;j++)
            if(students[j].id<students[min].id)
                min=j;

        Student temp=students[i];
        students[i]=students[min];
        students[min]=temp;
    }
}

/* ================= MERGE SORT ================= */

void merge(Student arr[],int l,int m,int r){

    int i=l,j=m+1,k=0;
    Student temp[MAX];

    while(i<=m && j<=r){

        if(arr[i].id<arr[j].id)
            temp[k++]=arr[i++];

        else
            temp[k++]=arr[j++];
    }

    while(i<=m) temp[k++]=arr[i++];
    while(j<=r) temp[k++]=arr[j++];

    for(i=l,k=0;i<=r;i++,k++)
        arr[i]=temp[k];
}

void mergeSort(Student arr[],int l,int r){

    if(l<r){

        int m=(l+r)/2;

        mergeSort(arr,l,m);
        mergeSort(arr,m+1,r);
        merge(arr,l,m,r);
    }
}

/* ================= QUICK SORT ================= */

int partition(Student arr[],int low,int high){

    int pivot=arr[high].id;
    int i=low-1;

    for(int j=low;j<high;j++){

        if(arr[j].id<pivot){

            i++;

            Student temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }

    Student temp=arr[i+1];
    arr[i+1]=arr[high];
    arr[high]=temp;

    return i+1;
}

void quickSort(Student arr[],int low,int high){

    if(low<high){

        int pi=partition(arr,low,high);

        quickSort(arr,low,pi-1);
        quickSort(arr,pi+1,high);
    }
}

/* ================= STACK ================= */

char stack[MAX];
int top=-1;

void push(char c){
    stack[++top]=c;
}

char pop(){
    return stack[top--];
}

int isBalanced(char exp[]){

    top=-1;

    for(int i=0;exp[i];i++){

        if(exp[i]=='(')
            push('(');

        if(exp[i]==')'){

            if(top==-1)
                return 0;

            pop();
        }
    }

    if(top==-1)
        return 1;

    return 0;
}

/* ================= QUEUE ================= */

int queue[MAX];
int front=-1,rear=-1;

void enqueue(int id){

    if(front==-1)
        front=0;

    queue[++rear]=id;
}

void dequeue(){

    if(front>rear){
        printf("Queue Empty\n");
        return;
    }

    printf("Dequeued Student ID:%d\n",queue[front++]);
}

/* ================= HASHING ================= */

typedef struct{
    int id;
    char name[50];
}HashNode;

HashNode hashTable[TABLE_SIZE];

int hashFunction(int id){
    return id%TABLE_SIZE;
}

void insertHash(int id,char name[]){

    int index=hashFunction(id);

    hashTable[index].id=id;
    strcpy(hashTable[index].name,name);
}

void displayHash(){

    for(int i=0;i<TABLE_SIZE;i++){

        if(hashTable[i].id!=0)
            printf("Index %d -> %d %s\n",
            i,hashTable[i].id,hashTable[i].name);
    }
}

/* ================= PRIORITY QUEUE (HEAP) ================= */

int heap[MAX];
int size=0;

void insertHeap(int value){

    int i=++size;

    while(i>1 && heap[i/2]<value){

        heap[i]=heap[i/2];
        i/=2;
    }

    heap[i]=value;
}

void displayHeap(){

    for(int i=1;i<=size;i++)
        printf("%d ",heap[i]);
}

/* ================= MAIN MENU ================= */

int main(){

    int choice,id,index;
    char exp[100];

    while(1){

        printf("\n--- Student Lifecycle Management ---\n");

        printf("1.Add Student\n");
        printf("2.Display Students\n");
        printf("3.Linear Search\n");
        printf("4.Binary Search\n");
        printf("5.Bubble Sort\n");
        printf("6.Insertion Sort\n");
        printf("7.Selection Sort\n");
        printf("8.Merge Sort\n");
        printf("9.Quick Sort\n");
        printf("10.Queue Enqueue\n");
        printf("11.Queue Dequeue\n");
        printf("12.Check Balanced Expression (Stack)\n");
        printf("13.Insert Hash\n");
        printf("14.Display Hash Table\n");
        printf("15.Insert Heap (Marks Ranking)\n");
        printf("16.Display Heap\n");
        printf("17.Exit\n");

        scanf("%d",&choice);

        switch(choice){

            case 1: addStudent(); break;

            case 2: displayStudents(); break;

            case 3:
                printf("Enter ID:");
                scanf("%d",&id);
                index=linearSearch(id);
                if(index==-1) printf("Not Found\n");
                else printf("Found:%s\n",students[index].name);
                break;

            case 4:
                printf("Enter ID:");
                scanf("%d",&id);
                index=binarySearch(id);
                if(index==-1) printf("Not Found\n");
                else printf("Found:%s\n",students[index].name);
                break;

            case 5: bubbleSort(); break;
            case 6: insertionSort(); break;
            case 7: selectionSort(); break;
            case 8: mergeSort(students,0,n-1); break;
            case 9: quickSort(students,0,n-1); break;

            case 10:
                printf("Enter Student ID:");
                scanf("%d",&id);
                enqueue(id);
                break;

            case 11:
                dequeue();
                break;

            case 12:
                printf("Enter Expression:");
                scanf("%s",exp);
                if(isBalanced(exp))
                    printf("Balanced\n");
                else
                    printf("Not Balanced\n");
                break;

            case 13:
                printf("Enter ID:");
                scanf("%d",&id);
                printf("Enter Name:");
                scanf("%s",exp);
                insertHash(id,exp);
                break;

            case 14:
                displayHash();
                break;

            case 15:
                printf("Enter Marks:");
                scanf("%d",&id);
                insertHeap(id);
                break;

            case 16:
                displayHeap();
                break;

            case 17:
                exit(0);
        }
    }

    return 0;
}