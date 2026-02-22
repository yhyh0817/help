# 学生管理系统 README

## 1. 系统概述

学生管理系统是一个基于Java Swing开发的桌面应用程序，用于管理学生信息、课程信息、成绩信息和用户信息。系统采用分层架构设计，包括UI层、业务逻辑层、数据模型层和数据存储层，实现了完整的学生管理功能。

### 1.1 系统功能

- **学生管理**：添加、修改、删除、查询学生信息
- **课程管理**：添加、修改、删除、查询课程信息
- **成绩管理**：添加、修改、删除、查询成绩信息，计算课程平均分、最高分、最低分
- **用户管理**：用户登录、修改密码
- **数据导出**：导出学生信息、成绩信息为CSV格式
- **数据持久化**：使用JSON文件存储数据

### 1.2 技术栈

- **开发语言**：Java
- **UI框架**：Swing
- **数据存储**：JSON文件
- **项目结构**：分层架构

## 2. 系统分析

### 2.1 需求分析

1. **功能需求**：
   - 学生信息管理：包括学生基本信息的增删改查
   - 课程信息管理：包括课程基本信息的增删改查
   - 成绩信息管理：包括成绩的录入、修改、删除和查询
   - 用户管理：包括用户登录和密码修改
   - 数据导出：支持将学生信息和成绩信息导出为CSV格式

2. **非功能需求**：
   - 易用性：界面友好，操作简单
   - 可靠性：数据安全存储，系统稳定运行
   - 可扩展性：系统架构清晰，便于后续功能扩展

### 2.2 系统架构

系统采用分层架构设计，包括以下层次：

| 层次 | 职责 | 主要组件 |
|------|------|----------|
| UI层 | 用户界面展示和交互 | LoginFrame, MainFrame, 各功能面板和对话框 |
| 业务逻辑层 | 处理业务逻辑 | StudentManager, CourseManager, ScoreManager, UserManager |
| 数据模型层 | 定义数据结构 | Student, Course, Score, User |
| 数据存储层 | 数据持久化 | JsonStorage |
| 工具层 | 提供辅助功能 | PasswordUtils, ExportUtils, ValidationUtils |

### 2.3 数据流程图

```mermaid
sequenceDiagram
    participant User as 用户
    participant UI as 界面层
    participant Manager as 业务逻辑层
    participant Storage as 存储层
    participant File as JSON文件

    User->>UI: 操作请求
    UI->>Manager: 调用业务方法
    Manager->>Storage: 数据操作
    Storage->>File: 读写文件
    File-->>Storage: 返回数据
    Storage-->>Manager: 返回结果
    Manager-->>UI: 返回结果
    UI-->>User: 展示结果
```

## 3. 概要设计

### 3.1 模块划分

| 模块 | 主要职责 | 文件位置 |
|------|----------|----------|
| 主程序模块 | 系统入口 | src/Main.java |
| 登录模块 | 用户登录验证 | src/ui/LoginFrame.java |
| 主界面模块 | 系统主界面展示 | src/ui/MainFrame.java |
| 学生管理模块 | 学生信息管理 | src/ui/panels/StudentPanel.java, src/manager/StudentManager.java |
| 课程管理模块 | 课程信息管理 | src/ui/panels/CoursePanel.java, src/manager/CourseManager.java |
| 成绩管理模块 | 成绩信息管理 | src/ui/panels/ScorePanel.java, src/manager/ScoreManager.java |
| 用户管理模块 | 用户信息管理 | src/ui/panels/UserPanel.java, src/manager/UserManager.java |
| 数据存储模块 | 数据持久化 | src/storage/JsonStorage.java |
| 工具模块 | 辅助功能 | src/utils/ |

### 3.2 类设计

#### 3.2.1 数据模型类

| 类名 | 职责 | 属性 | 方法 |
|------|------|------|------|
| Student | 学生信息模型 | id, name, gender, age, className, major, phone, email | 构造方法, getter/setter方法, toString() |
| Course | 课程信息模型 | id, name, credits, hours, teacher, description | 构造方法, getter/setter方法, toString() |
| Score | 成绩信息模型 | id, studentId, courseId, score, semester, year | 构造方法, getter/setter方法, toString() |
| User | 用户信息模型 | username, password, name, role | 构造方法, getter/setter方法, toString() |

#### 3.2.2 管理器类

