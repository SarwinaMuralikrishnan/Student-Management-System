
public class Student 
{

    private int id;
    private String name;
    private String department;
    private double marks;

    public Student() 
    {
        id = 0;
        name = "";
        department = "";
        marks = 0;
    }

    public Student(int id, String name, String department, double marks) 
    {
        setId(id);
        setName(name);
        setDepartment(department);
        setMarks(marks);
    }

    public int getId() 
    {
        return id;
    }

    public String getName() 
    {
        return name;
    }

    public String getDepartment() 
    {
        return department;
    }

    public double getMarks() 
    {
        return marks;
    }

    public void setId(int id) 
    {
        if (id > 0) 
        {
            this.id = id;
        }
    }

    public void setName(String name) 
    {
        if (name != null && !name.trim().isEmpty()) 
        {
            this.name = name;
        }
    }

    public void setDepartment(String department) 
    {
        if (department != null && !department.trim().isEmpty()) 
        {
            this.department = department;
        }
    }

    public void setMarks(double marks) 
    {
        if (marks >= 0 && marks <= 100) 
        {
            this.marks = marks;
        }
    }

    public void display() 
    {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);

        if (marks >= 40) 
        {
            System.out.println("Pass");
        }
        else 
        {
            System.out.println("Fail");
        }
    }

}
