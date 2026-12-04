create database acc_db; 
go

use acc_db; 
go

create table customer(
ID varchar(15) primary key, CustomerType varchar(15), Password varchar(30), FirstName varchar(30),
LastName varchar(30), Contact varchar(15), Address varchar(50), Other varchar (50)
);

create table account(
AccNo varchar (7) primary key,  CustomerID  varchar(15) foreign key references customer(id),
AccType varchar(30), BranchName varchar(30), Balance decimal
);

create table transactions(
Type varchar(30), Amount decimal, Date date, Time time, AccountNo varchar(7) foreign key references account(accNo), CustomerID varchar(15) foreign key references customer(id)
);
