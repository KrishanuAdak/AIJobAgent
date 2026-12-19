package com.example.rag_model.ingestion;

import java.io.InputStream;

import org.apache.tika.Tika;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service 
public class DocumentExtractionService {

    private final Tika tika=new Tika();
    public String extractText(MultipartFile file) throws Exception, IllegalArgumentException{
        if(file==null || file.isEmpty()){
            throw new IllegalArgumentException("File can not be empty");
        }
        try (InputStream input = file.getInputStream()) {

            String parsedText=tika.parseToString(input);
            if(parsedText==null || parsedText.isBlank())
            {
                throw new Exception("Failed to extract text from the document. The extracted text is empty or null.");
            }
            return parsedText;
        }
        catch(Exception e){
            throw new Exception("Failed to extract text from the document: " + e.getMessage(), e);

        }


    }
    

}
