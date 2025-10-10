package com.github.seepick.myuwv.karateUserPoc;

import java.util.List;

public record User(String token, List<UserRole> roles, UserOffice office) {
}
