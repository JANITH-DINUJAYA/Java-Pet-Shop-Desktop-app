
package pawsshop;

import java.io.*;
 
public class FileSystem {
      private static final String FILE_PATH = "C:\\Users\\janit\\Documents\\NetBeansProjects\\pawsshop\\";
     
    File myfile;
    private String fileName;

    public FileSystem(String fileName) 
    {
        this.fileName = fileName;  
        create_NewFile();
}
  public boolean create_NewFile()
     {
        try {
        
            myfile = new File(FILE_PATH + fileName);
            if (myfile.createNewFile())
            {
                System.out.println("File Created: " + myfile.getName());
                return true;
            }  
            else
            {
            System.out.println("File Already Exisit !");
            return false;
            }
        }
        catch(IOException ex)
        {
            System.err.println("Something went wrong with creating file" + ex);
            return false;
        }
    }
   public boolean writeDataToFile(String record)
     {
        try {
            myfile.createNewFile();
            FileWriter fileWriter = new FileWriter(myfile, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write(record);
            bufferedWriter.newLine();
            bufferedWriter.close();
            fileWriter.close();
            return true;         
        } 
        catch (IOException ex) 
        {
            System.err.println("Something went wrong with writing" + ex);
            return false;
        }
    }
     
     public BufferedReader readAFile() {
        if(!create_NewFile())
        {
            try {
                FileReader reader = new FileReader(myfile);
                BufferedReader buffer = new BufferedReader(reader);

                return buffer;
            } catch (IOException ex) {
                System.out.println("Something went wrong with Reading the file" + ex);
            }
        }      
        return null;
    }    
}