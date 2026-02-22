# 通讯录管理系统 README

## 项目简介

通讯录管理系统是一个基于Java Swing开发的桌面应用程序，用于管理个人联系人信息。该系统提供了联系人的添加、修改、删除和查询功能，采用JSON格式存储联系人数据，具有直观的用户界面和完整的功能实现。

## 系统分析

### 需求分析

1. **功能需求**
   - 添加新联系人
   - 查看联系人详情
   - 修改已有联系人信息
   - 删除联系人
   - 清空表单

2. **数据需求**
   - 联系人姓名（必填）
   - 联系人电话（必填）
   - 联系人邮箱（选填）
   - 联系人地址（选填）

3. **存储需求**
   - 持久化存储联系人数据
   - 数据格式易于读写和解析

4. **界面需求**
   - 左侧显示联系人列表
   - 右侧显示联系人详情和操作按钮
   - 响应式布局，操作便捷

### 可行性分析

1. **技术可行性**
   - 使用Java Swing实现GUI界面，技术成熟稳定
   - 使用JSON格式存储数据，轻量且易于解析
   - 无需外部依赖，纯Java实现

2. **经济可行性**
   - 无硬件成本，使用现有计算机即可运行
   - 无软件成本，使用Java标准库和开源工具
   - 开发周期短，代码量适中

3. **操作可行性**
   - 界面直观，操作简单
   - 响应速度快，用户体验良好
   - 容错处理完善，用户操作错误时有提示

## 系统设计

### 概要设计

1. **系统架构**
   - 采用分层设计模式
   - 界面层：AddressBookApp类，负责用户界面展示和交互
   - 数据层：Contact类，封装联系人数据
   - 存储层：StorageManager类，负责数据持久化
   - 工具层：SimpleJSON类，提供JSON解析和生成功能

2. **模块划分**
   - GUI模块：负责界面展示和用户交互
   - 数据管理模块：负责联系人数据的增删改查
   - 存储模块：负责数据的读写操作
   - JSON处理模块：负责数据的序列化和反序列化

3. **数据结构设计**
   - 联系人列表：使用List<Contact>存储所有联系人
   - 联系人实体：使用Contact类封装联系人信息
   - 存储格式：使用JSON数组存储联系人数据

### 详细设计

1. **类设计**

   | 类名 | 职责 | 主要成员变量 | 主要方法 |
   |------|------|-------------|----------|
   | AddressBookApp | 主应用程序类，负责GUI界面和主要功能逻辑 | nameField, phoneField, emailField, addressArea, contactList, listModel, storageManager, contacts, selectedIndex | initUI(), updateContactList(), loadContactDetails(), addContact(), updateContact(), deleteContact(), clearForm() |
   | Contact | 联系人实体类，封装联系人信息 | name, phone, email, address | getName(), setName(), getPhone(), setPhone(), getEmail(), setEmail(), getAddress(), setAddress() |
   | StorageManager | 存储管理类，负责数据持久化 | FILE_NAME | loadContacts(), saveContacts() |
   | SimpleJSON | JSON工具类，提供JSON解析和生成功能 | - | JSONObject, JSONArray, parseJSONArray(), parseJSONObject() |

2. **功能模块设计**

   - **添加联系人模块**
     - 输入验证：检查姓名和电话是否为空
     - 创建联系人对象
     - 添加到联系人列表
     - 保存到文件
     - 更新联系人列表显示
     - 清空表单

   - **修改联系人模块**
     - 检查是否选择了联系人
     - 输入验证：检查姓名和电话是否为空
     - 更新联系人信息
     - 保存到文件
     - 更新联系人列表显示

   - **删除联系人模块**
     - 检查是否选择了联系人
     - 确认删除操作
     - 从联系人列表中删除
     - 保存到文件
     - 更新联系人列表显示
     - 清空表单

   - **查看联系人模块**
     - 选择联系人列表中的项
     - 加载并显示联系人详情

   - **清空表单模块**
     - 清空所有输入字段
     - 取消联系人选择

