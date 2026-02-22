# 电话本管理系统

## 项目概述

电话本管理系统是一个基于Java Swing开发的桌面应用程序，用于管理个人联系人信息。该系统提供了联系人的添加、编辑、删除、搜索等基本功能，同时支持将联系人信息导出为CSV文件和从CSV文件导入联系人信息。系统使用JSON文件作为数据存储介质，实现了数据的持久化存储。

## 系统分析

### 功能需求分析

1. **联系人管理功能**：
   - 添加新联系人
   - 编辑现有联系人
   - 删除联系人（支持单个删除和批量删除）
   - 查看联系人列表

2. **搜索功能**：
   - 根据姓名、电话、邮箱进行模糊搜索

3. **数据导入导出功能**：
   - 将联系人信息导出为CSV文件
   - 从CSV文件导入联系人信息

4. **用户界面需求**：
   - 直观的主界面，显示联系人列表
   - 简洁的添加/编辑联系人对话框
   - 响应式的操作反馈
   - 支持键盘快捷键

### 技术需求分析

1. **开发语言**：Java
2. **GUI框架**：Swing
3. **数据存储**：JSON文件
4. **数据格式**：
   - 内部存储：JSON
   - 导出格式：CSV

## 系统设计

### 概要设计

系统采用经典的MVC（Model-View-Controller）设计模式，将系统分为三个主要层次：

1. **模型层（Model）**：
   - `Contact`类：表示联系人实体，包含联系人的各种属性

2. **视图层（View）**：
   - `MainFrame`类：主界面，显示联系人列表和提供各种操作按钮
   - `ContactDialog`类：添加/编辑联系人的对话框

3. **控制器层（Controller）**：
   - `ContactController`类：处理业务逻辑，连接模型和视图

4. **工具类**：
   - `SimpleJsonUtil`类：处理JSON数据的读写操作

### 详细设计

#### 1. 模型层

##### `Contact`类

**文件路径**：`src/com/phonebook/model/Contact.java`

**类描述**：联系人实体类，用于表示联系人信息。

**成员变量**：
| 变量名 | 类型 | 访问修饰符 | 描述 |
|--------|------|------------|------|
| `id` | `int` | `private` | 联系人唯一标识符 |
| `name` | `String` | `private` | 联系人姓名 |
| `phone` | `String` | `private` | 联系人电话 |
| `email` | `String` | `private` | 联系人邮箱 |
| `address` | `String` | `private` | 联系人地址 |
| `birthday` | `Date` | `private` | 联系人出生日期 |

**构造方法**：
| 方法签名 | 描述 |
|---------|------|
| `Contact()` | 默认构造方法，创建一个空联系人对象 |
| `Contact(int id, String name, String phone, String email, String address, Date birthday)` | 带参数的构造方法，创建一个完整的联系人对象 |

**成员方法**：
| 方法签名 | 返回类型 | 描述 |
|---------|---------|------|
| `getId()` | `int` | 获取联系人ID |
| `setId(int id)` | `void` | 设置联系人ID |
| `getName()` | `String` | 获取联系人姓名 |
| `setName(String name)` | `void` | 设置联系人姓名 |
| `getPhone()` | `String` | 获取联系人电话 |
| `setPhone(String phone)` | `void` | 设置联系人电话 |
| `getEmail()` | `String` | 获取联系人邮箱 |
| `setEmail(String email)` | `void` | 设置联系人邮箱 |
| `getAddress()` | `String` | 获取联系人地址 |
| `setAddress(String address)` | `void` | 设置联系人地址 |
| `getBirthday()` | `Date` | 获取联系人出生日期 |
| `setBirthday(Date birthday)` | `void` | 设置联系人出生日期 |
| `toString()` | `String` | 将联系人对象转换为字符串表示 |

#### 2. 控制器层

##### `ContactController`类

**文件路径**：`src/com/phonebook/controller/ContactController.java`

**类描述**：联系人控制器类，处理联系人的业务逻辑，连接模型和视图。

