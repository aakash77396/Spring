package NotificationSystemAutowiredAndQualifier;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class NotificationService {

	Notification notification;

	@Autowired
	public NotificationService(
			@Qualifier("wt") 
			Notification notificationl) {
		super();
		this.notification = notificationl;
	}
	
	public void notifyUser(String message)
	{
		notification.sendMessage(message);
	}
	
	
}
