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
    for (button <- buttons) println(button)
    val divide = """\[/([0-9])\]""".r
      val multiply = """\[\*([0-9])\]""".r
      val numbers = """\[([0-9])\]""".r
      val octal = """oct""".r
      val backspace = """bksp""".r
      val changedigit = """\[(\d)\->(\d)\]""".r
      for (button <- buttons)
      {
        button match 
        {
            case numbers(value) => println(s"Lone number: $value")
            case multiply(value) => println(s"Multiply by $value")
            case divide(value) => println(s"Divide by $value")
            case octal() => println(s"Octal: $button")
            case backspace() => println(s"Backspace: $button")
            case changedigit(oldvalue, newvalue) => println(s"Change from $oldvalue to $newvalue")
            case _ => println(s"something else: $button")
        }
      }
  }
}
