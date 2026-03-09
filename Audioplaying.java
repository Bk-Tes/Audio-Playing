
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import javax.sound.sampled.LineUnavailableException;
import java.util.Scanner;

public class Audioplaying {
    public static void main(String []args){
        String filepath="src\\Pink Sweat  - At My Worst (feat. Kehlani) [Official Video].wav";
        File file=new File(filepath);
        try(Scanner scanner=new Scanner(System.in); AudioInputStream audioStream= AudioSystem.getAudioInputStream(file)){
Clip clip=AudioSystem.getClip();
clip.open(audioStream);
String choice="";
do {
    System.out.println("P=play");
    System.out.println("R=Reset");
    System.out.println("S=stop");
    System.out.println("Q=quit");
    System.out.println("Enter your choice");
    choice = scanner.nextLine().toUpperCase();

    switch(choice) {
        case "P" -> clip.start();
        case "S" -> clip.stop();
        case "R" -> clip.setMicrosecondPosition(0);
        case "Q" -> clip.close();
    }
    }while(!choice.equals("Q"));
            System.out.println("Good bye");
    }


        catch(FileNotFoundException e){
            System.out.println("the file can not found");
        }
        catch(UnsupportedAudioFileException e) {
            System.out.println("the audio file is not supported");
        }
            catch(LineUnavailableException e){
                System.out.println("it is not available");
        }

        catch(IOException e){
            System.out.println("something wrong");
        }

    }
}
