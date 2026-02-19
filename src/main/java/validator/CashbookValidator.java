package validator;

import org.lkoell.cashbook.entities.Cashbook;
import org.springframework.validation.Errors;
import org.springframework.validation.Validator;

public class CashbookValidator implements Validator {

	@Override
	public boolean supports(Class<?> clazz) {
		return Cashbook.class.isAssignableFrom(clazz);
	}

	@Override
	public void validate(Object target, Errors errors) {
//		Cashbook cashbook = (Cashbook) target;

//		if (cashbook.getAmountIn() < 0) {
//			errors.rejectValue("amountIn", "amountIn.mustBePositive", "Amount in must be a positive value");
//		}
//		if (cashbook.getAmountOut() < 0) {
//			errors.rejectValue("amountOut", "amountIn.mustBePositive", "Amount out must be a positive value");
//		}
	}

}
