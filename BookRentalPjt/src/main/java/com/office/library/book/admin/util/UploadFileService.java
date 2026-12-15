package com.office.library.book.admin.util;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {

	final private String CLASS_NAME = "[UploadFileService]";
	
	public String upload(MultipartFile file) {
		System.out.println(CLASS_NAME.concat("upload()"));
		
		boolean result = false;
		
		// adc.jpg
		
		// File 저장
		String fileOriName = file.getOriginalFilename();		// adc.jpg
		String fileExtension =
				fileOriName.substring(fileOriName.lastIndexOf("."), fileOriName.length()); //.jpg
		String uploadDir = "C:\\library\\upload\\";
		
		UUID uuid = UUID.randomUUID();		//adsfsdf3-dsdsd-ghftrh
		String uniqueName = uuid.toString().replaceAll("-", ""); //adsfsdf3dsdsdghftrh
		
		// C:\\library\\upload\\adsfsdf3dsdsdghftrh.jpg
		File saveFile = new File(uploadDir + uniqueName + fileExtension);
		
		if (!saveFile.exists()) {
			saveFile.mkdirs();
		} 
		
		try {
			file.transferTo(saveFile);
			result = true;
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
		if (result) {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD SUCCESS!!"));
			return uniqueName + fileExtension;
			
		} else {
			System.out.println(CLASS_NAME.concat("FILE UPLOAD FAIL!!"));
			return null;
		}
		
	}
}
