package NotificationSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component("sms")
@Data
public class SMSNotification implements Notification
{

	public void sendMessage(String message)
	{
		System.out.println("SMS Notification: " + message);
	}
}