**成员变量**：
| 变量名 | 类型 | 访问修饰符 | 描述 |
| --- | --- | --- | --- |
| `contacts` | `List<Contact>` | `private` | 存储所有联系人的列表 |

**构造方法**：
| 方法签名 | 描述 |
| --- | --- |
| `ContactController()` | 构造方法，初始化联系人列表，从JSON文件中读取数据 |

**成员方法**：
| 方法签名 | 返回类型 | 描述 |
| --- | --- | --- |
| `getAllContacts()` | `List<Contact>` | 获取所有联系人的列表（返回副本） |
| `getContactById(int id)` | `Contact` | 根据ID获取联系人 |
| `addContact(Contact contact)` | `void` | 添加新联系人 |
| `updateContact(Contact contact)` | `void` | 更新现有联系人 |
| `deleteContact(int id)` | `void` | 删除指定ID的联系人 |
| `deleteContacts(List<Integer> ids)` | `void` | 批量删除指定ID的联系人 |
| `searchContacts(String keyword)` | `List<Contact>` | 根据关键词搜索联系人 |
| `exportToCsv(String filePath)` | `void` | 将联系人导出为CSV文件 |
| `importFromCsv(String filePath)` | `void` | 从CSV文件导入联系人 |
| `saveContacts()` | `void` | 保存联系人列表到JSON文件 |

#### 3. 视图层

##### `MainFrame`类

**文件路径**：`src/com/phonebook/view/MainFrame.java`

**类描述**：主界面类，显示联系人列表和提供各种操作按钮。

**成员变量**：
| 变量名 | 类型 | 访问修饰符 | 描述 |
| --- | --- | --- | --- |
| `contactController` | `ContactController` | `private` | 联系人控制器实例 |
| `contactTable` | `JTable` | `private` | 显示联系人列表的表格 |
| `tableModel` | `DefaultTableModel` | `private` | 表格数据模型 |
| `searchField` | `JTextField` | `private` | 搜索输入框 |
| `statusLabel` | `JLabel` | `private` | 状态栏标签，显示操作反馈 |

**构造方法**：
| 方法签名 | 描述 |
| --- | --- |
| `MainFrame()` | 构造方法，初始化界面和加载联系人数据 |

**成员方法**：
| 方法签名 | 返回类型 | 描述 |
| --- | --- | --- |
| `initUI()` | `void` | 初始化用户界面 |
| `createMenuBar()` | `JMenuBar` | 创建菜单栏 |
| `createToolBar()` | `JToolBar` | 创建工具栏 |
| `createSearchPanel()` | `JPanel` | 创建搜索面板 |
| `createStatusPanel()` | `JPanel` | 创建状态栏面板 |
| `createContactPanel()` | `JPanel` | 创建联系人列表面板 |
| `loadContacts()` | `void` | 加载联系人数据到表格 |
| `showAddContactDialog()` | `void` | 显示添加联系人对话框 |
| `showEditContactDialog()` | `void` | 显示编辑联系人对话框 |
| `deleteSelectedContact()` | `void` | 删除选中的联系人 |
| `searchContacts()` | `void` | 执行联系人搜索 |
| `showAboutDialog()` | `void` | 显示关于对话框 |
| `exportToCsv()` | `void` | 导出联系人为CSV文件 |
| `importFromCsv()` | `void` | 从CSV文件导入联系人 |
| `addKeyboardShortcuts()` | `void` | 添加键盘快捷键 |
| `main(String[] args)` | `void` | 主方法，启动应用程序 |

##### `ContactDialog`类

**文件路径**：`src/com/phonebook/view/ContactDialog.java`

**类描述**：添加/编辑联系人的对话框。

