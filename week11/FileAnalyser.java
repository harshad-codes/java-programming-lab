import java.io.*;

class FileAnalyser
{
    static void analyseFile() throws IOException
    {
        FileReader fr = new FileReader("input.txt");
        BufferedReader br = new BufferedReader(fr);

        FileWriter fw = new FileWriter("statistics.txt");
        BufferedWriter bw = new BufferedWriter(fw);

        String line;
        int lines = 0;
        int characters = 0;
        int words = 0;
        int vowels = 0;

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

            for(int i = 0; i < line.length(); i++)
            {
                char ch = line.charAt(i);

                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                   ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U')
                {
                    vowels++;
                }
            }
        }

        bw.write("Number of Characters: " + characters);
        bw.newLine();
        bw.write("Number of Words: " + words);
        bw.newLine();
        bw.write("Number of Lines: " + lines);
        bw.newLine();
        bw.write("Number of Vowels: " + vowels);
        bw.newLine();

        br.close();
        bw.close();

        System.out.println("File analysed successfully.");
        System.out.println("Statistics stored in statistics.txt");
    }

    public static void main(String[] args) throws IOException
    {
        analyseFile();
    }
}