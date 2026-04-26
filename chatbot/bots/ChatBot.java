package chatbot.bots;

public abstract class ChatBot implements ChatInterface 
{
    public String botName;

    public ChatBot(String name) 
	{
        this.botName = name;
    }

    public void greetUser() 
	{
        System.out.println("Hello! I am " + botName + ". How can I help you?");
    }

    public void exit() 
	{
		System.out.println(botName + ": Goodbye! Come back soon, I'll miss our talks.");
    }
}
