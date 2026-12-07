import java.io.*;

class FileCopy
{
    static void copyFile() throws IOException
    {
        FileReader fr = new FileReader("input.txt");
        BufferedReader br = new BufferedReader(fr);

        FileWriter fw = new FileWriter("output.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        String line;
        int lines = 0;
        int words = 0;
        int characters = 0;

        while((line = br.readLine()) != null)
        {
            lines++;
            characters += line.length();

            String data[] = line.split(" ");

            for(int i = 0; i < data.length; i++)
            {
                if(!data[i].equals(""))
                    words++;
            }

            bw.write(line);
            bw.newLine();
        }

        br.close();
        bw.close();

        System.out.println("File copied successfully.");
        System.out.println("Number of Lines: " + lines);
        System.out.println("Number of Words: " + words);
        System.out.println("Number of Characters: " + characters);
    }

    public static void main(String[] args) throws IOException
    {
        copyFile();
    }
}