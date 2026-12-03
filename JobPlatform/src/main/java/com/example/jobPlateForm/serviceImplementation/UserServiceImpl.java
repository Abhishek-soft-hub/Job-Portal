package com.example.jobPlateForm.serviceImplementation;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.jobPlateForm.dto.UserDto;
import com.example.jobPlateForm.entity.User;
import com.example.jobPlateForm.exception.UserServiceException;
import com.example.jobPlateForm.repository.UserRepository;
import com.example.jobPlateForm.service.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {

		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Override
	public void createUser(UserDto userDto) {

		if (userRepository.existsByEmail(userDto.getEmail())) {
			throw new UserServiceException("Email is already registered", HttpStatus.CONFLICT);
		}

		if (userRepository.existsByMobileNumber(userDto.getMobileNumber())) {
			throw new UserServiceException("Mobile number is already registered", HttpStatus.CONFLICT);
		}

		User user = new User();
		user.setFirst_Name(userDto.getFirst_Name());
		user.setMiddle_Name(userDto.getMiddle_Name());
		user.setLast_Name(userDto.getLast_Name());
		user.setEmail(userDto.getEmail());
		user.setMobileNumber(userDto.getMobileNumber());
		user.setPassword(passwordEncoder.encode(userDto.getPassword()));
		user.setRole(userDto.getRole());
		user.setExperiance(userDto.getExperiance());
		user.setSkills(userDto.getSkills()

		);

		userRepository.save(user);
	}

	@Override
	public void deleteUser(int id) {

		User user = userRepository.findById(id)
				.orElseThrow(() -> new UserServiceException("User not found", HttpStatus.NOT_FOUND));

		userRepository.delete(user);
	}

	@Override
	public void updateUser(int id, UserDto userDto) {

		User existUser = userRepository.findById(id)
				.orElseThrow(() -> new UserServiceException("User not found", HttpStatus.NOT_FOUND));

		// Check whether another user already has this mobile number
		if (existUser.getMobileNumber() != userDto.getMobileNumber()
				&& userRepository.existsByMobileNumberAndUserIdNot(userDto.getMobileNumber(), id)) {

			throw new UserServiceException("Mobile number is already registered", HttpStatus.CONFLICT);
		}

		existUser.setMobileNumber(userDto.getMobileNumber());
		existUser.setRole(userDto.getRole());
		existUser.setExperiance(userDto.getExperiance());
		existUser.setFirst_Name(userDto.getFirst_Name());
		existUser.setMiddle_Name(userDto.getMiddle_Name());
		existUser.setLast_Name(userDto.getLast_Name());
		existUser.setSkills(userDto.getSkills());

		// Update this only if your DTO contains Address entities.
		existUser.setAddress(userDto.getAddress());

		userRepository.save(existUser);
	}

	@Override
	public User getUser(int id) {

		return userRepository.findById(id)
				.orElseThrow(() -> new UserServiceException("User not found", HttpStatus.NOT_FOUND));
	}

	@Override
	public List<User> getAllUser() {

		List<User> users = userRepository.findAll();

		if (users.isEmpty()) {
			throw new UserServiceException("Users not found", HttpStatus.NOT_FOUND);
		}

		return users;
	}

	@Override
	public String userLogin() {
		// TODO Auto-generated method stub
		return null;
	}

//	@Override
//	public void UpdateCredential(int id, User user) {
//		User existUser = userRepository.findById(id)
//				.orElseThrow(() -> new UserServiceException("User is not found", HttpStatus.NOT_FOUND));
//		existUser.setEmail(user.getEmail());
//		existUser.setMobileNumber(user.getMobileNumber());
//		existUser.setPassword(user.getPassword());
//		existUser.setRole(user.getRole());
//		userRepository.save(existUser);
//
//	}

}
