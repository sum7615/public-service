package com.spxam.publicservice.iservice;

import java.util.List;

import com.spxam.publicservice.dto.LookUpDataDto;


public interface ILookUpService {
	List<LookUpDataDto> getPageProp(String page);
}