3. **界面设计**

   - 主窗口：标题为"通讯录管理系统"，大小为800x600像素
   - 左侧面板：显示联系人列表，带有滚动条
   - 右侧面板：
     - 表单区域：包含姓名、电话、邮箱、地址输入字段
     - 按钮区域：包含添加、更新、删除、清空按钮
   - 分割面板：可调整左右面板大小

4. **存储设计**

   - 存储文件：contacts.json
   - 存储格式：JSON数组，每个元素为一个联系人对象
   - 读写方式：使用BufferedReader和BufferedWriter进行文件操作

## 系统实现

### 核心类与功能

#### 1. AddressBookApp类

**成员变量**

| 变量名 | 类型 | 作用 |
|--------|------|------|
| nameField | JTextField | 姓名输入字段 |
| phoneField | JTextField | 电话输入字段 |
| emailField | JTextField | 邮箱输入字段 |
| addressArea | JTextArea | 地址输入区域 |
| contactList | JList<String> | 联系人列表组件 |
| listModel | DefaultListModel<String> | 联系人列表数据模型 |
| storageManager | StorageManager | 存储管理对象 |
| contacts | List<Contact> | 联系人列表 |
| selectedIndex | int | 当前选中的联系人索引 |

**构造方法**

```java
public AddressBookApp() {
    storageManager = new StorageManager();
    contacts = storageManager.loadContacts();
    initUI();
    updateContactList();
}
```

- 初始化存储管理对象
- 加载联系人数据
- 初始化用户界面
- 更新联系人列表显示

**主要方法**

| 方法名 | 作用 | 参数 | 返回值 |
|--------|------|------|--------|
| initUI() | 初始化用户界面 | 无 | 无 |
| updateContactList() | 更新联系人列表显示 | 无 | 无 |
| loadContactDetails(int index) | 加载联系人详情 | index: 联系人索引 | 无 |
| addContact() | 添加联系人 | 无 | 无 |
| updateContact() | 更新联系人 | 无 | 无 |
| deleteContact() | 删除联系人 | 无 | 无 |
| clearForm() | 清空表单 | 无 | 无 |
| main(String[] args) | 主方法，启动应用程序 | args: 命令行参数 | 无 |

#### 2. Contact类

**成员变量**

| 变量名 | 类型 | 作用 |
|--------|------|------|
| name | String | 联系人姓名 |
| phone | String | 联系人电话 |
| email | String | 联系人邮箱 |
| address | String | 联系人地址 |

**构造方法**

```java
public Contact() {}

public Contact(String name, String phone, String email, String address) {
    this.name = name;
    this.phone = phone;
    this.email = email;
    this.address = address;
}
```

**成员方法**

| 方法名 | 作用 | 参数 | 返回值 |
|--------|------|------|--------|
| getName() | 获取联系人姓名 | 无 | String |
| setName(String name) | 设置联系人姓名 | name: 联系人姓名 | 无 |
| getPhone() | 获取联系人电话 | 无 | String |
| setPhone(String phone) | 设置联系人电话 | phone: 联系人电话 | 无 |
| getEmail() | 获取联系人邮箱 | 无 | String |
| setEmail(String email) | 设置联系人邮箱 | email: 联系人邮箱 | 无 |
| getAddress() | 获取联系人地址 | 无 | String |
| setAddress(String address) | 设置联系人地址 | address: 联系人地址 | 无 |

#### 3. StorageManager类

**成员变量**

| 变量名 | 类型 | 作用 |
|--------|------|------|
| FILE_NAME | String | 存储文件名，值为"contacts.json" |

**成员方法**

| 方法名 | 作用 | 参数 | 返回值 |
|--------|------|------|--------|
| loadContacts() | 加载联系人数据 | 无 | List<Contact> |
| saveContacts(List<Contact> contacts) | 保存联系人数据 | contacts: 联系人列表 | 无 |

#### 4. SimpleJSON类

**内部类**

| 类名 | 作用 | 主要成员变量 | 主要方法 |
|------|------|-------------|----------|
| JSONObject | JSON对象类 | map: Map<String, Object> | put(String key, String value), getString(String key), toString() |
| JSONArray | JSON数组类 | list: List<Object> | put(Object value), length(), getJSONObject(int index), toString(), toString(int indent) |