| 类名 | 职责 | 属性 | 方法 |
|------|------|------|------|
| StudentManager | 学生信息管理 | students | addStudent(), updateStudent(), deleteStudent(), findStudentById(), findStudentsByName(), findStudentsByClass(), findStudentsByMajor(), getAllStudents(), getAllClasses(), getAllMajors() |
| CourseManager | 课程信息管理 | courses | addCourse(), updateCourse(), deleteCourse(), findCourseById(), findCoursesByName(), findCoursesByTeacher(), getAllCourses(), getAllTeachers() |
| ScoreManager | 成绩信息管理 | scores | addScore(), updateScore(), deleteScore(), findScoreById(), findScoresByStudentId(), findScoresByCourseId(), findScoresByYear(), findScoresBySemester(), getAllScores(), calculateAverageScore(), calculateMaxScore(), calculateMinScore(), getAllYears(), getAllSemesters() |
| UserManager | 用户信息管理 | users | addUser(), updateUser(), deleteUser(), findUserByUsername(), validateUser(), changePassword(), getAllUsers(), getAllRoles() |

#### 3.2.3 存储类

| 类名 | 职责 | 属性 | 方法 |
|------|------|------|------|
| JsonStorage | 数据持久化 | DATA_DIR | saveStudents(), loadStudents(), saveCourses(), loadCourses(), saveScores(), loadScores(), saveUsers(), loadUsers(), initDefaultData() |

#### 3.2.4 工具类

| 类名 | 职责 | 属性 | 方法 |
|------|------|------|------|
| PasswordUtils | 密码加密 | 无 | encryptPassword(), verifyPassword() |
| ExportUtils | 数据导出 | 无 | exportStudentsToCsv(), exportScoresToCsv(), exportCourseScoreStatsToCsv() |
| ValidationUtils | 数据验证 | 无 | isValidStudentId(), isValidName(), isValidGender(), isValidAge(), isValidPhone(), isValidEmail(), isValidCourseId(), isValidScore(), isValidUsername(), isValidPassword() |

#### 3.2.5 UI类

| 类名 | 职责 | 属性 | 方法 |
|------|------|------|------|
| LoginFrame | 登录界面 | usernameField, passwordField, loginButton, cancelButton, errorLabel, userManager | initComponents(), initData(), login() |
| MainFrame | 主界面 | currentUser, cardLayout, contentPanel, studentPanel, coursePanel, scorePanel, userPanel | initComponents(), createMenuBar(), createNavPanel(), createNavButton(), createStatusPanel() |
| StudentPanel | 学生管理面板 | 学生相关UI组件 | 初始化方法, 增删改查操作方法 |
| CoursePanel | 课程管理面板 | 课程相关UI组件 | 初始化方法, 增删改查操作方法 |
| ScorePanel | 成绩管理面板 | 成绩相关UI组件 | 初始化方法, 增删改查操作方法 |
| UserPanel | 用户管理面板 | 用户相关UI组件 | 初始化方法, 修改密码操作方法 |

## 4. 详细设计

### 4.1 数据模型设计

#### 4.1.1 Student类

```java
public class Student implements Serializable {
    private String id;         // 学号
    private String name;       // 姓名
    private String gender;     // 性别
    private int age;           // 年龄
    private String className;  // 班级
    private String major;      // 专业
    private String phone;      // 手机号
    private String email;      // 邮箱
    
    // 构造方法、getter/setter方法、toString()方法
}
```

#### 4.1.2 Course类

```java
public class Course implements Serializable {
    private String id;          // 课程号
    private String name;        // 课程名称
    private int credits;        // 学分
    private int hours;          // 课时
    private String teacher;     // 教师
    private String description; // 课程描述
    
    // 构造方法、getter/setter方法、toString()方法
}
```

#### 4.1.3 Score类

```java
public class Score implements Serializable {
    private String id;         // 成绩ID
    private String studentId;  // 学生ID
    private String courseId;   // 课程ID
    private double score;      // 分数
    private String semester;   // 学期
    private int year;          // 学年
    
    // 构造方法、getter/setter方法、toString()方法
}
```

#### 4.1.4 User类

```java
public class User implements Serializable {
    private String username;   // 用户名
    private String password;   // 密码
    private String name;       // 姓名
    private String role;       // 角色
    
    // 构造方法、getter/setter方法、toString()方法
}
```

### 4.2 业务逻辑设计

