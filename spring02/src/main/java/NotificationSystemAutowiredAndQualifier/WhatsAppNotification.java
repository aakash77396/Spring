package NotificationSystemAutowiredAndQualifier;

import org.springframework.stereotype.Component;

import lombok.Data;

@Component("wt")
@Data
public class WhatsAppNotification implements Notification
{
	
	public void sendMessage(String message)
	{
		System.out.println("WhatsApp Notification: " + message);
	}
}
