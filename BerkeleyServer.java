import java.io.*;
import java.net.*;
import java.util.*;

public class BerkeleyServer
{
    public static void main(String args[]) throws Exception
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of clients: ");
        int n = sc.nextInt();

        ServerSocket ss = new ServerSocket(5000);

        Socket s[] = new Socket[n];
        DataInputStream dis[] = new DataInputStream[n];
        DataOutputStream dos[] = new DataOutputStream[n];

        int time[] = new int[n];
        int sum = 0;

        System.out.println("\nServer waiting for clients...\n");

        // Accept clients
        for(int i = 0; i < n; i++)
        {
            s[i] = ss.accept();

            dis[i] = new DataInputStream(s[i].getInputStream());
            dos[i] = new DataOutputStream(s[i].getOutputStream());

            System.out.println("Client " + i + " connected");
        }

        // Receive time from clients
        for(int i = 0; i < n; i++)
        {
            String t = dis[i].readUTF();

            String parts[] = t.split(":");

            int h = Integer.parseInt(parts[0]);
            int m = Integer.parseInt(parts[1]);

            time[i] = h * 60 + m;

            sum += time[i];

            System.out.println("Received time from Client " + i + " = " + t);
        }

        // Calculate average time
        int avg = sum / n;

        int avgHour = avg / 60;
        int avgMinute = avg % 60;

        System.out.printf("\nAverage Time = %02d:%02d\n",
                          avgHour, avgMinute);

        // Send correction to clients
        for(int i = 0; i < n; i++)
        {
            int correction = avg - time[i];

            dos[i].writeInt(correction);

            int ch = Math.abs(correction) / 60;
            int cm = Math.abs(correction) % 60;

            if(correction > 0)
            {
                System.out.printf("Client %d needs to INCREASE by %02d:%02d\n",
                                  i, ch, cm);
            }
            else if(correction < 0)
            {
                System.out.printf("Client %d needs to DECREASE by %02d:%02d\n",
                                  i, ch, cm);
            }
            else
            {
                System.out.println("Client " + i + " already synchronized");
            }
        }

        System.out.printf("\nFinal synchronized time = %02d:%02d\n",
                          avgHour, avgMinute);

        ss.close();
    }
}