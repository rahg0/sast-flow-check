using System.IO;

public class DirectoryService
{
    public void DirectoryCreate(string directoryPath)
    {
        int taskId = 0;

        try
        {
            // Sonar flags this line
            Directory.CreateDirectory(directoryPath);
        }
        catch (Exception ex)
        {
            System.Console.WriteLine(ex.ToString());
        }
    }
}