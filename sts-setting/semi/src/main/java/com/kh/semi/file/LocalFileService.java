package com.kh.semi.file;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service	
public class LocalFileService implements FileService{

	private final Path fileLocation;
	
	public LocalFileService() {
		this.fileLocation = Paths.get("uploads").toAbsolutePath().normalize();
		//.get("경로") : 문자열 -> 경로 객체로 반환/.toAbsolutePath():실행위치 기준 전체경로로 반환/.normalize(): 운영체계에 맞게 보편화
	}
	@Override
	public String store(MultipartFile file) {
		//파일 이름 바꾸기 
		
		
		String originalFileName = file.getOriginalFilename();
		String ext = originalFileName.substring(originalFileName.lastIndexOf("."));
		
		String changeName = UUID.randomUUID() + ext;
		Path targetLocation = this.fileLocation.resolve(changeName);//맥이랑 윈도우 /\모양 균일화 :원본파일명 붙이기
		try {
			Files.copy(file.getInputStream(), //어디서
					   targetLocation, //어디로
					   StandardCopyOption.REPLACE_EXISTING);// 이름이 같다면 덮어쓰기하는 옵션
			return "http://localhost:8009/uploads/" + changeName;
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("이상한 파일");
		}
	}
}
