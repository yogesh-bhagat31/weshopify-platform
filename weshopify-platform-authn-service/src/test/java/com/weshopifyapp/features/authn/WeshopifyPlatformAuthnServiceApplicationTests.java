package com.weshopifyapp.features.authn;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.weshopifyapp.features.authn.bean.AuthenticationBean;
import com.weshopifyapp.features.authn.clients.Wso2IamClient;
import com.weshopifyapp.features.authn.service.WeshopifyAuthnService;

@SpringBootTest
class WeshopifyPlatformAuthnServiceApplicationTests {

	@Test
	void contextLoads() {
	}

	@Autowired
	private Wso2IamClient iamClient;

	@Autowired
	private WeshopifyAuthnService authnService;

	@Test
	public void testToken() {

		authnService.token(AuthenticationBean.builder().userName("Yogesh").password("").build());
	}

}