#### 4.2.1 StudentManager类

**主要功能**：管理学生信息，包括添加、修改、删除、查询学生信息。

**核心方法**：
- `addStudent(Student student)`：添加学生
- `updateStudent(Student student)`：更新学生信息
- `deleteStudent(String id)`：删除学生
- `findStudentById(String id)`：根据ID查找学生
- `findStudentsByName(String name)`：根据姓名查找学生
- `findStudentsByClass(String className)`：根据班级查找学生
- `findStudentsByMajor(String major)`：根据专业查找学生
- `getAllStudents()`：获取所有学生
- `getAllClasses()`：获取所有班级
- `getAllMajors()`：获取所有专业

#### 4.2.2 CourseManager类

**主要功能**：管理课程信息，包括添加、修改、删除、查询课程信息。

**核心方法**：
- `addCourse(Course course)`：添加课程
- `updateCourse(Course course)`：更新课程信息
- `deleteCourse(String id)`：删除课程
- `findCourseById(String id)`：根据ID查找课程
- `findCoursesByName(String name)`：根据名称查找课程
- `findCoursesByTeacher(String teacher)`：根据教师查找课程
- `getAllCourses()`：获取所有课程
- `getAllTeachers()`：获取所有教师

#### 4.2.3 ScoreManager类

**主要功能**：管理成绩信息，包括添加、修改、删除、查询成绩信息，计算课程统计数据。

**核心方法**：
- `addScore(Score score)`：添加成绩
- `updateScore(Score score)`：更新成绩信息
- `deleteScore(String id)`：删除成绩
- `findScoreById(String id)`：根据ID查找成绩
- `findScoresByStudentId(String studentId)`：根据学生ID查找成绩
- `findScoresByCourseId(String courseId)`：根据课程ID查找成绩
- `findScoresByYear(int year)`：根据学年查找成绩
- `findScoresBySemester(String semester)`：根据学期查找成绩
- `getAllScores()`：获取所有成绩
- `calculateAverageScore(String courseId)`：计算课程平均分
- `calculateMaxScore(String courseId)`：计算课程最高分
- `calculateMinScore(String courseId)`：计算课程最低分
- `getAllYears()`：获取所有学年
- `getAllSemesters()`：获取所有学期

#### 4.2.4 UserManager类

**主要功能**：管理用户信息，包括用户登录验证、密码修改。

**核心方法**：
- `addUser(User user)`：添加用户
- `updateUser(User user)`：更新用户信息
- `deleteUser(String username)`：删除用户
- `findUserByUsername(String username)`：根据用户名查找用户
- `validateUser(String username, String password)`：验证用户登录
- `changePassword(String username, String oldPassword, String newPassword)`：修改密码
- `getAllUsers()`：获取所有用户
- `getAllRoles()`：获取所有角色

### 4.3 数据存储设计

#### 4.3.1 JsonStorage类

**主要功能**：负责数据的持久化存储，使用JSON文件存储数据。

**核心方法**：
- `saveStudents(List<Student> students)`：保存学生数据
- `loadStudents()`：加载学生数据
- `saveCourses(List<Course> courses)`：保存课程数据
- `loadCourses()`：加载课程数据
- `saveScores(List<Score> scores)`：保存成绩数据
- `loadScores()`：加载成绩数据
- `saveUsers(List<User> users)`：保存用户数据
- `loadUsers()`：加载用户数据
- `initDefaultData()`：初始化默认数据
- `saveData(List<?> list, String filePath)`：通用保存数据方法
- `loadData(String filePath, Class<?> clazz)`：通用加载数据方法
- `objectToJson(Object obj)`：对象转JSON
- `jsonToList(String json, Class<?> clazz)`：JSON转对象列表
- `jsonToObject(String json, Class<?> clazz)`：JSON转对象

### 4.4 工具类设计

#### 4.4.1 PasswordUtils类

**主要功能**：提供密码加密和验证功能。

**核心方法**：
- `encryptPassword(String password)`：加密密码
- `verifyPassword(String inputPassword, String storedPassword)`：验证密码

#### 4.4.2 ExportUtils类

**主要功能**：提供数据导出功能，将数据导出为CSV格式。

**核心方法**：
- `exportStudentsToCsv(List<Student> students, String filePath)`：导出学生信息为CSV
- `exportScoresToCsv(List<Score> scores, String filePath, String studentName, String courseName)`：导出成绩信息为CSV
- `exportCourseScoreStatsToCsv(String courseName, double average, double max, double min, List<Score> scores, String filePath)`：导出课程成绩统计为CSV

