case class Database(tables: List[Table]) {
  // TODO 3.0
  override def toString: String = {
    if (tables.isEmpty) {
      ""
    } else {
      tables.map(_.toString).mkString("\n")
    }
  }

  // TODO 3.1
  def insert(tableName: String): Database = {
    if (tables.exists(_.tableName == tableName)) this // daca tabelul exista deja, nu fac nimic
    else {
      val newTable = Table(tableName, List()) // creez un nou tabel cu numele dat
      Database(tables :+ newTable) // il adaug in baza de date
    }
  }

  // TODO 3.2
  def update(tableName: String, newTable: Table): Database = {
    if(!tables.exists(_.tableName == tableName)){ // daca tabelul nu exista
      this // nu fac nimic
    } else { // daca exista
      val updatedTables = tables.map { // chiar daca fac map, modific doar tabelul dat
        case table if table.tableName == tableName => newTable // daca numele corespunde il schimb
        case table => table // altfel, ramane nemodificat
      }
      Database(updatedTables) // returnez baza de date actualizata
    }
  }
  // TODO 3.3
  def delete(tableName: String): Database = {
    if(tables.exists(_.tableName == tableName)) {
      val updatedTables = tables.filterNot(_.tableName == tableName) // elimin din baza de date tabelul dat
      Database(updatedTables) // returnez noua lista de tabeluri
    } else {
      this // altfel, nu fac nimic
    }
  }

  // TODO 3.4
  def selectTables(tableNames: List[String]): Option[Database] = {
    val verifyAllTablesExist = tableNames.map {
      tableName => tables.exists(_.tableName == tableName) // verific daca toate tabelele exista
    }
    if(verifyAllTablesExist.contains(false)) None // daca nu exista toate tabelele, returnez None
    else {
      val selectedTables = tables.filter(table => tableNames.contains(table.tableName)) // selectez tabelele dorite
      Some(Database(selectedTables)) // returnez baza de date cu tabelele selectate
    }
  }

  // TODO 3.5
  // Implement indexing here
  def apply(idx: Int): Table = tables(idx) // returnez tabelul de la indexul dat
}
