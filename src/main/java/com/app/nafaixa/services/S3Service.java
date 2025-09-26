package com.app.nafaixa.services;

import com.app.nafaixa.exceptions.custom.ExternalException;
import com.app.nafaixa.exceptions.custom.InternalApiException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

import java.io.IOException;
import java.util.UUID;

@Service
public class S3Service {
    private final S3Client s3Client;

    @Value("${aws.s3.bucket}")
    private String bucket;

    public S3Service(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    public String uploadFile(MultipartFile file)  {
        String key = UUID.randomUUID() + "_" + file.getOriginalFilename();

        PutObjectRequest request = PutObjectRequest.builder()
                .bucket(bucket)
                .key(key)
                .contentType(file.getContentType())
                .build();

        try{
            s3Client.putObject(request, RequestBody.fromInputStream(file.getInputStream(), file.getSize()));
            return getFileUrl(key);
        }catch (S3Exception e){
            throw new ExternalException("erro ao fazer o upload da imagem"+e.getMessage());
        } catch (IOException e) {
            throw new InternalApiException("erro ao pegar dados do arquivo"+ e.getMessage());
        }


    }

    public String getFileUrl(String key) {
        return "https://" + bucket + ".s3.amazonaws.com/" + key;
    }
}