**静态方法**

| 方法名 | 作用 | 参数 | 返回值 |
|--------|------|------|--------|
| parseJSONArray(String json) | 解析JSON数组字符串 | json: JSON数组字符串 | JSONArray |
| parseJSONObject(String json) | 解析JSON对象字符串 | json: JSON对象字符串 | JSONObject |

### 功能模块实现

#### 1. GUI界面实现

**实现方法**：
- 使用JFrame作为主窗口
- 使用BorderLayout布局管理器
- 左侧使用JList显示联系人列表
- 右侧使用GridLayout和FlowLayout布局表单和按钮
- 使用JSplitPane实现左右面板的分割和调整

**关键代码**：
```java
private void initUI() {
    setTitle("通讯录管理系统");
    setSize(800, 600);
    setDefaultCloseOperation(EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    // 主面板
    JPanel mainPanel = new JPanel(new BorderLayout());

    // 左侧联系人列表
    JPanel leftPanel = new JPanel(new BorderLayout());
    leftPanel.setBorder(BorderFactory.createTitledBorder("联系人列表"));
    
    listModel = new DefaultListModel<>();
    contactList = new JList<>(listModel);
    contactList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    // ... 省略部分代码 ...

    // 右侧联系人详情和操作
    JPanel rightPanel = new JPanel(new BorderLayout());
    rightPanel.setBorder(BorderFactory.createTitledBorder("联系人详情"));

    // 表单面板
    JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
    // ... 省略部分代码 ...

    // 按钮面板
    JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
    // ... 省略部分代码 ...

    // 分割面板
    JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPanel, rightPanel);
    splitPane.setDividerLocation(200);
    splitPane.setResizeWeight(0.3);

    mainPanel.add(splitPane, BorderLayout.CENTER);

    add(mainPanel);
}
```

#### 2. 添加联系人功能

**实现方法**：
- 获取表单输入数据
- 验证姓名和电话是否为空
- 创建Contact对象
- 添加到contacts列表
- 调用StorageManager保存数据
- 更新联系人列表显示
- 清空表单
- 显示成功提示

**关键代码**：
```java
private void addContact() {
    String name = nameField.getText().trim();
    String phone = phoneField.getText().trim();
    String email = emailField.getText().trim();
    String address = addressArea.getText().trim();

    if (name.isEmpty() || phone.isEmpty()) {
        JOptionPane.showMessageDialog(this, "姓名和电话不能为空", "错误", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Contact contact = new Contact(name, phone, email, address);
    contacts.add(contact);
    storageManager.saveContacts(contacts);
    updateContactList();
    clearForm();
    JOptionPane.showMessageDialog(this, "联系人添加成功", "成功", JOptionPane.INFORMATION_MESSAGE);
}
```

#### 3. 更新联系人功能

**实现方法**：
- 检查是否选择了联系人
- 获取表单输入数据
- 验证姓名和电话是否为空
- 更新选中的Contact对象
- 调用StorageManager保存数据
- 更新联系人列表显示
- 显示成功提示

**关键代码**：
```java
private void updateContact() {
    if (selectedIndex < 0) {
        JOptionPane.showMessageDialog(this, "请先选择要更新的联系人", "错误", JOptionPane.ERROR_MESSAGE);
        return;
    }

    String name = nameField.getText().trim();
    String phone = phoneField.getText().trim();
    String email = emailField.getText().trim();
    String address = addressArea.getText().trim();

    if (name.isEmpty() || phone.isEmpty()) {
        JOptionPane.showMessageDialog(this, "姓名和电话不能为空", "错误", JOptionPane.ERROR_MESSAGE);
        return;
    }

    Contact contact = contacts.get(selectedIndex);
    contact.setName(name);
    contact.setPhone(phone);
    contact.setEmail(email);
    contact.setAddress(address);

    storageManager.saveContacts(contacts);
    updateContactList();
    JOptionPane.showMessageDialog(this, "联系人更新成功", "成功", JOptionPane.INFORMATION_MESSAGE);
}
```

