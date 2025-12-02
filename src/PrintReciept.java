import com.itextpdf.text.Document;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;

import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.FileOutputStream;


public class PrintReciept {

    TextArea textField = new TextArea();

PrintReciept( String content, String total, String waiter, String client, int change){

    System.out.println("Change : "+ change);
    try{
        String path = "BizzCafe.pdf";
        Document document = new Document();



        PdfWriter.getInstance(document, new FileOutputStream(path));

        document.open();

        String borderLine = "\n* * * * * * * * * * * * * * *\n";
        String waiters = "Served by: "+waiter;
        String head = "BIZZCAFE \n"+borderLine+" Cash Recept"+"\n"+waiters;
        Paragraph title = new Paragraph(head);
        Paragraph border = new Paragraph("\n* * * * * * * * * * * * * * *\n");
        Paragraph body = new Paragraph(content);
        Paragraph sum = new Paragraph(total+"\n Change: "+change);
        Paragraph termination = new Paragraph("\nThank You For Coming "+client+"\n");

        document.add(title);
        document.add(border);
        document.add(body);
        document.add(border);
        document.add(sum);
        document.add(border);
        document.add(termination);






        document.close();
        System.out.println("finished");
        System.out.println(title);

        File file = new File(path);
        Desktop desktop = Desktop.getDesktop();
        if(file.exists()){
            desktop.open(file);
        }

    }catch(Exception e){

        System.out.println("File error");

    }


}

}
