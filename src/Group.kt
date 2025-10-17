class Group {
    var groupName: String = "Без названия"
    val students = mutableListOf<Student>()

    init {
        println("Создана группа")
    }

    fun addStudent(student: Student) {
        students.add(student)
        println("Студент ${student.name} добавлен в группу $groupName")
    }

    fun listStudents() {
        println("\nСтуденты группы $groupName:")
        for (student in students) {
            student.introduce()
        }
    }

    fun celebrateBirthdays() {
        println("\nВ группе $groupName празднуют дни рождения!")
        for (student in students) {
            student.haveBirthday()
        }
    }
}

fun testGroup() {
    val ivan = Student()
    ivan.name = "Ваня"
    ivan.age = 19

    val denis = Student()
    denis.name = "Денис"
    denis.age = 20

    val group = Group()
    group.groupName = "ИСП-232"

    group.addStudent(ivan)
    group.addStudent(denis)

    group.listStudents()

    group.celebrateBirthdays()

    group.listStudents()
}