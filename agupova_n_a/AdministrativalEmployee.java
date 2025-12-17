package agupova_n_a;

public class AdministrativalEmployee extends Employee {

	/**
	 * 
	 * @param ssNo
	 * @param name
	 * @param email
	 */
	public AdministrativalEmployee(int ssNo, String name, String email) {
		super(ssNo, name, email);
	}

	static class Main {
		public static void main(String[] args) {
			Employee admin = new AdministrativalEmployee(1, "Агупова Наталья", "test@gmail.com");
			Faculty faculty = new Faculty(new AdministrativalEmployee(2, "Александр Крыловецкий", "fcs@vsu.ru"), "ФКН");
			ResearchEmployee sciEmpl = new ResearchEmployee(3, "Михаил Косенко", "kosenko@vsu.ru", "Компьютерная графика");
			String adminString = admin.toString();
			String facultyString = faculty.toString();
			String sciEmplString = sciEmpl.toString();
			System.out.println(adminString);
			System.out.println(facultyString);
			System.out.println(sciEmplString);
			sciEmpl.setEmail("kosenkoMcat@vsu.ru");
			admin.setSsNo(4);
			sciEmpl.setFieldOfStudy("Компьютерная геометрия и графика");
			faculty.setName("Факультет компьютерных наук");
			System.out.println();
			System.out.println(admin);
			System.out.println(sciEmpl);
			System.out.println(faculty);
		}
	}
}