import java.io.*;
import java.net.*;
import java.util.*;

public class BerkeleyClient
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        Socket s = new Socket("localhost", 5000);

        DataInputStream dis = new DataInputStream(s.getInputStream());
        DataOutputStream dos = new DataOutputStream(s.getOutputStream());

        // Enter client time
        System.out.print("Enter client time (HH:MM): ");
        String time = sc.next();

        dos.writeUTF(time);

        System.out.println("Time sent to server");

        // Receive correction
        int correction = dis.readInt();

        String parts[] = time.split(":");

        int h = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);

        int total = h * 60 + m;

        total = total + correction;

        int newHour = total / 60;
        int newMinute = total % 60;

        int ch = Math.abs(correction) / 60;
        int cm = Math.abs(correction) % 60;

        System.out.println("\nSynchronization Message:");

        if(correction > 0)
        {
            System.out.printf("Increase clock by %02d:%02d\n", ch, cm);
        }
        else if(correction < 0)
        {
            System.out.printf("Decrease clock by %02d:%02d\n", ch, cm);
        }
        else
        {
            System.out.println("Clock already synchronized");
        }

        System.out.printf("Updated Time = %02d:%02d\n",
                          newHour, newMinute);

        s.close();
    }
}