**成员变量**：
| 变量名 | 类型 | 访问修饰符 | 描述 |
| --- | --- | --- | --- |
| `confirmed` | `boolean` | `private` | 标记用户是否确认操作 |
| `contact` | `Contact` | `private` | 联系人对象 |
| `nameField` | `JTextField` | `private` | 姓名输入框 |
| `phoneField` | `JTextField` | `private` | 电话输入框 |
| `emailField` | `JTextField` | `private` | 邮箱输入框 |
| `addressField` | `JTextField` | `private` | 地址输入框 |
| `birthdayField` | `JTextField` | `private` | 生日输入框 |
| `sdf` | `SimpleDateFormat` | `private` | 日期格式化工具 |

**构造方法**：
| 方法签名 | 描述 |
| --- | --- |
| `ContactDialog(Frame owner, String title)` | 构造方法，创建添加联系人对话框 |
| `ContactDialog(Frame owner, String title, Contact contact)` | 构造方法，创建编辑联系人对话框 |

**成员方法**：
| 方法签名 | 返回类型 | 描述 |
| --- | --- | --- |
| `initUI()` | `void` | 初始化用户界面 |
| `fillFields()` | `void` | 填充联系人数据到输入框 |
| `confirm()` | `void` | 确认操作，验证输入并保存数据 |
| `isConfirmed()` | `boolean` | 检查用户是否确认操作 |
| `getContact()` | `Contact` | 获取联系人对象 |

#### 4. 工具类

##### `SimpleJsonUtil`类

**文件路径**：`src/com/phonebook/util/SimpleJsonUtil.java`

**类描述**：JSON工具类，处理联系人数据的JSON序列化和反序列化。

**成员变量**：
| 变量名 | 类型 | 访问修饰符 | 描述 |
| --- | --- | --- | --- |
| `FILE_PATH` | `String` | `private static final` | JSON文件路径 |
| `DATE_FORMAT` | `SimpleDateFormat` | `private static final` | 日期格式化工具 |

**成员方法**：
| 方法签名 | 返回类型 | 描述 |
| --- | --- | --- |
| `readContacts()` | `List<Contact>` | 从JSON文件读取联系人列表 |
| `parseContact(String json)` | `Contact` | 解析JSON字符串为Contact对象 |
| `writeContacts(List<Contact> contacts)` | `void` | 将联系人列表写入JSON文件 |
| `escapeJson(String s)` | `String` | 转义JSON字符串中的特殊字符 |
| `getNextId(List<Contact> contacts)` | `int` | 获取下一个可用的联系人ID |

## 系统实现

### 数据存储实现

系统使用`contacts.json`文件存储联系人数据，文件格式如下：

```json
[
   {
      "id": 1,
      "name": "张三",
      "phone": "13800138000",
      "email": "zhangsan@example.com",
      "address": "北京市朝阳区",
      "birthday": "1990-01-01"
   },
   {
      "id": 2,
      "name": "李四",
      "phone": "13900139000",
      "email": "lisi@example.com",
      "address": "上海市浦东新区",
      "birthday": "1992-03-15"
   }
]
```

### 界面实现

#### 主界面

主界面包含以下部分：
1. **菜单栏**：包含文件、编辑、帮助菜单
2. **工具栏**：包含添加、编辑、删除、刷新按钮
3. **联系人列表**：以表格形式显示联系人信息
4. **搜索面板**：包含搜索输入框和搜索按钮
5. **状态栏**：显示操作反馈和系统状态

#### 添加/编辑联系人对话框

对话框包含以下输入字段：
1. **姓名**：必填字段
2. **电话**：必填字段
3. **邮箱**：可选字段
4. **地址**：可选字段
5. **生日**：可选字段，格式为yyyy-MM-dd

### 功能实现

#### 联系人管理

1. **添加联系人**：
   - 点击"添加"按钮或使用快捷键Ctrl+A
   - 在对话框中填写联系人信息
   - 点击"确定"按钮保存

2. **编辑联系人**：
   - 选择要编辑的联系人
   - 点击"编辑"按钮或使用快捷键Ctrl+E
   - 在对话框中修改联系人信息
   - 点击"确定"按钮保存

3. **删除联系人**：
   - 选择要删除的联系人（可多选）
   - 点击"删除"按钮或使用Delete键
   - 在确认对话框中点击"确定"按钮

