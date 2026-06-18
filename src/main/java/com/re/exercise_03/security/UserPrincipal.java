package com.re.exercise_03.security;

import com.re.exercise_03.entity.User;

import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;

public class UserPrincipal implements UserDetails {

    // (Tuỳ chọn) Tạo thêm getter để lấy Object User gốc nếu cần dùng thông tin nâng cao ở Controller
    // Đối tượng người dùng lấy từ Entity ở Bước 1
    @Getter
    private User user;

    // Danh sách các quyền hạn đã được chuyển đổi từ chuỗi role
    private Collection<? extends GrantedAuthority> authorities;

    // Constructor truyền giá trị vào
    public UserPrincipal(User user, Collection<? extends GrantedAuthority> authorities) {
        this.user = user;
        this.authorities = authorities;
    }

    // Các phương thức Override bắt buộc của interface UserDetails

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUsername();
    }

    // Các trạng thái của tài khoản (Tạm thời return true)
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    // Lấy trạng thái hoạt động trực tiếp từ entity User
    @Override
    public boolean isEnabled() {
        return user.isEnabled();
    }

}
