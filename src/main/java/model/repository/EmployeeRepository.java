    package model.repository;

    import model.dao.EmployeeDao;
    import model.domain.Employee;

    import java.util.List;
    import java.util.Optional;

    public class EmployeeRepository
    {
        private final EmployeeDao employeeDao;

        public  EmployeeRepository(EmployeeDao employeeDao){
            this.employeeDao = employeeDao;
        }

        public void save(Employee employee) {
            employeeDao.save(employee);
        }

        public List<Employee> findAll(){
            return employeeDao.findAll();
        }

        public Optional<Employee> findById(Long id) {
            return employeeDao.findById(id);
        }

        public boolean existsById(Long id) {
            return employeeDao.existsById(id);
        }

        public void update(Employee employee) {
            employeeDao.update(employee);
        }

        public void deleteById(Long id) {
            employeeDao.deleteById(id);
        }

    }