#### 4.4.3 ValidationUtils类

**主要功能**：提供数据验证功能，验证各种输入数据的合法性。

**核心方法**：
- `isValidStudentId(String studentId)`：验证学号
- `isValidName(String name)`：验证姓名
- `isValidGender(String gender)`：验证性别
- `isValidAge(int age)`：验证年龄
- `isValidPhone(String phone)`：验证手机号
- `isValidEmail(String email)`：验证邮箱
- `isValidCourseId(String courseId)`：验证课程号
- `isValidScore(double score)`：验证分数
- `isValidUsername(String username)`：验证用户名
- `isValidPassword(String password)`：验证密码

### 4.5 UI设计

#### 4.5.1 登录界面

**功能**：用户登录验证。

**组件**：
- 用户名输入框
- 密码输入框
- 登录按钮
- 取消按钮
- 错误提示标签

**流程**：
1. 用户输入用户名和密码
2. 点击登录按钮
3. 系统验证用户名和密码
4. 验证成功，进入主界面
5. 验证失败，显示错误提示

#### 4.5.2 主界面

**功能**：系统主界面，包含功能导航和各功能模块。

**组件**：
- 菜单栏：文件、系统、帮助
- 左侧导航面板：学生管理、课程管理、成绩管理、用户管理
- 右侧内容面板：各功能模块的具体实现
- 底部状态栏：当前用户信息和版权信息

**流程**：
1. 用户登录成功后进入主界面
2. 通过左侧导航按钮选择功能模块
3. 在右侧内容面板中进行具体操作

## 5. 系统实现

### 5.1 项目结构

```
tqj/
├── src/
│   ├── Main.java                 # 系统入口
│   ├── manager/                  # 业务逻辑层
│   │   ├── StudentManager.java   # 学生管理
│   │   ├── CourseManager.java    # 课程管理
│   │   ├── ScoreManager.java     # 成绩管理
│   │   └── UserManager.java      # 用户管理
│   ├── model/                    # 数据模型层
│   │   ├── Student.java          # 学生模型
│   │   ├── Course.java           # 课程模型
│   │   ├── Score.java            # 成绩模型
│   │   └── User.java             # 用户模型
│   ├── storage/                  # 数据存储层
│   │   └── JsonStorage.java      # JSON存储
│   ├── ui/                       # UI层
│   │   ├── LoginFrame.java       # 登录界面
│   │   ├── MainFrame.java        # 主界面
│   │   ├── dialogs/              # 对话框
│   │   └── panels/               # 功能面板
│   └── utils/                    # 工具层
│       ├── PasswordUtils.java    # 密码工具
│       ├── ExportUtils.java      # 导出工具
│       └── ValidationUtils.java  # 验证工具
├── data/                         # 数据文件
│   ├── students.json             # 学生数据
│   ├── courses.json              # 课程数据
│   ├── scores.json               # 成绩数据
│   └── users.json                # 用户数据
├── bin/                          # 编译输出
├── out/                          # 运行输出
├── .idea/                        # IDE配置
├── tqj.iml                       # 项目配置
└── README.md                     # 项目说明
```

### 5.2 核心功能实现

#### 5.2.1 学生管理功能

**实现文件**：`src/ui/panels/StudentPanel.java`

**功能描述**：实现学生信息的添加、修改、删除、查询功能。

**核心代码**：
- 初始化学生管理面板
- 添加学生对话框
- 修改学生对话框
- 删除学生功能
- 查询学生功能
- 导出学生信息功能

#### 5.2.2 课程管理功能

**实现文件**：`src/ui/panels/CoursePanel.java`

**功能描述**：实现课程信息的添加、修改、删除、查询功能。

**核心代码**：
- 初始化课程管理面板
- 添加课程对话框
- 修改课程对话框
- 删除课程功能
- 查询课程功能

#### 5.2.3 成绩管理功能

**实现文件**：`src/ui/panels/ScorePanel.java`

**功能描述**：实现成绩信息的添加、修改、删除、查询功能，以及课程成绩统计功能。

**核心代码**：
- 初始化成绩管理面板
- 添加成绩对话框
- 修改成绩对话框
- 删除成绩功能
- 查询成绩功能
- 计算课程统计数据功能
- 导出成绩信息功能

