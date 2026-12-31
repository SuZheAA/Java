package Laptop;

public class Computer {
    public void open(){
        System.out.println("Open Computer......");
    }
    public void close(){
        System.out.println("Close Computer......");
    }
    public void UseUSBDevice(USB usb){
        usb.openDevice();
        if(usb instanceof Mouse){
            Mouse mouse = (Mouse) usb;
            mouse.click();
        }else if(usb instanceof KeyBoard){
            KeyBoard keyboard = (KeyBoard) usb;
            keyboard.Tap();
        }
        usb.closeDevice();
    }

}