#### 4. 删除联系人功能

**实现方法**：
- 检查是否选择了联系人
- 显示确认对话框
- 确认后从contacts列表中删除
- 调用StorageManager保存数据
- 更新联系人列表显示
- 清空表单
- 重置selectedIndex
- 显示成功提示

**关键代码**：
```java
private void deleteContact() {
    if (selectedIndex < 0) {
        JOptionPane.showMessageDialog(this, "请先选择要删除的联系人", "错误", JOptionPane.ERROR_MESSAGE);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, "确定要删除此联系人吗？", "确认", JOptionPane.YES_NO_OPTION);
    if (confirm == JOptionPane.YES_OPTION) {
        contacts.remove(selectedIndex);
        storageManager.saveContacts(contacts);
        updateContactList();
        clearForm();
        selectedIndex = -1;
        JOptionPane.showMessageDialog(this, "联系人删除成功", "成功", JOptionPane.INFORMATION_MESSAGE);
    }
}
```

#### 5. 数据存储功能

**实现方法**：
- 使用JSON格式存储数据
- 保存时将Contact对象转换为JSONObject，再添加到JSONArray
- 将JSONArray转换为字符串写入文件
- 加载时读取文件内容，解析为JSONArray，再转换为Contact对象列表

**关键代码**：
```java
public void saveContacts(List<Contact> contacts) {
    SimpleJSON.JSONArray jsonArray = new SimpleJSON.JSONArray();

    for (Contact contact : contacts) {
        SimpleJSON.JSONObject jsonObject = new SimpleJSON.JSONObject();
        jsonObject.put("name", contact.getName());
        jsonObject.put("phone", contact.getPhone());
        jsonObject.put("email", contact.getEmail());
        jsonObject.put("address", contact.getAddress());
        jsonArray.put(jsonObject);
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
        writer.write(jsonArray.toString());
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public List<Contact> loadContacts() {
    List<Contact> contacts = new ArrayList<>();
    File file = new File(FILE_NAME);

    if (!file.exists()) {
        return contacts;
    }

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        StringBuilder jsonContent = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            jsonContent.append(line);
        }

        SimpleJSON.JSONArray jsonArray = SimpleJSON.parseJSONArray(jsonContent.toString());
        for (int i = 0; i < jsonArray.length(); i++) {
            SimpleJSON.JSONObject jsonObject = jsonArray.getJSONObject(i);
            Contact contact = new Contact();
            contact.setName(jsonObject.getString("name"));
            contact.setPhone(jsonObject.getString("phone"));
            contact.setEmail(jsonObject.getString("email"));
            contact.setAddress(jsonObject.getString("address"));
            contacts.add(contact);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }

    return contacts;
}
```

## 系统实验与测试

### 测试环境

- 操作系统：Windows 10
- JDK版本：Java 8或更高版本
- 开发工具：任何Java IDE或文本编辑器

### 测试用例

#### 1. 添加联系人测试

**测试步骤**：
1. 启动应用程序
2. 在姓名字段输入"张三"
3. 在电话字段输入"13800138000"
4. 在邮箱字段输入"zhangsan@example.com"
5. 在地址字段输入"北京市朝阳区"
6. 点击"添加"按钮

**预期结果**：
- 联系人列表中显示"张三 - 13800138000"
- 表单清空
- 显示"联系人添加成功"提示

#### 2. 更新联系人测试

**测试步骤**：
1. 在联系人列表中选择"张三"
2. 修改电话为"13900139000"
3. 点击"更新"按钮

**预期结果**：
- 联系人列表中显示"张三 - 13900139000"
- 显示"联系人更新成功"提示

#### 3. 删除联系人测试

**测试步骤**：
1. 在联系人列表中选择"张三"
2. 点击"删除"按钮
3. 在确认对话框中点击"是"

**预期结果**：
- 联系人列表中不再显示"张三"
- 表单清空
- 显示"联系人删除成功"提示

