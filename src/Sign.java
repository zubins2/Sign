public class Sign {

    private String msg;
    private int width;
    private int linesNo;

    public Sign(String givenMessage, int givenWidth){
        msg = givenMessage;
        width = givenWidth;
    }

    public int numberOfLines(){
        if (msg.length()%width != 0) linesNo = ((int)(msg.length()/width))+1;
        else linesNo = (int)(msg.length()/width);
        return linesNo;
    }

    public String getLines(){
        int i=1;
        String linedMsg = "";
        if(msg == null || linedMsg.equals(msg)) return "null";
        else {
            while (i < numberOfLines()) {
                linedMsg += (msg.substring((i - 1) * width, i * width) + ";");
                i++;
            }
            linedMsg += msg.substring((i - 1) * width, msg.length());
            return linedMsg;
        }
    }

}
