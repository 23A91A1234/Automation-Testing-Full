public class Client {
    public static void main(String args[])
    {
        DbConnectionPool pool1= DbConnectionPool.getInstance("XYZ",10,"Bhavana");
        DbConnectionPool pool2= DbConnectionPool.getInstance("nhhdjk.com",5,"Mounika");
//        DbConnectionPool pool1=DbConnectionPool.getInstance(); //eager loading
    }

}
