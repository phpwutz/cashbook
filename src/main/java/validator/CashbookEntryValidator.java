package validator;

import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

import com.example.demo.entities.CashbookEntry;

public class CashbookEntryValidator implements Validator {

	@Override
	public boolean supports(Class<?> clazz) {
		return CashbookEntry.class.isAssignableFrom(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
		CashbookEntry cashbookEntry = (CashbookEntry) target;

		if (cashbookEntry.getAmountIn() < 0) {
			errors.rejectValue("amountIn", "amountIn.mustBePositive", "Amount in must be a positive value");
		}
		if (cashbookEntry.getAmountOut() < 0) {
			errors.rejectValue("amountOut", "amountIn.mustBePositive", "Amount out must be a positive value");
		}
	}

}
