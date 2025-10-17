package com.example.Librarymanagement.DTO;
import lombok.Builder;
import lombok.Data;

import java.util.*;
@Data
@Builder
public class LoginResponseDTO {
   private String token;
   private String username;
   private Set<String> roles;
}
