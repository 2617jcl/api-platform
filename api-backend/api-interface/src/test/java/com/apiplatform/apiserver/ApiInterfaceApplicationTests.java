package com.apiplatform.apiserver;

import com.apiplatform.clientsdk.client.ApiClient;
import com.apiplatform.clientsdk.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

/**
 * 测试类
 *
 */
@SpringBootTest
class ApiInterfaceApplicationTests {

    @Resource
    private ApiClient apiClient;

    @Test
    void contextLoads() {
        String result = apiClient.getNameByGet("api");
        User user = new User();
        user.setUsername("作_者 【程序员_API】 https://space.bilibili.com/12890453/");
        String usernameByPost = apiClient.getUsernameByPost(user);
        System.out.println(result);
        System.out.println(usernameByPost);
    }

}
