
type Row = Map[String, String]
type Tabular = List[Row]

case class Table (tableName: String, tableData: Tabular) {
  
  // TODO 1.0
  def header: List[String] = {
    if(tableData.isEmpty) { // daca tabelul e gol
      List()
    } else {
      tableData.head.keys.toList // iau cheile din prima linie ca header
    }
  }
  def data: Tabular = tableData
  def name: String = tableName


  // TODO 1.1
  override def toString: String = {
    if(tableData.isEmpty) { // daca tabelul e gol
      ""
    } else {
      val headerStr = header.mkString(",") // iau headerul ca un string cu separare pe virgula
      val dataStr = tableData.map(_.values.mkString(",")).mkString("\n") // iau toate valorile din tabel ca un string
      s"$headerStr\n$dataStr" // concatenam headerul cu datele
    }
  }

  // TODO 1.3
  def insert(row: Row): Table = {
    if (tableData.contains(row)) this // daca exista deja linia in tabel, nu fac nimic
    else Table(tableName, tableData :+ row) // altfel, adaug linia la tabel
  }

  // TODO 1.4
  def delete(row: Row): Table = {
    if (tableData.contains(row)) Table(tableName, tableData.filterNot(_ == row)) // selectez doar liniile care nu s egale cu linia data
    else this // daca linia nu exista, returnez tabelul original
  }

  // TODO 1.5
  def sort(column: String, ascending: Boolean = true): Table = {
    val sortedData = if (ascending) { // daca sortez crescator
      tableData.sortBy(row => row.getOrElse(column, "")) // daca exista coloana, o iau, altfel iau un string gol
    } else { // daca sortez descrescator
      tableData.sortBy(row => row.getOrElse(column, "")).reverse
    }
    Table(tableName, sortedData) // pastrez numele tabelului si returnez datele sortate
  }

  // TODO 1.6
  def select(columns: List[String]): Table = {
    // pentru fiecare linie din tabel, iau doar coloanele dorite si fac un map din numele coloanei legat cu valoarea sa
    val data = tableData.map(row => columns.map(col => col -> row.getOrElse(col, "")).toMap)
    Table(tableName, data) // fac un tabel nou cu numele initial si datele dorite
  }

  // TODO 1.7
  def cartesianProduct(otherTable: Table): Table = ???
  
  // TODO 1.8
  def join(other: Table)(col1: String, col2: String): Table = ???

  // TODO 2.3
  def filter(f: FilterCond): Table = {
    val filtredData = tableData.filter(row => f.eval(row).get) // aplic filtrul pe fiecare linie si pastrez doar liniile care se potrivesc
    Table(tableName, filtredData) // creez un tabel nou cu numele initial si datele filtrate
  }
  
  // TODO 2.4
  def update(f: FilterCond, updates: Map[String, String]): Table = {
    val updatedData = tableData.map { row =>
      if (f.eval(row).get) { // daca linia se potriveste cu filtrul
        row ++ updates // actualizez linia cu noile valori
      } else {
        row // altfel, pastrez linia originala
      }
    }
    Table(tableName, updatedData) // creez un tabel nou cu numele initial si datele actualizate
  }

  // TODO 3.5
  // Implement indexing
  def apply(idx: Int): Row = tableData(idx) // returnez linia cu indexul dat
}

object Table {
  // TODO 1.2
  def fromCSV(csv: String): Table = {
    val lines = csv.split("\n").toList // separare pe linii
    val header = lines.head.split(",").toList // separare pe virgula
    val data = lines.tail.map(line => { // parcurgerea liniilor
      val values = line.split(",").toList // separare pe virgula a valorilor de pe linie
      header.zip(values).toMap // creez un map din header si valori
    })
    Table(lines.head, data) // returnez tabelul cu headerul si datele
  }

  // TODO 1.9
  def apply(name: String, s: String): Table = {
    val TableData = fromCSV(s).tableData // iau doar valorile din tabel
    Table(name, TableData) // returnez tabelul cu numele nou si valorile existente
  }
}