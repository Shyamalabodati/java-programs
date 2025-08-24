import java.awt.*;
import java.applet.*;

public class MyApplet extends Applet {
  public void init(){
    setBackground (Color.RED);
    setForeground (Color.YELLOW);
  }  
 public void paint(Graphics g) {
    g.drawString("welcome to shyamala channel",10,30);
Color c =new Color(10,20,30);
g.setColor(c);
Font f =new Font("arial",0,30);
g.setFont(f);

}
}