#### 5.2.4 用户管理功能

**实现文件**：`src/ui/panels/UserPanel.java`

**功能描述**：实现用户密码修改功能。

**核心代码**：
- 初始化用户管理面板
- 修改密码对话框
- 密码修改功能

### 5.3 数据持久化实现

**实现文件**：`src/storage/JsonStorage.java`

**功能描述**：使用JSON文件存储数据，实现数据的持久化。

**核心代码**：
- 保存数据到JSON文件
- 从JSON文件加载数据
- 对象与JSON的相互转换
- 初始化默认数据

### 5.4 工具类实现

#### 5.4.1 密码工具

**实现文件**：`src/utils/PasswordUtils.java`

**功能描述**：提供密码加密和验证功能，使用MD5算法加密密码。

#### 5.4.2 导出工具

**实现文件**：`src/utils/ExportUtils.java`

**功能描述**：提供数据导出功能，将学生信息、成绩信息导出为CSV格式。

#### 5.4.3 验证工具

**实现文件**：`src/utils/ValidationUtils.java`

**功能描述**：提供数据验证功能，验证各种输入数据的合法性。

## 6. 系统实验与测试

### 6.1 测试环境

- **操作系统**：Windows 10
- **JDK版本**：Java 8+
- **IDE**：IntelliJ IDEA

### 6.2 测试用例

#### 6.2.1 登录功能测试

| 测试编号 | 测试内容 | 预期结果 | 实际结果 | 测试状态 |
|----------|----------|----------|----------|----------|
| TC001 | 正确用户名和密码登录 | 登录成功，进入主界面 | 登录成功，进入主界面 | 通过 |
| TC002 | 错误用户名登录 | 登录失败，显示错误提示 | 登录失败，显示错误提示 | 通过 |
| TC003 | 错误密码登录 | 登录失败，显示错误提示 | 登录失败，显示错误提示 | 通过 |
| TC004 | 空用户名登录 | 登录失败，显示错误提示 | 登录失败，显示错误提示 | 通过 |
| TC005 | 空密码登录 | 登录失败，显示错误提示 | 登录失败，显示错误提示 | 通过 |

#### 6.2.2 学生管理功能测试

| 测试编号 | 测试内容 | 预期结果 | 实际结果 | 测试状态 |
|----------|----------|----------|----------|----------|
| TC006 | 添加学生 | 学生添加成功，列表更新 | 学生添加成功，列表更新 | 通过 |
| TC007 | 修改学生 | 学生信息修改成功，列表更新 | 学生信息修改成功，列表更新 | 通过 |
| TC008 | 删除学生 | 学生删除成功，列表更新 | 学生删除成功，列表更新 | 通过 |
| TC009 | 根据ID查询学生 | 显示符合条件的学生 | 显示符合条件的学生 | 通过 |
| TC010 | 根据姓名查询学生 | 显示符合条件的学生 | 显示符合条件的学生 | 通过 |
| TC011 | 导出学生信息 | 导出CSV文件成功 | 导出CSV文件成功 | 通过 |

#### 6.2.3 课程管理功能测试

| 测试编号 | 测试内容 | 预期结果 | 实际结果 | 测试状态 |
|----------|----------|----------|----------|----------|
| TC012 | 添加课程 | 课程添加成功，列表更新 | 课程添加成功，列表更新 | 通过 |
| TC013 | 修改课程 | 课程信息修改成功，列表更新 | 课程信息修改成功，列表更新 | 通过 |
| TC014 | 删除课程 | 课程删除成功，列表更新 | 课程删除成功，列表更新 | 通过 |
| TC015 | 根据ID查询课程 | 显示符合条件的课程 | 显示符合条件的课程 | 通过 |
| TC016 | 根据名称查询课程 | 显示符合条件的课程 | 显示符合条件的课程 | 通过 |

#### 6.2.4 成绩管理功能测试

