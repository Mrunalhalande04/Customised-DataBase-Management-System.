import java.util.*;

class Employee
{
    public int Eno;
    public String Ename;
    public int Eage;
    public String Eaddress;
    public int Esalary;

    public static int Counter;

    static
    {
        Counter = 1;
    }

    public Employee(String B, int C, String D, int E)
    {
        Eno = Counter++;
        Ename = B;
        Eage = C;
        Eaddress = D;  
        Esalary = E;
    }

    public void DisplayInforation()
    {
        System.out.println(Eno+"\t"+Ename+"\t"+Eaddress+"\t\t  "+Eage+"\t"+Esalary);
    }
}

class DataBase
{
    public LinkedList <Employee>lobj;

    public DataBase()
    {
        System.out.println("DBMS started succesfully..");
        lobj = new LinkedList<Employee>();
    }

    protected void finalize()
    {
        System.out.println("Deallocating all resources of DBMS...");
        lobj.clear();
        lobj = null;
    }

    
    public void InsertIntoTable(String name, int age, String address, int salary)
    {
        Employee eobj = new Employee(name,age,address,salary);
        lobj.addLast(eobj);
        System.out.println("Record inserted succesfully into the table");
    }

    public void SelectStarFrom()
    {
        System.out.println("----------------------------------------------------------------");
        System.out.println("No\t Name \t Address \t Age \t Salary ");
        System.out.println("----------------------------------------------------------------");
        for(Employee eref : lobj)
        {
            eref.DisplayInforation();
        }
        System.out.println("----------------------------------------------------------------");
    }

   
    public void SelectSpecific(int id)
    {
        for(Employee eref : lobj)
        {
            if(eref.Eno == id)
            {
                eref.DisplayInforation();
                break;
            }
        }
    }

  
    public void SelectSpecific(String str)
    {
        for(Employee eref : lobj)
        {
            if(str.equals(eref.Ename))
            {
                eref.DisplayInforation();
                break;
            }
        }
    }

    
    public void DeleteData(int no)
    {
        int index = 0;
        boolean bFlag = false;

        for(Employee eref : lobj)
        {
            if(eref.Eno == no)
            {
                bFlag = true;
                break;
            }
            index++;
        }  

        if(bFlag == false)
        {
            System.out.println("Unable to remove the element as element is not there in database");
        }
        else
        {
            lobj.remove(index);
        }
    }

    
    public void DeleteData(String str)
    {
        int index = 0;
        boolean bFlag = false;

        for(Employee eref : lobj)
        {
            if(str.equals(eref.Ename))
            {
                bFlag = true;
                break;
            }
            index++;
        }  

        if(bFlag == false)
        {
            System.out.println("Unable to remove the element as element is not there in database");
        }
        else
        {
            lobj.remove(index);
        }
    }

    
    public void AggregateCount()
    {
        System.out.println("Number of records in the Employee table : "+lobj.size()); 
    }

    
    public void AggregateSum()
    {
        int iSum = 0;

        for(Employee eref : lobj)
        {
            iSum = iSum + eref.Esalary;
        }

        System.out.println("Summation of records in the Employee table : "+iSum); 
    }

    
        public void AggregateAvg()
    {
        int iSum = 0;

        for(Employee eref : lobj)
        {
            iSum = iSum + eref.Esalary;
        }

        System.out.println("Average of records in the Employee table : "+(iSum/ lobj.size())); 
    }

    
    public void AggregateMax()
    {
        int iMax = lobj.get(0).Esalary;

        for(Employee eref : lobj)
        {
            if(eref.Esalary > iMax)
            {
                iMax = eref.Esalary;
            }
        } 

        System.out.println("Maximum of records in the Employee table : "+iMax); 
    }

    
    public void AggregateMin()
    {
        int iMin = lobj.get(0).Esalary;

        for(Employee eref : lobj)
        {
            if(eref.Esalary < iMin)
            {
                iMin = eref.Esalary;
            }
        } 

        System.out.println("Minimum of records in the Employee table : "+iMin); 
    }

    
    public void UpdateRecord(int no, String address)
    {
        int index = 0;

        for(Employee eref : lobj)
        {
            if(eref.Eno == no)
            {
                eref.Eaddress = address;
                lobj.set(index,eref);
                break;
            }
            index++;
        }
    }
}

class DBMS
{
    public static void main(String Arg[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Welcome to DBMS");

        DataBase mobj = new DataBase();

        int iOption = 0;
        String name = "";
        int age = 0, salary = 0;
        String address = "";
        int id = 0;

        while(true)
        {
            System.out.println("-----------------------------------------------------");
            System.out.println("Please select your option based on your requirement");

            System.out.println("1 : Insert new record in the table");
            System.out.println("2 : Display all records from the table");
            System.out.println("3 : Display specific record from the table with ID");
            System.out.println("4 : Display specific record from the table with Name");
            System.out.println("5 : Delete the record from table with Name");
            System.out.println("6 : Count number of records from the table");
            System.out.println("7 : Summation of all records salaray");
            System.out.println("8 : Average of all records salaray");
            System.out.println("9 : Maximum of all records salaray");
            System.out.println("10 : Minimum of all records salaray");                
            System.out.println("11 : Update the existing record");     
            System.out.println("12 : Delete the table");
            System.out.println("13 : Terminate the Marvellous DBMS");
                       
            System.out.println("-----------------------------------------------------");
            iOption = sobj.nextInt();

            if(iOption == 1)
            {
                System.out.println("Enter the name of emplyee");
                name = sobj.next();

                System.out.println("Enter the age of emplyee");
                age = sobj.nextInt();
                
                System.out.println("Enter the salary of emplyee");
                salary = sobj.nextInt();

                System.out.println("Enter the address of emplyee");
                address = sobj.next();

                mobj.InsertIntoTable(name,age,address,salary);
            }
            else if(iOption == 2)
            {
                mobj.SelectStarFrom();
            }
            else if(iOption == 3)
            {
                System.out.println("Enter the employee ID whose data you want to display");
                id = sobj.nextInt();

                mobj.SelectSpecific(id);
            }
            else if(iOption == 4)
            {
                System.out.println("Enter the employee name whose data you want to display");
                name = sobj.next();

                mobj.SelectSpecific(name);   
            }
            else if(iOption == 5)
            {
                System.out.println("Enter the employee name that you want to delete");
                name = sobj.next(); 

                mobj.DeleteData(name);
            }
            else if(iOption == 6)
            {
                mobj.AggregateCount();
            }
            else if(iOption == 7)
            {
                mobj.AggregateSum();
            }
            else if(iOption == 8)
            {
                mobj.AggregateAvg();
            }
            else if(iOption == 9)
            {
                mobj.AggregateMax(); 
            }    
            else if(iOption == 10)
            {
                mobj.AggregateMin();
            }
            else if(iOption == 11)
            {
                System.out.println("Enter the ID of emplyee that you want to update");
                id = sobj.nextInt();

                System.out.println("Enter the new address");
                address = sobj.next();

                mobj.UpdateRecord(id,address); 
            }
            else if(iOption == 12)
            {
                mobj = null;
                System.gc();
                System.out.println("Database deleted succesfully");
            }            
            else if(iOption == 13)
            {
                System.out.println("Thank you for using DBMS");
                break;
            }
            else
            {
                System.out.println("Invalid option");
            }
        }
    }
}
