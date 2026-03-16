import scala.io.Source
import java.io.PrintWriter

object RoadProcessor {

  def normalize(name: String): String = {
    val lower = name.toLowerCase.trim

    if (lower.contains("mg")) "Mahatma Gandhi Road"
    else if (lower.contains("outer ring")) "Outer Ring Road"
    else if (lower.contains("orr")) "Outer Ring Road"
    else name
  }

  def main(args: Array[String]): Unit = {

    val input = Source.fromFile("data/roads.csv").getLines().drop(1)

    val writer = new PrintWriter("output/normalized_roads.csv")

    writer.println("road_id,normalized_name")

    input.foreach { line =>
      val parts = line.split(",")
      val id = parts(0)
      val name = parts(1)

      val normalized = normalize(name)

      writer.println(s"$id,$normalized")
    }

    writer.close()

    println("Processing complete")
  }
}