| 测试编号 | 测试内容 | 预期结果 | 实际结果 | 测试状态 |
|----------|----------|----------|----------|----------|
| TC017 | 添加成绩 | 成绩添加成功，列表更新 | 成绩添加成功，列表更新 | 通过 |
| TC018 | 修改成绩 | 成绩信息修改成功，列表更新 | 成绩信息修改成功，列表更新 | 通过 |
| TC019 | 删除成绩 | 成绩删除成功，列表更新 | 成绩删除成功，列表更新 | 通过 |
| TC020 | 根据学生ID查询成绩 | 显示符合条件的成绩 | 显示符合条件的成绩 | 通过 |
| TC021 | 根据课程ID查询成绩 | 显示符合条件的成绩 | 显示符合条件的成绩 | 通过 |
| TC022 | 计算课程平均分 | 显示课程平均分 | 显示课程平均分 | 通过 |
| TC023 | 导出成绩信息 | 导出CSV文件成功 | 导出CSV文件成功 | 通过 |

#### 6.2.5 用户管理功能测试

| 测试编号 | 测试内容 | 预期结果 | 实际结果 | 测试状态 |
|----------|----------|----------|----------|----------|
| TC024 | 修改密码 | 密码修改成功 | 密码修改成功 | 通过 |
| TC025 | 错误原密码修改 | 密码修改失败，显示错误提示 | 密码修改失败，显示错误提示 | 通过 |

### 6.3 测试结果

| 测试类别 | 测试用例数 | 通过数 | 失败数 | 通过率 |
|----------|------------|--------|--------|--------|
| 登录功能 | 5 | 5 | 0 | 100% |
| 学生管理 | 6 | 6 | 0 | 100% |
| 课程管理 | 5 | 5 | 0 | 100% |
| 成绩管理 | 7 | 7 | 0 | 100% |
| 用户管理 | 2 | 2 | 0 | 100% |
| **总计** | **25** | **25** | **0** | **100%** |

## 7. 系统使用说明

### 7.1 系统启动

1. 确保安装了Java 8或更高版本
2. 进入项目目录
3. 运行以下命令启动系统：
   ```bash
   java -cp bin Main
   ```

### 7.2 登录系统

1. 系统启动后会显示登录界面
2. 输入默认用户名：`admin`
3. 输入默认密码：`123456`
4. 点击"登录"按钮进入系统

### 7.3 学生管理

1. 在左侧导航面板中点击"学生管理"按钮
2. **添加学生**：点击"添加"按钮，填写学生信息，点击"确定"按钮
3. **修改学生**：选择要修改的学生，点击"修改"按钮，修改学生信息，点击"确定"按钮
4. **删除学生**：选择要删除的学生，点击"删除"按钮，确认删除
5. **查询学生**：在查询框中输入查询条件，选择查询类型，点击"查询"按钮
6. **导出学生信息**：点击"导出"按钮，选择导出路径，导出学生信息为CSV格式

### 7.4 课程管理

1. 在左侧导航面板中点击"课程管理"按钮
2. **添加课程**：点击"添加"按钮，填写课程信息，点击"确定"按钮
3. **修改课程**：选择要修改的课程，点击"修改"按钮，修改课程信息，点击"确定"按钮
4. **删除课程**：选择要删除的课程，点击"删除"按钮，确认删除
5. **查询课程**：在查询框中输入查询条件，选择查询类型，点击"查询"按钮

### 7.5 成绩管理

1. 在左侧导航面板中点击"成绩管理"按钮
2. **添加成绩**：点击"添加"按钮，填写成绩信息，点击"确定"按钮
3. **修改成绩**：选择要修改的成绩，点击"修改"按钮，修改成绩信息，点击"确定"按钮
4. **删除成绩**：选择要删除的成绩，点击"删除"按钮，确认删除
5. **查询成绩**：在查询框中输入查询条件，选择查询类型，点击"查询"按钮
6. **计算课程统计数据**：选择课程，点击"统计"按钮，显示课程平均分、最高分、最低分
7. **导出成绩信息**：点击"导出"按钮，选择导出路径，导出成绩信息为CSV格式

### 7.6 用户管理

1. 在左侧导航面板中点击"用户管理"按钮
2. **修改密码**：点击"修改密码"按钮，输入原密码和新密码，点击"确定"按钮

## 8. 课程设计总结

### 8.1 系统特点

1. **分层架构**：系统采用分层架构设计，代码结构清晰，易于维护和扩展
2. **功能完整**：实现了学生管理、课程管理、成绩管理、用户管理等完整功能
3. **界面友好**：使用Swing开发，界面美观，操作简单
4. **数据安全**：使用JSON文件存储数据，数据持久化可靠
5. **工具完善**：提供了密码加密、数据导出、数据验证等辅助工具

### 8.2 技术亮点