4. **搜索联系人**：
   - 在搜索框中输入关键词
   - 点击"搜索"按钮或按Enter键
   - 表格会显示匹配的联系人

#### 导入导出功能

1. **导出为CSV**：
   - 在文件菜单中选择"导出为CSV"
   - 选择保存位置和文件名
   - 点击"保存"按钮

2. **从CSV导入**：
   - 在文件菜单中选择"从CSV导入"
   - 选择要导入的CSV文件
   - 点击"打开"按钮

## 系统实验与测试

### 功能测试

#### 测试用例1：添加联系人

**测试步骤**：
1. 启动应用程序
2. 点击"添加"按钮
3. 在对话框中填写联系人信息
4. 点击"确定"按钮

**预期结果**：
- 联系人成功添加到列表中
- 状态栏显示"联系人添加成功"
- JSON文件中包含新添加的联系人

#### 测试用例2：编辑联系人

**测试步骤**：
1. 启动应用程序
2. 选择一个联系人
3. 点击"编辑"按钮
4. 在对话框中修改联系人信息
5. 点击"确定"按钮

**预期结果**：
- 联系人信息成功更新
- 状态栏显示"联系人编辑成功"
- JSON文件中联系人信息已更新

#### 测试用例3：删除联系人

**测试步骤**：
1. 启动应用程序
2. 选择一个联系人
3. 点击"删除"按钮
4. 在确认对话框中点击"确定"按钮

**预期结果**：
- 联系人成功从列表中删除
- 状态栏显示"联系人删除成功"
- JSON文件中联系人已删除

#### 测试用例4：搜索联系人

**测试步骤**：
1. 启动应用程序
2. 在搜索框中输入关键词
3. 点击"搜索"按钮

**预期结果**：
- 表格显示匹配的联系人
- 状态栏显示"找到X个匹配的联系人"

#### 测试用例5：导出为CSV

**测试步骤**：
1. 启动应用程序
2. 在文件菜单中选择"导出为CSV"
3. 选择保存位置和文件名
4. 点击"保存"按钮

**预期结果**：
- CSV文件成功生成
- 状态栏显示"导出成功：文件路径"
- CSV文件包含所有联系人信息

#### 测试用例6：从CSV导入

**测试步骤**：
1. 准备一个包含联系人信息的CSV文件
2. 启动应用程序
3. 在文件菜单中选择"从CSV导入"
4. 选择准备好的CSV文件
5. 点击"打开"按钮

**预期结果**：
- 联系人成功导入
- 表格显示导入的联系人
- 状态栏显示"导入成功：文件路径"
- JSON文件中包含导入的联系人

### 兼容性测试

#### 测试环境

1. **操作系统**：
   - Windows 10
   - Windows 11

2. **Java版本**：
   - Java 8
   - Java 11
   - Java 17

#### 测试结果

| 测试环境 | 测试结果 |
| --- | --- |
| Windows 10 + Java 8 | 正常运行 |
| Windows 10 + Java 11 | 正常运行 |
| Windows 10 + Java 17 | 正常运行 |
| Windows 11 + Java 8 | 正常运行 |
| Windows 11 + Java 11 | 正常运行 |
| Windows 11 + Java 17 | 正常运行 |

### 性能测试

#### 测试场景

1. **联系人数量**：1000个联系人

2. **操作响应时间**：
   - 加载联系人列表：< 1秒
   - 添加联系人：< 0.5秒
   - 编辑联系人：< 0.5秒
   - 删除联系人：< 0.5秒
   - 搜索联系人：< 0.5秒
   - 导出CSV：< 1秒
   - 导入CSV：< 1秒

**测试结果**：所有操作响应时间均在预期范围内，系统性能良好。

## 课程设计总结

### 设计亮点

1. **MVC设计模式**：采用经典的MVC设计模式，使代码结构清晰，职责分明，易于维护和扩展。

2. **数据持久化**：使用JSON文件作为存储介质，实现了数据的持久化存储，无需数据库支持，简化了系统部署。

