object Queries {
  def query_1(db: Database, ageLimit: Int, cities: List[String]): Option[Table] = {
    db.selectTables(List("Customers")).map(_.tables.head // iau elementele din baza de date Customers
      .filter(Field("age", _.toInt > ageLimit) // pun filtru ca varsta sa fie mai mare decat ageLimit
        && Any(cities.map(city => Field("city", _ == city)))) // si ca orasul sa fie in lista de orase
      .sort("id") // si sortez crescator dupa id
    )
  }

  def query_2(db: Database, date: String, employeeID: Int): Option[Table] = {
    db.selectTables(List("Orders")).map(_.tables.head // iau elementele din baza de date Orders
    .filter(Field("date", _ > date)  // pun filtru ca data sa fie mai mare decat data ceruta
      && Field("employee_id", _.toInt != employeeID)) // si ca id-ul angajatului sa fie diferit de cel dat
    .select(List("order_id", "cost")) // selectez din tabel doar order_id si cost
      .sort("cost", false)) // si sortez descrescator dupa cost
  }

  def query_3(db: Database, minCost: Int): Option[Table] = {
    db.selectTables(List("Orders")).map(_.tables.head // iau elementele din baza de date Orders
    .filter(Field("cost", _.toInt > minCost)) // pun filtru ca costul sa fie mai mare decat minCost
    .select(List("order_id", "employee_id", "cost")) // selectez din tabel doar order_id, employee_id si cost
    .sort("employee_id") // sortez crescator dupa employee_id
    )
  }
}
