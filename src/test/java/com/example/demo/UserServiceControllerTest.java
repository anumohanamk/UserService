package com.example.demo;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;


import org.apache.http.HttpEntity;
import org.junit.jupiter.api.Test;
import org.mockito.Matchers;
import org.mockito.Mockito;
import org.powermock.api.mockito.PowerMockito;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import com.retail.user.controller.UserServiceController;

public class UserServiceControllerTest {
	
//	@Test
//	public void test() throws Exception {
//		UserServiceController con = PowerMockito.spy(new UserServiceController());
//		PowerMockito.doReturn(null).when(con,"method",Matchers.anyString(),Matchers.anyString());
//		RestTemplate value = Mockito.mock(RestTemplate.class);
//		PowerMockito.whenNew(RestTemplate.class).withAnyArguments().thenReturn(value);
//		ResponseEntity<String> entity = new ResponseEntity<String>("success", HttpStatusCode.valueOf(200));
//		Mockito.when(value.postForEntity(Matchers.anyString(), Matchers.any(HttpEntity.class),Matchers.eq(String.class) )).thenReturn(entity );
//		ResponseEntity<String> res = con.template1();
//		//assertNull(res);
//		assertEquals(null, res);
//	}
	

}
