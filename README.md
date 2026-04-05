# Scala In-Memory Relational Database Engine

A lightweight, purely functional, in-memory relational database engine developed in **Scala**. This project simulates core database management operations, providing a robust SQL-like Query Language via a custom-built Domain Specific Language (DSL).

## 🚀 Key Technical Architecture

### 1. Tabular Data Representation
The database natively handles tabular data structures in an immutable functional paradigm:
* **Rows & Tables:** Data rows are represented as `Map[String, String]` mapping column names to values. Tables are encapsulated as case classes containing a list of rows.
* **Core Operations:** Implements standard database manipulation operations without side effects: `insert`, `update`, `delete`, `sort` (Ascending/Descending), and column `select` projections.
* **CSV Parsing:** Contains a built-in serialization/deserialization engine to seamlessly translate CSV strings into Table objects and vice versa.

### 2. Functional Filter AST (Abstract Syntax Tree)
Complex `WHERE` clauses are evaluated using a custom Abstract Syntax Tree architecture:
* **Filter Conditions:** Utilizes a `FilterCond` trait with concrete implementations for `Field`, `Compound`, `Not`, `Any`, and `All`.
* **Boolean Logic:** Supports complex conditional logic by leveraging implicit operator overloading (`&&`, `||`, `===`, `!`), allowing developers to write highly readable, composable query predicates.
* **Option Monad:** Error handling and missing data evaluations are safely managed using Scala's `Option` type, preventing runtime exceptions during evaluation.

### 3. Database Management System
Manages the lifecycle of multiple interconnected tables within a single context:
* **The `Database` Object:** Acts as the primary container, maintaining a `List[Table]`.
* **Schema Management:** Supports creating tables (`insert`), dropping tables (`delete`), modifying entire tables (`update`), and extracting subsets of the database schema (`selectTables`).
* **Syntactic Sugar:** Implements the `apply(idx: Int)` method for both `Database` and `Table` instances, allowing intuitive index-based lookups.

### 4. Query Execution Engine
A dedicated query interface that chains transformations to execute complex analytical requests (e.g., cross-referencing multi-conditional age/city constraints, and sorting aggregated outputs).

## 🛠️ Technology Stack
* **Language:** Scala 3
* **Build Tool:** sbt (Scala Build Tool)
* **Testing:** ScalaTest (`AnyFunSuite`, `BeforeAndAfterAll`)
* **Paradigms:** Pure Functional Programming, Abstract Syntax Trees (AST), Immutability, Monadic Error Handling (`Option`).

## ⚙️ Usage

To execute the test suite and validate the database engine's core functionality, run:
```bash
sbt test