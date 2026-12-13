class DatabaseConnection{
    private static DatabaseConnection instance;
    private DatabaseConnection(){

    }
    public static DatabaseConnection getInstance(){
        if(instance == null){
            synchronized(DatabaseConnection.class){
                instance = new DatabaseConnection();
            }
        }
        return instance;
    }

    public void getQuery(String query){
        System.out.println(query);
    }

}

class SingletonDemo{
    public static void main(String[] args){
        DatabaseConnection db = DatabaseConnection.getInstance();
        System.out.println(db);
        db.getQuery("select * from users");
        //  DatabaseConnection db1 = new DatabaseConnection();// provides error
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        System.out.println(db1);


    }
}