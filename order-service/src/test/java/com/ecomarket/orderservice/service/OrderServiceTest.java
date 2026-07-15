package com.ecomarket.orderservice.service;

import com.ecomarket.orderservice.dto.*;
import com.ecomarket.orderservice.entity.Order;
import com.ecomarket.orderservice.repository.OrderRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@SuppressWarnings({"rawtypes", "unchecked"})
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock private WebClient inventoryWebClient;
    @Mock private WebClient couponWebClient;
    @Mock private WebClient billingWebClient;
    
    // Mocks for inventory GET
    @Mock private WebClient.RequestHeadersUriSpec invGetUriSpec;
    @Mock private WebClient.RequestHeadersSpec invGetHeadersSpec;
    @Mock private WebClient.ResponseSpec invGetResponseSpec;

    // Mocks for coupon GET
    @Mock private WebClient.RequestHeadersUriSpec couponGetUriSpec;
    @Mock private WebClient.RequestHeadersSpec couponGetHeadersSpec;
    @Mock private WebClient.ResponseSpec couponGetResponseSpec;

    // Mocks for inventory PUT
    @Mock private WebClient.RequestBodyUriSpec invPutUriSpec;
    @Mock private WebClient.RequestBodySpec invPutBodySpec;
    @Mock private WebClient.RequestHeadersSpec invPutHeadersSpec;
    @Mock private WebClient.ResponseSpec invPutResponseSpec;

    // Mocks for billing POST
    @Mock private WebClient.RequestBodyUriSpec billingPostUriSpec;
    @Mock private WebClient.RequestBodySpec billingPostBodySpec;
    @Mock private WebClient.RequestHeadersSpec billingPostHeadersSpec;
    @Mock private WebClient.ResponseSpec billingPostResponseSpec;

    private OrderService service;

    @org.junit.jupiter.api.BeforeEach
    void setUp() {
        service = new OrderService(orderRepository, inventoryWebClient, couponWebClient, billingWebClient);
    }

    @Test
    void givenOrders_whenGetAllOrders_thenReturnList() {
        Order order = new Order();
        order.setId(1L);
        when(orderRepository.findAll()).thenReturn(Collections.singletonList(order));

        List<Order> result = service.getAllOrders();

        assertNotNull(result);
        assertEquals(1, result.size());
        verify(orderRepository, times(1)).findAll();
    }
    
    @Test
    void testCreateOrderThrowsExceptionWhenWebClientFails() {
        OrderCreateDTO dto = new OrderCreateDTO();
        OrderItemCreateDTO item = new OrderItemCreateDTO();
        item.setProductId(1L);
        item.setQuantity(2);
        dto.setItems(Collections.singletonList(item));

        lenient().when(inventoryWebClient.get()).thenReturn(invGetUriSpec);
        lenient().when(invGetUriSpec.uri(anyString(), any(Object[].class))).thenReturn(invGetHeadersSpec);
        lenient().when(invGetHeadersSpec.retrieve()).thenThrow(new RuntimeException("Connection failed"));

        assertThrows(RuntimeException.class, () -> service.createOrder(dto));
    }
    
    @Test
    void testCreateOrderSuccessfully() {
        // Prepare input
        OrderCreateDTO dto = new OrderCreateDTO();
        dto.setCustomerName("John Doe");
        dto.setCustomerEmail("john@example.com");
        dto.setShippingAddress("123 Street");
        dto.setCouponCode("DISCOUNT10");
        
        OrderItemCreateDTO item = new OrderItemCreateDTO();
        item.setProductId(1L);
        item.setQuantity(2);
        dto.setItems(Collections.singletonList(item));

        // Mock Inventory GET
        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(1L);
        productDTO.setPrice(BigDecimal.valueOf(100.0));
        productDTO.setStock(10);
        
        lenient().when(inventoryWebClient.get()).thenReturn(invGetUriSpec);
        lenient().when(invGetUriSpec.uri(anyString(), (Object[]) org.mockito.ArgumentMatchers.any())).thenReturn(invGetHeadersSpec);
        lenient().when(invGetHeadersSpec.retrieve()).thenReturn(invGetResponseSpec);
        lenient().when(invGetResponseSpec.bodyToMono(org.mockito.ArgumentMatchers.<Class<ProductDTO>>any())).thenReturn(Mono.just(productDTO));

        // Mock Coupon GET
        lenient().when(couponWebClient.get()).thenReturn(couponGetUriSpec);
        lenient().when(couponGetUriSpec.uri(anyString(), (Object[]) org.mockito.ArgumentMatchers.any())).thenReturn(couponGetHeadersSpec);
        lenient().when(couponGetHeadersSpec.retrieve()).thenReturn(couponGetResponseSpec);
        lenient().when(couponGetResponseSpec.bodyToMono(org.mockito.ArgumentMatchers.<Class<Double>>any())).thenReturn(Mono.just(10.0));

        // Mock Inventory PUT
        lenient().when(inventoryWebClient.put()).thenReturn(invPutUriSpec);
        lenient().when(invPutUriSpec.uri(anyString())).thenReturn(invPutBodySpec);
        lenient().when(invPutBodySpec.bodyValue(any())).thenReturn(invPutHeadersSpec);
        lenient().when(invPutHeadersSpec.retrieve()).thenReturn(invPutResponseSpec);
        lenient().when(invPutResponseSpec.toBodilessEntity()).thenReturn(Mono.just(ResponseEntity.ok().build()));

        // Mock Billing POST
        lenient().when(billingWebClient.post()).thenReturn(billingPostUriSpec);
        lenient().when(billingPostUriSpec.uri(anyString())).thenReturn(billingPostBodySpec);
        lenient().when(billingPostBodySpec.bodyValue(any())).thenReturn(billingPostHeadersSpec);
        lenient().when(billingPostHeadersSpec.retrieve()).thenReturn(billingPostResponseSpec);
        lenient().when(billingPostResponseSpec.toBodilessEntity()).thenReturn(Mono.just(ResponseEntity.ok().build()));

        // Mock Repository
        Order savedOrder = new Order();
        savedOrder.setId(100L);
        savedOrder.setCustomerName("John Doe");
        savedOrder.setCustomerEmail("john@example.com");
        savedOrder.setShippingAddress("123 Street");
        savedOrder.setStatus("CONFIRMED");
        savedOrder.setTotalAmount(BigDecimal.valueOf(180.0));
        lenient().when(orderRepository.save(any(Order.class))).thenReturn(savedOrder);

        // Execute
        OrderResponseDTO response = service.createOrder(dto);

        // Verify
        assertNotNull(response);
        assertEquals(100L, response.getId());
        assertEquals("CONFIRMED", response.getStatus());
        assertEquals(0, BigDecimal.valueOf(180.0).compareTo(response.getTotalAmount()));
        
        verify(orderRepository, times(1)).save(any(Order.class));
    }
    
    @Test
    void testCreateOrderInsufficientStock() {
        OrderCreateDTO dto = new OrderCreateDTO();
        OrderItemCreateDTO item = new OrderItemCreateDTO();
        item.setProductId(1L);
        item.setQuantity(20); // More than stock
        dto.setItems(Collections.singletonList(item));

        ProductDTO productDTO = new ProductDTO();
        productDTO.setId(1L);
        productDTO.setStock(10);
        
        lenient().when(inventoryWebClient.get()).thenReturn(invGetUriSpec);
        lenient().when(invGetUriSpec.uri(anyString(), (Object[]) org.mockito.ArgumentMatchers.any())).thenReturn(invGetHeadersSpec);
        lenient().when(invGetHeadersSpec.retrieve()).thenReturn(invGetResponseSpec);
        lenient().when(invGetResponseSpec.bodyToMono(org.mockito.ArgumentMatchers.<Class<ProductDTO>>any())).thenReturn(Mono.just(productDTO));

        assertThrows(IllegalArgumentException.class, () -> service.createOrder(dto));
    }
}
