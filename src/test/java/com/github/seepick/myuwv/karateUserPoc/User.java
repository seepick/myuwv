package com.github.seepick.myuwv.karateUserPoc;

import java.util.List;

public record User(String username, String token, List<Role> roles, Office office) {
}
