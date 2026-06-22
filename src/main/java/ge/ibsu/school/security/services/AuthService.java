package ge.ibsu.school.security.services;
import ge.ibsu.school.dto.AuthResponse;
import ge.ibsu.school.dto.LoginRequest;
import ge.ibsu.school.dto.RegisterRequest;
import ge.ibsu.school.entities.*;
import ge.ibsu.school.repositories.*;
import ge.ibsu.school.security.config.JwtService;
import jakarta.transaction.Transactional;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final TeacherRepository teacherRepository;
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository userRepository, TeacherRepository teacherRepository,
                       StudentRepository studentRepository, PasswordEncoder passwordEncoder,
                       JwtService jwtService, AuthenticationManager authenticationManager) {
        this.userRepository = userRepository;
        this.teacherRepository = teacherRepository;
        this.studentRepository = studentRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.authenticationManager = authenticationManager;
    }

    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (request.getFirstName() == null || request.getFirstName().isBlank())
            throw new IllegalArgumentException("FIRST_NAME_REQUIRED");
        if (request.getLastName() == null || request.getLastName().isBlank())
            throw new IllegalArgumentException("LAST_NAME_REQUIRED");
        if (request.getEmail() == null || request.getEmail().isBlank())
            throw new IllegalArgumentException("EMAIL_REQUIRED");
        if (request.getPassword() == null || request.getPassword().isBlank())
            throw new IllegalArgumentException("PASSWORD_REQUIRED");
        if (request.getRole() == null || request.getRole().isBlank())
            throw new IllegalArgumentException("ROLE_REQUIRED");
        if (userRepository.findByEmail(request.getEmail()).isPresent())
            throw new IllegalArgumentException("EMAIL_ALREADY_EXISTS");

        User user = new User();
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.valueOf(request.getRole().toUpperCase()));
        userRepository.save(user);

        if (user.getRole() == Role.TEACHER) {
            Teacher teacher = new Teacher();
            teacher.setUser(user);
            teacher.setPhone(request.getPhone());
            teacher.setSpecialization(request.getSpecialization());
            teacherRepository.save(teacher);
        } else if (user.getRole() == Role.STUDENT) {
            Student student = new Student();
            student.setUser(user);
            student.setPhone(request.getPhone());
            student.setClassName(request.getClassName());
            studentRepository.save(student);
        }

        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user.getRole().name(), user.getFirstName(), user.getLastName());
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("USER_NOT_FOUND"));
        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user.getRole().name(), user.getFirstName(), user.getLastName());
    }
}
