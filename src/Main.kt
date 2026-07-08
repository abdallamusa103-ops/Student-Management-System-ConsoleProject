import java.io.File

fun main() {

    val students = mutableListOf<Student>()

    print("Enter Number of Students: ")

    val numOfStudents = readlnOrNull()?.toIntOrNull() ?: 0


    for (index in 1..numOfStudents) {

        println("\n---Student $index ---")
        print("Name: ")
        val studentName = readlnOrNull() ?: "Unknown"
        print("How many Subjects will you enter: ")
        val numOfStudentSubjects = readlnOrNull()?.toIntOrNull() ?: 0
        val studentSubjects = mutableMapOf<String, Int>()

        for (i in 1..numOfStudentSubjects) {


            print("Enter Subject $i : ")

            val subjectName = readlnOrNull() ?: "Unknown"

            print("Enter mark: ")
            var subjectMark = readlnOrNull()?.toIntOrNull() ?: -1

            while (subjectMark !in 0..100) {
                print("\nInvalid mark! Enter a Valid one Between 0 and 100:  ")

                subjectMark = readlnOrNull()?.toIntOrNull() ?: -1
            }


            studentSubjects[subjectName] = subjectMark
        }

        students.add(Student(studentName, studentSubjects))

    }

    students.sortByDescending { it.average }

    showSummaryReport(students)

    searchForStudent(students)
    println("\nPress 1 for saving the data of the students into a file ")
    val input = readlnOrNull()?.toIntOrNull() ?: 0
    if (input == 1)
    // save all students info into a file
        saveStudentsDataToFile(students)

}

data class Student(val name: String, val subjects: Map<String, Int>) {

    val average: Double
        get() = subjects.values.average()


    val grade: Char
        get() = when {

            average >= 85 -> 'A'
            average >= 70 -> 'B'
            average >= 50 -> 'C'
            else -> 'F'
        }

    val formattedSubjects: String
        get() = subjects.entries.joinToString(
            prefix = "[ ", separator = " , ", postfix = " ]"
        ) {
            "${it.key} : ${it.value}"
        }


}

fun showSummaryReport(students: List<Student>) {
    println("\n--- Summary Report ---\n")
    for ((index, student) in students.withIndex()) {
        println("${index + 1}. ${student.name}")



        println("Subjects: ${student.formattedSubjects}")

        println("Average: ${student.average}")

        println("Grade: ${student.grade}")
    }
}

fun searchForStudent(students: List<Student>) {

    print("\nEnter a student name to find :  ")
    val searchQuery = readlnOrNull() ?: "Null"

    val foundStudent = students.find { student -> student.name.equals(searchQuery, ignoreCase = true) }

    if (foundStudent != null) {
        println("Student is Found in System ")
        println("Name is: ${foundStudent.name}")


        println("Subjects: ${foundStudent.formattedSubjects}")

        println("Average: ${foundStudent.average}")

        println("Grade: ${foundStudent.grade}")
    } else {
        println("Student Not Found In System")
    }

}


fun saveStudentsDataToFile(students: List<Student>) {

    val studentsFile = File("StudentReport.txt")

    val fileContent = students.joinToString(separator = "\n\n ") {
        """
            Name: ${it.name}
            Subjects: ${it.formattedSubjects}
            Average: ${it.average}
            Grade: ${it.grade}
            
        """.trimIndent()


    }
    studentsFile.writeText(fileContent)
    println("\n Data successfully saved to StudentReport.txt!")

}





