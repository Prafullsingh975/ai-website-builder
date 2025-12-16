package com.prafullsingh.lovable_clone.error;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class ResourceNotFoundException extends RuntimeException{
    String resourceName;
    String resourceId;
}
