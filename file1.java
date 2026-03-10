public void getUser(HttpServletRequest request) {
    String id = request.getParameter("id");   // SOURCE

    String query = "SELECT * FROM users WHERE id = " + id;

    database.execute(query);                  // SINK
}
