package NotificationSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component("email")
@Data
public class EmailNotification implements Notification
{
	public void sendMessage(String message)
	{
		System.out.println("Email Notification: " + message);
	}
}