1. **分层架构设计**：清晰的分层架构，各层职责明确，便于代码维护和功能扩展
2. **数据持久化**：使用JSON文件存储数据，实现了简单高效的数据持久化
3. **反射技术**：在JsonStorage类中使用反射技术实现对象与JSON的相互转换
4. **流操作**：在管理器类中使用Java 8的Stream API进行数据操作，代码简洁高效
5. **数据验证**：提供了完整的数据验证功能，确保输入数据的合法性

### 8.3 存在的不足

1. **界面美观度**：Swing界面的美观度有限，不如现代前端框架
2. **数据存储**：使用JSON文件存储数据，在数据量大时性能可能受限
3. **用户权限**：当前系统只有简单的用户登录功能，没有实现完整的用户权限管理
4. **数据备份**：缺少数据备份和恢复功能

### 8.4 改进方向

1. **界面优化**：考虑使用JavaFX或其他现代UI框架提升界面美观度
2. **数据存储**：考虑使用数据库存储数据，提升数据处理性能
3. **权限管理**：实现完整的用户权限管理系统
4. **数据备份**：添加数据备份和恢复功能
5. **网络功能**：考虑添加网络功能，实现多用户同时访问

### 8.5 总结

本学生管理系统是一个功能完整、架构清晰的桌面应用程序，实现了学生信息、课程信息、成绩信息和用户信息的管理功能。系统采用分层架构设计，代码结构清晰，易于维护和扩展。通过本次课程设计，我们学习了Java Swing的使用、分层架构的设计、数据持久化的实现等知识，提高了软件设计和开发能力。

## 9. 参考文献

1. 《Java核心技术》（第11版），Cay S. Horstmann著
2. 《Java Swing图形界面开发》，孙卫琴著
3. 《Java设计模式》， Erich Gamma等著
4. 《JSON必知必会》，Lindsay Bassett著
5. Oracle Java官方文档

## 10. 附录

### 10.1 默认数据

**默认用户**：
- 用户名：admin
- 密码：123456
- 姓名：管理员
- 角色：admin

### 10.2 数据文件格式

#### 10.2.1 students.json

```json
[
  {
    "id": "20210001",
    "name": "张三",
    "gender": "男",
    "age": 18,
    "className": "计算机1班",
    "major": "计算机科学与技术",
    "phone": "13800138001",
    "email": "zhangsan@example.com"
  },
  {
    "id": "20210002",
    "name": "李四",
    "gender": "女",
    "age": 19,
    "className": "计算机2班",
    "major": "计算机科学与技术",
    "phone": "13800138002",
    "email": "lisi@example.com"
  }
]
```

#### 10.2.2 courses.json

```json
[
  {
    "id": "CS001",
    "name": "Java程序设计",
    "credits": 4,
    "hours": 64,
    "teacher": "王老师",
    "description": "Java语言基础和应用"
  },
  {
    "id": "CS002",
    "name": "数据结构",
    "credits": 3,
    "hours": 48,
    "teacher": "李老师",
    "description": "数据结构基础和算法"
  }
]
```

#### 10.2.3 scores.json

```json
[
  {
    "id": "SC001",
    "studentId": "20210001",
    "courseId": "CS001",
    "score": 95,
    "semester": "第一学期",
    "year": 2021
  },
  {
    "id": "SC002",
    "studentId": "20210002",
    "courseId": "CS001",
    "score": 88,
    "semester": "第一学期",
    "year": 2021
  }
]
```

#### 10.2.4 users.json

```json
[
  {
    "username": "admin",
    "password": "123456",
    "name": "管理员",
    "role": "admin"
  }
]
```

### 10.3 常见问题解答

**Q1: 系统启动失败怎么办？**
A: 检查是否安装了Java 8或更高版本，检查数据目录是否存在。

**Q2: 登录失败怎么办？**
A: 检查用户名和密码是否正确，默认用户名是admin，密码是123456。

**Q3: 数据保存失败怎么办？**
A: 检查数据目录是否有写入权限，检查JSON文件格式是否正确。

**Q4: 如何导出数据？**
A: 在各功能面板中点击"导出"按钮，选择导出路径即可。

**Q5: 如何修改密码？**
A: 在用户管理面板中点击"修改密码"按钮，输入原密码和新密码即可。

---

**项目作者**：汤启杰
**开发时间**：2026年
**版本**：1.0.0