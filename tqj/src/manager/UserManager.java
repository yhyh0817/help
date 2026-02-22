package manager;

import model.User;
import storage.JsonStorage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UserManager {
    private List<User> users;

    public UserManager() {
        try {
            users = JsonStorage.loadUsers();
        } catch (Exception e) {
            e.printStackTrace();
            users = new ArrayList<>();
        }
    }

    // 添加用户
    public void addUser(User user) throws IOException {
        users.add(user);
        saveData();
    }

    // 更新用户信息
    public void updateUser(User user) throws IOException {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(user.getUsername())) {
                users.set(i, user);
                saveData();
                return;
            }
        }
    }

    // 删除用户
    public void deleteUser(String username) throws IOException {
        users.removeIf(user -> user.getUsername().equals(username));
        saveData();
    }

    // 根据用户名查找用户
    public User findUserByUsername(String username) {
        return users.stream()
                .filter(user -> user.getUsername().equals(username))
                .findFirst()
                .orElse(null);
    }

    // 验证用户登录
    public boolean validateUser(String username, String password) {
        User user = findUserByUsername(username);
        return user != null && user.getPassword().equals(password);
    }

    // 修改密码
    public boolean changePassword(String username, String oldPassword, String newPassword) throws IOException {
        User user = findUserByUsername(username);
        if (user != null && user.getPassword().equals(oldPassword)) {
            user.setPassword(newPassword);
            updateUser(user);
            return true;
        }
        return false;
    }

    // 获取所有用户
    public List<User> getAllUsers() {
        return users;
    }

    // 保存数据
    private void saveData() throws IOException {
        JsonStorage.saveUsers(users);
    }

    // 获取所有角色
    public List<String> getAllRoles() {
        return users.stream()
                .map(User::getRole)
                .distinct()
                .collect(Collectors.toList());
    }
}
