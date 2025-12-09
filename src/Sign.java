public class Sign
{
    private String messageInput;
    private int width;

    public Sign(String message, int width)
    {
        this.messageInput = message;
        this.width = width;
    }

    public int numberOfLines()
    {
        if(messageInput.length() % width == 0) return messageInput.length() / width;
        return messageInput.length() / width + 1;
    }

    public String getLines()
    {
        String messageOutput;
        if(messageInput.isEmpty()) messageOutput = null;
        else
        {
            messageOutput = "";
            for(int i = 0; i < messageInput.length(); i += width)
            {
                if(i + width < messageInput.length())
                {
                    messageOutput += messageInput.substring(i, i + width);
                    messageOutput += ";";
                }
                else messageOutput += messageInput.substring(i);
            }
        }
        return messageOutput;
    }
}
