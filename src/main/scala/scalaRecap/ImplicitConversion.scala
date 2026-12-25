package scalaRecap

/**
 * Created by Shyamrao on Jul 11, 2026.
 */

object ImplicitConversion extends App {


  case class Person(name: String) {
    def greet = println("Hi I am shyam")
  }

  
  implicit def stringConversion(name: String) = Person(name)
  "name".greet


}