#### 4. 输入验证测试

**测试步骤**：
1. 点击"添加"按钮（不输入任何信息）

**预期结果**：
- 显示"姓名和电话不能为空"错误提示

#### 5. 数据持久化测试

**测试步骤**：
1. 添加多个联系人
2. 关闭应用程序
3. 重新启动应用程序

**预期结果**：
- 联系人列表中显示之前添加的联系人

### 测试结果

| 测试用例 | 测试结果 | 备注 |
|----------|----------|------|
| 添加联系人测试 | 通过 | 成功添加联系人并显示 |
| 更新联系人测试 | 通过 | 成功更新联系人信息 |
| 删除联系人测试 | 通过 | 成功删除联系人 |
| 输入验证测试 | 通过 | 正确提示必填字段 |
| 数据持久化测试 | 通过 | 重启后数据保留 |

## 课程设计总结

### 完成的功能

1. **核心功能**
   - 联系人的添加、修改、删除功能
   - 联系人详情的查看功能
   - 表单清空功能
   - 输入验证功能
   - 数据持久化存储功能

2. **技术实现**
   - 使用Java Swing构建GUI界面
   - 自定义JSON工具类处理数据序列化和反序列化
   - 采用分层设计模式，代码结构清晰
   - 实现了完整的错误处理和用户提示

### 技术亮点

1. **模块化设计**：将系统分为界面层、数据层、存储层和工具层，各模块职责明确，耦合度低。

2. **自定义JSON工具**：实现了简单的JSON解析和生成功能，无需依赖外部库，降低了系统复杂度。

3. **响应式界面**：使用JSplitPane实现左右面板的分割和调整，提高了用户体验。

4. **完善的错误处理**：对用户输入进行验证，对文件操作异常进行捕获和处理，增强了系统的稳定性。

5. **数据持久化**：使用JSON格式存储数据，既保证了数据的可读性，又实现了数据的持久化。

### 存在的问题与改进方向

1. **存在的问题**
   - JSON解析功能较为简单，仅支持基本格式，对复杂JSON格式的处理能力有限。
   - 联系人列表没有实现搜索和排序功能。
   - 界面美观度有待提高。

2. **改进方向**
   - 引入第三方JSON库（如Gson或Jackson），提高JSON处理的稳定性和效率。
   - 添加联系人搜索和排序功能。
   - 使用更现代的GUI框架（如JavaFX）或美化Swing界面。
   - 增加联系人分组功能。
   - 实现数据备份和恢复功能。

### 收获与体会

通过本次课程设计，我深入学习了Java Swing GUI编程、JSON数据处理、文件IO操作等知识点，掌握了桌面应用程序的开发流程和方法。同时，我也体会到了模块化设计和代码组织的重要性，学会了如何构建一个结构清晰、功能完整的应用程序。

在开发过程中，我遇到了一些问题，如JSON解析逻辑的实现、界面布局的调整等，但通过查阅资料和不断调试，最终成功解决了这些问题。这让我意识到，在编程过程中，遇到问题并不可怕，关键是要保持耐心，积极寻找解决方案。

本次课程设计不仅提高了我的编程能力，也培养了我的系统设计思维和问题解决能力，为今后的学习和工作打下了坚实的基础。

## 运行说明

### 编译与运行

1. **编译**
   ```bash
   javac AddressBookApp.java Contact.java StorageManager.java SimpleJSON.java
   ```

2. **运行**
   ```bash
   java AddressBookApp
   ```

### 项目结构

```
├── AddressBookApp.java  # 主应用程序类
├── Contact.java         # 联系人实体类
├── StorageManager.java  # 存储管理类
├── SimpleJSON.java      # JSON工具类
├── contacts.json        # 联系人数据文件（运行后自动生成）
└── README.md            # 项目说明文件
```

### 注意事项

1. 确保Java环境已正确安装和配置。
2. 程序运行时会在当前目录生成contacts.json文件用于存储联系人数据。
3. 姓名和电话为必填字段，添加或更新联系人时不能为空。
4. 邮箱和地址为选填字段，可以为空。
