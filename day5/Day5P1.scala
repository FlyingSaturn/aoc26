object Day5P1
{
  def main(args: Array[String]): Unit = {
    val filename = "../inputs/day5.txt"
    var buttons = Array.empty[String]
    for (line <- scala.io.Source.fromFile(filename).getLines())
    {
        val abc = line.split(" ")
        for (a<-abc) buttons = buttons:+a
    }
    val divide = """\[/(\d)\]""".r
      val multiply = """\[\*(\d)\]""".r
      val numbers = """\[(\d)\]""".r
      val octal = """\[oct\]""".r
      val backspace = """\[bksp\]""".r
      val changedigit = """\[(\d)\->(\d)\]""".r
      var fdef = Map.empty[String, Int => Int]
      for (button <- buttons)
      {
        fdef += (button -> (button match {
          case numbers(value) => {(a: Int, x: Int) => (a * 10 + x)}.apply(_:Int, value.toInt)
            case multiply(value) => {(a: Int, x: Int) => (a * x)}.apply(_:Int, value.toInt)
            case divide(value) => {(a: Int, x: Int) => (a / x)}.apply(_:Int, value.toInt)
            case octal() => {(a: Int) => a.toOctalString.toInt}
            case backspace() => {(a: Int) => a/10}
            case changedigit(oldvalue, newvalue) => {(a: Int, x:Int, y:Int) => a.toString().replace(x.toString(), y.toString()).toInt}.apply(_:Int, oldvalue.toInt, newvalue.toInt)
        }))
      }
      var checks = Set.empty[Int]
      for (i <- 0 until buttons.length) {
      for (j <- 0 until buttons.length) {
      for (k <- 0 until buttons.length) {
      checks = checks + fdef(buttons(k))(fdef(buttons(j))(fdef(buttons(i))(0)))
      checks = checks + fdef(buttons(i))(fdef(buttons(j))(0))
      checks = checks + fdef(buttons(i))(0)
      }}}
      println(checks.foldLeft(0)(_ + _))
  }
}
