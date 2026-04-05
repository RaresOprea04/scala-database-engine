import scala.language.implicitConversions

trait FilterCond {
  def eval(r: Row): Option[Boolean]

  // TODO 2.2
  def ===(other: FilterCond): FilterCond = {
    Equal(this, other)
  }
  def &&(other: FilterCond): FilterCond = {
    And(this, other)
  }
  def ||(other: FilterCond): FilterCond = {
    Or(this, other)
  }
  def unary_! : FilterCond = {
    Not(this)
  }
}

case class Field(colName: String, predicate: String => Boolean) extends FilterCond {
  override def eval(r: Row): Option[Boolean] =  {
    val item = r.get(colName) // iau valoarea din coloana cu numele colName
      item match { // verific daca am gasit valoarea
      case Some(value) => Some(predicate(value)) // aplic predicatul pe valoarea din coloana
      case None => None // daca nu gasesc
    }
  }
}

case class Compound(op: (Boolean, Boolean) => Boolean, conditions: List[FilterCond]) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = {
    val evaluatedConditions = conditions.map(_.eval(r)) // evaluez fiecare conditie pe rand
    if(evaluatedConditions.contains(None)) None // daca contine none returnez none
    else {
      val booleans = evaluatedConditions.map(_.get) // iau doar valorile de tip boolean
      Some(booleans.reduce(op)) // aplic operatorul pe toate valorile
    }
  }
}

case class Not(f: FilterCond) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = {
    f.eval(r) match { // evaluez conditia
      case Some(value) => Some(!value) // daca am gasit valoarea, o neghez
      case None => None // daca nu gasesc
    }
  }
}

def And(f1: FilterCond, f2: FilterCond): FilterCond = {
  Compound(_ && _, List(f1, f2)) // aplic operatorul && pe cele doua conditii
}
def Or(f1: FilterCond, f2: FilterCond): FilterCond = {
  Compound(_ || _, List(f1, f2)) // aplic operatorul || pe cele doua conditii
}
def Equal(f1: FilterCond, f2: FilterCond): FilterCond = {
  Compound(_ == _, List(f1, f2)) // aplic operatorul == pe cele doua conditii
}

case class Any(fs: List[FilterCond]) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = {
    val evaluatedConditions = fs.map(_.eval(r)) // evaluez fiecare conditie pe rand
    val booleans = evaluatedConditions.map(_.get) // iau doar rezultatele de tip boolean
    if (booleans.contains(true)) Some(true) // daca am gasit o valoare true, returnez true
    else if (booleans.contains(false)) Some(false) // daca nu am gasit nicio valoare true, dar am gasit false, returnez false
    else None // daca nu gasesc nimic
  }
}

case class All(fs: List[FilterCond]) extends FilterCond {
  override def eval(r: Row): Option[Boolean] = {
    val evaluatedConditions = fs.map(_.eval(r)) // evaluez fiecare conditie pe rand
    val booleans = evaluatedConditions.map(_.get) // iau doar rezultatele de tip boolean
    val allTrue = booleans.forall(_ == true) // verific daca toate valorile sunt true
    allTrue match {
      case true => Some(true) // daca toate sunt true, returnez true
      case false => Some(false) // daca nu toate sunt true, returnez false
    }

  }
}