import java.util.ArrayList;
import java.util.List;

public class DbConnectionPool {
    private String url;
    private int maxPoolSize;
    private String password;
    private List<String>Connections;
    private static DbConnectionPool instance;
    private DbConnectionPool(String url,int maxPoolSize,String password)
    {
        this.url=url;
        this.maxPoolSize=maxPoolSize;
        this.password=password;
        this.Connections=new ArrayList<>(maxPoolSize);
    }
    public static DbConnectionPool getInstance(String url,int maxPoolSize,String password)
    {
        //double lock check method
        if(instance==null)
        {
            synchronized (DbConnectionPool.class)
            {
                if (instance == null)
                {
                    instance = new DbConnectionPool(url,maxPoolSize,password);
                }
            }
        }
        return instance;
    }
//    static{
//        instance=new DbConnectionPool("xyz",10,"bhavana");
//    }

}
