package com.spxam.publicservice.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.spxam.publicservice.dto.LookUpDataDto;
import com.spxam.publicservice.entity.AppProperties;
import com.spxam.publicservice.exception.NoDataFoundException;
import com.spxam.publicservice.exception.SpXamException;
import com.spxam.publicservice.iservice.ILookUpService;
import com.spxam.publicservice.repo.AppPropertiesRepo;

import lombok.AllArgsConstructor;
@Service
@AllArgsConstructor
public class LookupServiceImpl implements ILookUpService{
	private AppPropertiesRepo appPropertiesRepo;
	@Override
	public List<LookUpDataDto> getPageProp(String page) {
		List<AppProperties> allPropOfPage =null;
		try {
			allPropOfPage = appPropertiesRepo.findByPage(page);
		}catch (Exception e) {
			throw new SpXamException("Error while fetching data");
		}
		
		if(allPropOfPage!=null && allPropOfPage.size()>0) {
			List<LookUpDataDto> resultList = new ArrayList<>();
			allPropOfPage.forEach(e->{
				LookUpDataDto tempRes = new LookUpDataDto();
				BeanUtils.copyProperties(e, tempRes);
				resultList.add(tempRes);
			});
			return resultList;			
		}else {
			throw new NoDataFoundException("No Data found");
		}
	}

}
