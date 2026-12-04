package com.api.epharmacy.service;

import com.api.epharmacy.io.entity.InventoryEntity;
import com.api.epharmacy.io.entity.OrderItemEntity;
import com.api.epharmacy.io.repositories.OrderItemRepository;
import com.api.epharmacy.service.Impl.InventoryTransactionServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

@ExtendWith(MockitoExtension.class)
class InventoryTransactionServiceTest {

    @Mock
    private OrderItemRepository orderItemRepository;

    @InjectMocks
    private InventoryTransactionServiceImpl service;

    @Test
    void shouldFulfillEntirePreorderAndReturnRemainingStock() {
        InventoryEntity inventory = new InventoryEntity();

        OrderItemEntity item = new OrderItemEntity();
        item.setOrderQuantity(80);
        item.setPreOrderQuantity(20);

        double remaining = service.convertPreOrderToOrder(
            inventory, List.of(item), 50
        );

        assertEquals(100.0, item.getOrderQuantity());
        assertEquals(0.0, item.getPreOrderQuantity());
        assertEquals(30.0, remaining);

        verify(orderItemRepository).save(item);
    }

    @Test
    void shouldPartiallyFulfillPreorderWhenStockIsInsufficient() {
        InventoryEntity inventory = new InventoryEntity();

        OrderItemEntity item = new OrderItemEntity();
        item.setOrderQuantity(10);
        item.setPreOrderQuantity(40);

        double remaining = service.convertPreOrderToOrder(
            inventory, List.of(item), 15
        );

        assertEquals(25.0, item.getOrderQuantity());
        assertEquals(25.0, item.getPreOrderQuantity());
        assertEquals(0.0, remaining);

        verify(orderItemRepository).save(item);
    }

    @Test
    void shouldPreserveStockWhenNoPreordersExist() {
        InventoryEntity inventory = new InventoryEntity();

        double remaining = service.convertPreOrderToOrder(
            inventory, List.of(), 50
        );

        assertEquals(50.0, remaining);

        verifyNoInteractions(orderItemRepository);
    }

    @Test
    void shouldAllocateStockAcrossMultiplePreorders() {
        InventoryEntity inventory = new InventoryEntity();

        OrderItemEntity first = new OrderItemEntity();
        first.setOrderQuantity(0);
        first.setPreOrderQuantity(20);

        OrderItemEntity second = new OrderItemEntity();
        second.setOrderQuantity(0);
        second.setPreOrderQuantity(40);

        double remaining = service.convertPreOrderToOrder(
            inventory, List.of(first, second), 50
        );

        assertEquals(20.0, first.getOrderQuantity());
        assertEquals(0.0, first.getPreOrderQuantity());

        assertEquals(30.0, second.getOrderQuantity());
        assertEquals(10.0, second.getPreOrderQuantity());

        assertEquals(0.0, remaining);

        verify(orderItemRepository).save(first);
        verify(orderItemRepository).save(second);
    }
}