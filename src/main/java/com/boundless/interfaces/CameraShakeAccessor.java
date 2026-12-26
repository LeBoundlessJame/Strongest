package com.boundless.interfaces;

import com.boundless.client.util.CameraShake;

public interface CameraShakeAccessor {
    default void boundless$addCameraShake(CameraShake cameraShake) {}
}
