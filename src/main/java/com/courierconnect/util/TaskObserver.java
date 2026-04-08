package com.courierconnect.util;

import com.courierconnect.model.DeliveryTask;

public interface TaskObserver {
    void onTaskUpdated(DeliveryTask task);
}
