package part2dataframes

import org.apache.spark.sql.{Row, SparkSession}
import org.apache.spark.sql.types.{DoubleType, LongType, StringType, StructField, StructType}

/**
 * Created by Shyamrao on Jul 12, 2026.
 */

object DataFramesBasics extends App {

  val spark = SparkSession.builder()
    .appName("DataFrames Basics")
    .config("spark.master", "local")
    .getOrCreate()


  val firstDF = spark.read
    .format("json")
    .option("inferSchema", "true")
    .load("src/main/resources/data/cars.json")

  //  firstDF.show()
  firstDF.printSchema()


  val longType = LongType


  //schema
  // schema
  val carsSchema = StructType(Array(
    StructField("Name", StringType),
    StructField("Miles_per_Gallon", DoubleType),
    StructField("Cylinders", LongType),
    StructField("Displacement", DoubleType),
    StructField("Horsepower", LongType),
    StructField("Weight_in_lbs", LongType),
    StructField("Acceleration", DoubleType),
    StructField("Year", StringType),
    StructField("Origin", StringType)
  ))


  val carsDF = spark.read
    .format("json")
    .schema(carsSchema)
    .load("src/main/resources/data/cars.json")


  val myRow = Row("A", 25)

  val cars = Seq(
    ("chevrolet chevelle malibu", 18, 8, 307, 130, 3504, 12.0, "1970-01-01", "USA"),
    ("buick skylark 320", 15, 8, 350, 165, 3693, 11.5, "1970-01-01", "USA"),
    ("plymouth satellite", 18, 8, 318, 150, 3436, 11.0, "1970-01-01", "USA"),
    ("amc rebel sst", 16, 8, 304, 150, 3433, 12.0, "1970-01-01", "USA"),
    ("ford torino", 17, 8, 302, 140, 3449, 10.5, "1970-01-01", "USA"),
    ("ford galaxie 500", 15, 8, 429, 198, 4341, 10.0, "1970-01-01", "USA"),
    ("chevrolet impala", 14, 8, 454, 220, 4354, 9.0, "1970-01-01", "USA"),
    ("plymouth fury iii", 14, 8, 440, 215, 4312, 8.5, "1970-01-01", "USA"),
    ("pontiac catalina", 14, 8, 455, 225, 4425, 10.0, "1970-01-01", "USA"),
    ("amc ambassador dpl", 15, 8, 390, 190, 3850, 8.5, "1970-01-01", "USA")
  )

  case class Student(name:String,age:Int)

  val listOfStudent = Seq(
    Student("A",10)
  )

  val manualCarsDF = spark.createDataFrame(listOfStudent)

//  manualCarsDF.show()


  /***
   * Exercise
   * 1) Create manual DF describing smartphones
   *  -make
   *  -model
   *  -screen dimension
   *  -camera
   *
   *  2) Read another file from the data/ folder, e.g, movies.json
   *   - print its schema
   *   - count the number of rows, call count()
   */


  case class SmartPhone(make:String,model:String,screenDemension:String,camera:Int)

  val smartPhoneData  = Seq(
    SmartPhone("India","MP001","12:14",25),
    SmartPhone("India","MP002","12:14",21),
  )

  val manualSmartPhoneDf = spark.createDataFrame(smartPhoneData)

  manualSmartPhoneDf.show()


  val readMoviesFile= spark.read
    .format("json")
    .option("inferSchema",true)
    .load("src/main/resources/data/movies.json")


  readMoviesFile.count()




}
