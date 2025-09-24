package com.spxam.publicservice.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spxam.publicservice.dto.LookUpDataDto;
import com.spxam.publicservice.exception.InvalidParamException;
import com.spxam.publicservice.iservice.ILookUpService;

import lombok.AllArgsConstructor;


@RestController
@AllArgsConstructor
@RequestMapping("/lookup")
public class DataLookUpController {
	
	private ILookUpService lookUpService;
	
	@GetMapping("/page/{page}")
	public List<LookUpDataDto> getPageProp(@PathVariable("page") String page) {
		if(page!=null && !page.trim().isEmpty() ) {
			return lookUpService.getPageProp(page);
		}else {
			throw new InvalidParamException("Not valid parameter");
		}
	}
	
}
