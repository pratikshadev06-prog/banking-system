package bankApplication.service;

import java.util.List;
import java.util.Optional;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import bankApplication.model.User;
import bankApplication.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	UserRepository userrepository;

	public User registerUser(User user) {
		user.setBalance(0);

		Random random = new Random();

		Boolean checkUser = true;

		while (checkUser) {
			int accountno = random.nextInt(100000);

			Optional<User> availableUser = userrepository.findByAccountno(accountno);
			if (availableUser.isEmpty()) {
				user.setAccountno(accountno);
				checkUser = false;
			}

		}

		return userrepository.save(user);

	}

	public List<User> getAllUsers(User user) {

		return userrepository.findAll();
	}

	public String addBalance(Integer accountno, int amount) {
		Optional<User> availableUser = userrepository.findByAccountno(accountno);
		if (availableUser.isPresent()) {
			int updatedBalance = availableUser.get().getBalance() + amount;
			availableUser.get().setBalance(updatedBalance);
			userrepository.save(availableUser.get());
			return "your updated balance is " + updatedBalance;
		} else {
			return "please provide valid account number";
		}
	}

	public String withdrawBalance(Integer accountno, Integer amount) {
		Optional<User> availableUser = userrepository.findByAccountno(accountno);
		if (availableUser.isPresent()) {

			int balance = availableUser.get().getBalance();
			if (balance >= amount) {
				int updatedBalance = balance - amount;
				availableUser.get().setBalance(updatedBalance);
				userrepository.save(availableUser.get());
				return "your updated balance is " + updatedBalance;
			} else {
				return "insufficient balance" + balance;
			}

		} else {
			return "please provide valid account number";
		}

	}

	public String TransferAmount(Integer fromAccountno, Integer toAccountno, Integer amount) {

		Optional<User> availablefromUser = userrepository.findByAccountno(fromAccountno);
		Optional<User> availableToUser = userrepository.findByAccountno(toAccountno);
		if (availablefromUser.isPresent() && (availableToUser.isPresent())) {
			if (availablefromUser.get().getBalance() >= amount) {
				int updatedBalancefromUser = availablefromUser.get().getBalance() - amount;
				availablefromUser.get().setBalance(updatedBalancefromUser);
				userrepository.save(availablefromUser.get());

				int updatedBalanceofToUser = availableToUser.get().getBalance() + amount;
				availableToUser.get().setBalance(updatedBalanceofToUser);
				userrepository.save(availableToUser.get());

				return amount + "transferred successfully ";

			} else {
				return "please check your balance";
			}

		} else {
			return "please check your given account numbers ";
		}

	}

	public User getUserData(Integer accountno) {

		return userrepository.findByAccountno(accountno).get();
	}

}
