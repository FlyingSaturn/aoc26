object Day1_p1 {
  def main(args: Array[String]): Unit = {
    val filename = "../inputs/day1_p1.txt"
    val abc: List[Int] = scala.io.Source.fromFile(filename).getLines().map(_.trim.toInt).toList
    def evaluatelol(abc: List[Int], bcd: Map[Int, Int] = Map.empty): Map[Int, Int] = abc match {
        case Nil => bcd
        case h :: t => {
        val c : Int = bcd.getOrElse(h, 0)
        evaluatelol(t, bcd + (h -> (c + 1)))
    }}
    val ghi : Map[Int, Int] = evaluatelol(abc)
    val jkl : Map[Int, Int] = ghi - ghi.maxBy(_._2)._1
    var numbers : List[Int] = List.empty[Int]
    numbers = ghi.maxBy(_._2)._1 :: numbers
    numbers = jkl.maxBy(_._2)._1 :: numbers
    numbers = (jkl - jkl.maxBy(_._2)._1).maxBy(_._2)._1 :: numbers
    val res : Int = numbers.foldLeft(1)((m, n) => m * n)
    println(res)
  }
}
