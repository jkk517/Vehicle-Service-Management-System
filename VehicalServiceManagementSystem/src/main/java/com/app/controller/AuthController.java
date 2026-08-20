/*package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.Users;
import com.app.repository.UsersRepository;

@RestController
@RequestMapping("api/users")
public class UsersController {
	@Autowired
	private UsersRepository userRepo;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@PostMapping("/register")
	public String createUser(@RequestBody Users users)
	{
		users.setPassword(passwordEncoder.encode(users.getPassword()));
		userRepo.save(users);
		return "Users registered successfuly";
	}

	
	
	
	

}
*/

package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.app.dto.AuthResponse;
import com.app.dto.LoginRequest;
import com.app.dto.RegisterRequest;
import com.app.entity.Customer;
import com.app.entity.Mechanic;
import com.app.entity.Role;
import com.app.entity.Users;
import com.app.repository.CustomerRepository;
import com.app.repository.MechanicRepository;
import com.app.repository.UsersRepository;
import com.app.security.JwtService;
import com.app.service.CustomerService;

@RestController
@RequestMapping("api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;
    
    @Autowired
    private CustomerRepository customerRepo;
    
    @Autowired
    private MechanicRepository mechanicRepo;
    
    @Autowired
    private UsersRepository usersRepo;

    @Autowired
    private JwtService jwtService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest request) {

        if (usersRepo.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("Email already exists");
        }

        Users user = new Users();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        switch (request.getRole()) {

            case CUSTOMER:

                Customer customer = new Customer();
                customer.setCustomerName(request.getName());
                customer.setEmail(request.getEmail());
                customer.setPhoneNumber(request.getPhone());
                customer.setAddress(request.getAddress());
                customer.setUser(user);

                customerRepo.save(customer);
                break;

            case MECHANIC:

                Mechanic mechanic = new Mechanic();
                mechanic.setMechanicName(request.getName());
                mechanic.setPhoneNumber(request.getPhone());
                mechanic.setSpecialization(request.getSpecialization());
                mechanic.setUser(user);

                mechanicRepo.save(mechanic);
                break;

            case ADMIN:

                usersRepo.save(user);
                break;

            default:
                return ResponseEntity.badRequest().body("Invalid Role");
        }

        return ResponseEntity.ok("User Registered Successfully");
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
    	
    	System.out.println(request.getUsername() + ":"+request.getPassword());

        Authentication authentication =
                authenticationManager.authenticate(
                        new UsernamePasswordAuthenticationToken(
                                request.getUsername(),
                                request.getPassword()));

        UserDetails userDetails =
                (UserDetails) authentication.getPrincipal();

        String token = jwtService.generateToken(userDetails);

        return new AuthResponse(token);
    }
}