3. **用户友好界面**：
   - 直观的表格布局，清晰显示联系人信息
   - 简洁的添加/编辑对话框
   - 响应式的操作反馈
   - 支持键盘快捷键，提高操作效率

4. **功能完整性**：
   - 实现了联系人的基本管理功能
   - 支持搜索功能
   - 支持数据导入导出功能
   - 支持批量操作

5. **代码质量**：
   - 代码结构清晰，命名规范
   - 适当的注释
   - 异常处理机制
   - 输入验证

### 技术难点及解决方案

1. **JSON数据解析**：
   - **难点**：需要手动解析JSON字符串，处理各种边界情况
   - **解决方案**：实现了`SimpleJsonUtil`类，使用字符串操作和正则表达式解析JSON数据

2. **日期格式处理**：
   - **难点**：在JSON存储和用户输入中处理日期格式
   - **解决方案**：使用`SimpleDateFormat`类统一日期格式，在存储和显示时进行转换

3. **CSV文件处理**：
   - **难点**：处理CSV文件的读写，包括分隔符和转义字符
   - **解决方案**：使用`BufferedReader`和`BufferedWriter`进行文件操作，处理CSV格式的特殊性

4. **批量操作实现**：
   - **难点**：实现批量删除功能，需要处理多选和确认操作
   - **解决方案**：使用`ListSelectionModel.MULTIPLE_INTERVAL_SELECTION`支持多选，通过循环处理选中的行

### 改进空间

1. **数据验证**：
   - 可以增加更严格的输入验证，如电话号码格式验证、邮箱格式验证等

2. **数据加密**：
   - 可以对存储的联系人信息进行加密，提高安全性

3. **备份功能**：
   - 可以添加自动备份功能，防止数据丢失

4. **界面美化**：
   - 可以使用更现代的UI库，如JavaFX，提高界面美观度

5. **多语言支持**：
   - 可以添加多语言支持，适应不同用户的需求

6. **云同步**：
   - 可以添加云同步功能，实现多设备数据共享

## 使用说明

### 系统要求

1. **Java运行环境**：Java 8或更高版本
2. **操作系统**：Windows、macOS、Linux

### 启动方法

1. **方法一**：直接运行JAR文件
   - 双击`phonebook.jar`文件

2. **方法二**：通过命令行运行
   - 打开命令行终端
   - 进入项目目录
   - 执行命令：`java -jar phonebook.jar`

### 键盘快捷键

| 快捷键 | 功能 |
| --- | --- |
| Ctrl+A | 添加联系人 |
| Ctrl+E | 编辑联系人 |
| Delete | 删除联系人 |
| F5 | 刷新联系人列表 |
| Ctrl+F | 聚焦搜索框 |
| Enter | 执行搜索 |

### 数据文件

- **联系人数据**：存储在`contacts.json`文件中
- **CSV导出文件**：用户指定的文件路径
- **CSV导入文件**：用户选择的CSV文件

## 项目结构

```
phonebook/
├── src/
│   └── com/
│       └── phonebook/
│           ├── controller/
│           │   └── ContactController.java
│           ├── model/
│           │   └── Contact.java
│           ├── util/
│           │   └── SimpleJsonUtil.java
│           └── view/
│               ├── ContactDialog.java
│               └── MainFrame.java
├── bin/
│   └── com/
│       └── phonebook/
│           ├── controller/
│           ├── model/
│           ├── util/
│           └── view/
├── contacts.json
├── phonebook.jar
└── README.md
```

## 总结

电话本管理系统是一个功能完整、界面友好的桌面应用程序，实现了联系人的基本管理功能、搜索功能和数据导入导出功能。系统采用MVC设计模式，代码结构清晰，易于维护和扩展。通过本次课程设计，我们学习了Java Swing GUI编程、JSON数据处理、CSV文件操作等技术，提高了软件工程实践能力。

该系统可以满足个人用户管理联系人信息的基本需求，同时也可以作为学习Java桌面应用开发的参考案例。