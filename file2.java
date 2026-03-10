public void getUser() {
    String id = "123";

    String query = "SELECT * FROM users WHERE id = " + id;

    database.execute(query);
}
