/*
 * package com.sid.RestTemplateWithSpringBoot.Configuration;
 * 
 * import org.apache.hc.client5.http.impl.classic.CloseableHttpClient; import
 * org.apache.hc.client5.http.impl.classic.HttpClients; import
 * org.apache.hc.core5.ssl.SSLContextBuilder; import
 * org.apache.hc.core5.ssl.TrustStrategy; import
 * org.apache.hc.core5.ssl.SSLContexts; import
 * org.apache.hc.client5.http.ssl.SSLConnectionSocketFactory; import
 * org.apache.hc.client5.http.ssl.NoopHostnameVerifier;
 * 
 * import org.springframework.boot.web.client.RestTemplateBuilder; import
 * org.springframework.context.annotation.Bean; import
 * org.springframework.context.annotation.Configuration; import
 * org.springframework.web.client.RestTemplate;
 * 
 * import javax.net.ssl.SSLContext; import java.security.cert.X509Certificate;
 * 
 * @Configuration public class RestTemplateConfig {
 * 
 * @Bean public RestTemplate restTemplate(RestTemplateBuilder builder) throws
 * Exception { TrustStrategy acceptingTrustStrategy = (X509Certificate[] chain,
 * String authType) -> true;
 * 
 * SSLContext sslContext = SSLContexts.custom() .loadTrustMaterial(null,
 * acceptingTrustStrategy) .build();
 * 
 * SSLConnectionSocketFactory socketFactory = new SSLConnectionSocketFactory(
 * sslContext, new String[]{"TLSv1.2", "TLSv1.3"}, null,
 * NoopHostnameVerifier.INSTANCE);
 * 
 * CloseableHttpClient httpClient = HttpClients.custom()
 * .setSSLSocketFactory(socketFactory) .build();
 * 
 * return builder .requestFactory(() -> new
 * org.springframework.http.client.HttpComponentsClientHttpRequestFactory(
 * httpClient)) .build(); } }
 */