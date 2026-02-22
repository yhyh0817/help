# 员工管理系统 README

## 1. 系统分析

### 1.1 系统概述
本员工管理系统是一个基于Java Swing的桌面应用程序，用于管理企业员工信息。系统提供了员工信息的添加、编辑、删除和查看功能，采用JSON文件作为数据存储方式，实现了数据的持久化存储。

### 1.2 功能需求分析
- **员工信息管理**：添加新员工、编辑现有员工信息、删除员工
- **数据持久化**：将员工信息存储到JSON文件中，确保系统重启后数据不丢失
- **用户界面**：提供直观、友好的图形用户界面，包含员工列表和表单两个主要视图
- **交互功能**：支持员工信息的选择、编辑和删除操作，包含确认对话框和操作结果提示

### 1.3 技术选型分析
- **前端框架**：Java Swing - 提供跨平台的桌面应用程序界面
- **数据存储**：JSON文件 - 轻量级数据存储格式，便于读写和维护
- **开发语言**：Java - 面向对象编程语言，适合桌面应用开发

## 2. 概要设计

### 2.1 系统架构
系统采用分层架构设计，主要包含以下层次：
- **表现层**：负责用户界面展示和用户交互，包括EmployeeList和EmployeeForm两个组件
- **业务逻辑层**：处理核心业务逻辑，包括EmployeeManagementSystem类
- **数据访问层**：负责数据的存储和读取，包括EmployeeDataManager类
- **数据模型层**：定义数据结构，包括Employee类

### 2.2 模块划分
| 模块名称 | 主要职责 | 对应文件 |
|---------|---------|----------|
| 员工数据模型 | 定义员工信息结构 | Employee.java |
| 数据管理 | 员工数据的CRUD操作和持久化 | EmployeeDataManager.java |
| 员工表单 | 员工信息的添加和编辑 | EmployeeForm.java |
| 员工列表 | 员工信息的展示和选择 | EmployeeList.java |
| 系统核心 | 系统初始化和组件协调 | EmployeeManagementSystem.java |

### 2.3 数据流设计
1. 用户通过EmployeeForm输入员工信息
2. 系统调用EmployeeDataManager将数据保存到内存和JSON文件
3. EmployeeList从EmployeeDataManager获取最新数据并展示
4. 用户在EmployeeList中选择员工进行编辑或删除操作
5. 编辑操作会切换到EmployeeForm并填充现有数据
6. 删除操作会直接调用EmployeeDataManager删除数据

## 3. 详细设计

### 3.1 类设计

#### 3.1.1 Employee类
| 属性 | 类型 | 作用 |
|------|------|------|
| id | String | 员工ID |
| name | String | 员工姓名 |
| age | int | 员工年龄 |
| department | String | 员工部门 |
| salary | double | 员工薪资 |

| 方法 | 参数 | 返回值 | 作用 |
|------|------|--------|------|
| Employee(String, String, int, String, double) | id, name, age, department, salary | 无 | 构造函数，初始化员工对象 |
| getId() | 无 | String | 获取员工ID |
| setId(String) | id | 无 | 设置员工ID |
| getName() | 无 | String | 获取员工姓名 |
| setName(String) | name | 无 | 设置员工姓名 |
| getAge() | 无 | int | 获取员工年龄 |
| setAge(int) | age | 无 | 设置员工年龄 |
| getDepartment() | 无 | String | 获取员工部门 |
| setDepartment(String) | department | 无 | 设置员工部门 |
| getSalary() | 无 | double | 获取员工薪资 |
| setSalary(double) | salary | 无 | 设置员工薪资 |
| toString() | 无 | String | 重写toString方法，返回员工信息字符串 |

#### 3.1.2 EmployeeDataManager类
| 属性 | 类型 | 作用 |
|------|------|------|
| FILE_PATH | String | JSON文件路径，常量值为"employees.json" |
| employees | List<Employee> | 存储员工信息的列表 |

| 方法 | 参数 | 返回值 | 作用 |
|------|------|--------|------|
| EmployeeDataManager() | 无 | 无 | 构造函数，初始化员工列表并加载数据 |
| addEmployee(Employee) | employee | 无 | 添加新员工并保存到文件 |
| updateEmployee(int, Employee) | index, employee | 无 | 更新指定索引的员工信息并保存到文件 |
| deleteEmployee(int) | index | 无 | 删除指定索引的员工并保存到文件 |
| getAllEmployees() | 无 | List<Employee> | 获取所有员工信息 |
| getEmployee(int) | index | Employee | 获取指定索引的员工信息 |
| loadEmployees() | 无 | 无 | 从JSON文件加载员工数据 |
| saveEmployees() | 无 | 无 | 将员工数据保存到JSON文件 |

#### 3.1.3 EmployeeForm类
| 属性 | 类型 | 作用 |
|------|------|------|
| system | EmployeeManagementSystem | 系统核心对象 |
| dataManager | EmployeeDataManager | 数据管理对象 |
| idField | JTextField | 员工ID输入字段 |
| nameField | JTextField | 员工姓名输入字段 |
| ageField | JTextField | 员工年龄输入字段 |
| departmentField | JTextField | 员工部门输入字段 |
| salaryField | JTextField | 员工薪资输入字段 |
| saveButton | JButton | 保存按钮 |
| clearButton | JButton | 清空按钮 |
| editingIndex | int | 当前编辑的员工索引，-1表示添加新员工 |

| 方法 | 参数 | 返回值 | 作用 |
|------|------|--------|------|
| EmployeeForm(EmployeeManagementSystem, EmployeeDataManager) | system, dataManager | 无 | 构造函数，初始化表单组件 |
| initComponents() | 无 | 无 | 初始化UI组件和布局 |
| editEmployee(int, Employee) | index, employee | 无 | 填充表单数据用于编辑 |
| saveEmployee() | 无 | 无 | 保存员工信息，根据editingIndex判断是添加还是更新 |
| clearForm() | 无 | 无 | 清空表单数据 |

#### 3.1.4 EmployeeList类
| 属性 | 类型 | 作用 |
|------|------|------|
| system | EmployeeManagementSystem | 系统核心对象 |
| dataManager | EmployeeDataManager | 数据管理对象 |
| employeeList | JList<Employee> | 员工列表组件 |
| listModel | DefaultListModel<Employee> | 员工列表数据模型 |
| editButton | JButton | 编辑按钮 |
| deleteButton | JButton | 删除按钮 |

| 方法 | 参数 | 返回值 | 作用 |
|------|------|--------|------|
| EmployeeList(EmployeeManagementSystem, EmployeeDataManager) | system, dataManager | 无 | 构造函数，初始化列表组件 |
| initComponents() | 无 | 无 | 初始化UI组件和布局 |
| refreshList() | 无 | 无 | 从数据管理器刷新员工列表 |
| editSelectedEmployee() | 无 | 无 | 编辑选中的员工 |
| deleteSelectedEmployee() | 无 | 无 | 删除选中的员工，包含确认对话框 |
| updateButtonState() | 无 | 无 | 根据选择状态更新按钮可用性 |

#### 3.1.5 EmployeeManagementSystem类
| 属性 | 类型 | 作用 |
|------|------|------|
| tabbedPane | JTabbedPane | 标签面板，包含员工列表和表单两个标签 |
| employeeForm | EmployeeForm | 员工表单组件 |
| employeeList | EmployeeList | 员工列表组件 |
| dataManager | EmployeeDataManager | 数据管理对象 |

| 方法 | 参数 | 返回值 | 作用 |
|------|------|--------|------|
| EmployeeManagementSystem() | 无 | 无 | 构造函数，初始化系统组件 |
| refreshEmployeeList() | 无 | 无 | 刷新员工列表 |
| editEmployee(int, Employee) | index, employee | 无 | 切换到编辑模式并填充数据 |
| main(String[]) | args | 无 | 主方法，启动系统 |

### 3.2 数据库设计
本系统采用JSON文件作为数据存储方式，文件结构如下：

```json
[
  {
    "id": "E001",
    "name": "张三",
    "age": 30,
    "department": "技术部",
    "salary": 8000.0
  },
  {
    "id": "E002",
    "name": "李四",
    "age": 25,
    "department": "市场部",
    "salary": 6000.0
  }
]
```

## 4. 详细实现

### 4.1 数据模型实现
**Employee.java**
- 定义了员工的基本属性：id、name、age、department、salary
- 提供了构造方法和getter/setter方法
- 重写了toString方法，用于在列表中显示员工信息

### 4.2 数据访问层实现
**EmployeeDataManager.java**
- 实现了员工数据的CRUD操作
- 提供了loadEmployees()方法，从JSON文件读取数据
- 提供了saveEmployees()方法，将数据写入JSON文件
- 使用简单的字符串解析和拼接实现JSON的读写，避免引入第三方库

### 4.3 表现层实现
**EmployeeForm.java**
- 使用GridBagLayout布局管理器，创建了员工信息输入表单
- 实现了表单数据的验证和保存功能
- 支持编辑模式，可填充现有员工数据

**EmployeeList.java**
- 使用BorderLayout布局管理器，创建了员工列表和操作按钮
- 实现了员工选择、编辑和删除功能
- 添加了删除确认对话框和操作结果提示

### 4.4 业务逻辑层实现
**EmployeeManagementSystem.java**
- 初始化系统组件和数据管理器
- 创建标签面板，整合员工列表和表单
- 提供组件间的通信接口

## 5. 系统实验与测试

### 5.1 测试环境
- 操作系统：Windows 10
- JDK版本：Java 8或更高版本
- 开发工具：Eclipse/IntelliJ IDEA

### 5.2 测试用例

#### 5.2.1 功能测试
| 测试编号 | 测试功能 | 测试步骤 | 预期结果 | 实际结果 |
|---------|---------|---------|---------|----------|
| TC001 | 添加新员工 | 1. 进入"添加/编辑员工"标签<br>2. 填写员工信息<br>3. 点击"保存"按钮 | 1. 弹出"员工添加成功！"提示<br>2. 员工列表中显示新添加的员工 | 通过 |
| TC002 | 编辑员工信息 | 1. 在员工列表中选择一个员工<br>2. 点击"编辑"按钮<br>3. 修改员工信息<br>4. 点击"保存"按钮 | 1. 弹出"员工信息更新成功！"提示<br>2. 员工列表中显示更新后的员工信息 | 通过 |
| TC003 | 删除员工 | 1. 在员工列表中选择一个员工<br>2. 点击"删除"按钮<br>3. 在确认对话框中点击"是" | 1. 弹出"员工删除成功！"提示<br>2. 员工列表中不再显示被删除的员工 | 通过 |
| TC004 | 数据持久化 | 1. 添加多个员工<br>2. 关闭系统<br>3. 重新启动系统 | 员工列表中显示之前添加的所有员工 | 通过 |

#### 5.2.2 边界测试
| 测试编号 | 测试功能 | 测试步骤 | 预期结果 | 实际结果 |
|---------|---------|---------|---------|----------|
| TC005 | 空表单验证 | 1. 进入"添加/编辑员工"标签<br>2. 直接点击"保存"按钮 | 弹出错误提示，要求输入正确的数字格式 | 通过 |
| TC006 | 无效数据输入 | 1. 进入"添加/编辑员工"标签<br>2. 在年龄字段输入非数字<br>3. 点击"保存"按钮 | 弹出错误提示，要求输入正确的数字格式 | 通过 |
| TC007 | 未选择员工操作 | 1. 在员工列表中不选择任何员工<br>2. 点击"编辑"或"删除"按钮 | 按钮处于禁用状态，无法点击 | 通过 |

### 5.3 测试结果分析
所有测试用例均通过，系统功能正常运行。数据持久化功能工作良好，系统重启后数据保持完整。用户界面响应及时，操作流程顺畅。

## 6. 课程设计总结

### 6.1 系统实现总结
本员工管理系统成功实现了所有需求功能，包括员工信息的添加、编辑、删除和展示，以及数据的持久化存储。系统采用分层架构设计，代码结构清晰，模块职责明确，易于维护和扩展。

### 6.2 技术亮点
- **分层架构**：采用清晰的分层设计，分离了表现层、业务逻辑层和数据访问层
- **数据持久化**：使用JSON文件实现数据的持久化存储，无需数据库依赖
- **用户友好界面**：提供直观、美观的图形用户界面，包含适当的交互反馈
- **错误处理**：实现了基本的错误处理和数据验证，提高系统的健壮性

### 6.3 改进空间
- **数据验证**：可以增加更完善的数据验证逻辑，如ID唯一性检查、年龄范围验证等
- **数据导入导出**：可以添加数据导入导出功能，支持批量操作
- **搜索功能**：可以添加员工信息搜索功能，方便快速找到特定员工
- **排序功能**：可以添加员工列表排序功能，按不同字段排序
- **使用第三方JSON库**：可以使用Jackson或Gson等第三方库来简化JSON的读写操作

### 6.4 收获与体会
通过本次课程设计，我深入了解了Java Swing桌面应用程序的开发流程，掌握了分层架构设计思想和数据持久化技术。在实现过程中，我学会了如何设计合理的类结构和方法，如何处理用户交互和数据验证，以及如何实现数据的持久化存储。这些经验对于我今后的软件开发工作具有重要的参考价值。

## 7. 系统实现细节

### 7.1 数据模型设计

**Employee类**是系统的核心数据模型，设计简洁明了，包含以下关键特性：
- **属性设计**：包含id（员工ID）、name（姓名）、age（年龄）、department（部门）、salary（薪资）五个核心属性，覆盖了员工信息管理的基本需求
- **构造函数**：提供了完整的构造方法，方便创建员工对象
- **封装性**：所有属性均为private，通过public的getter和setter方法访问，保证了数据的安全性
- **字符串表示**：重写了toString()方法，返回格式化的员工信息字符串，使员工对象在列表中能够清晰显示

### 7.2 数据管理实现

**EmployeeDataManager类**负责数据的持久化存储和管理，采用了以下设计思路：
- **存储方式**：使用JSON文件作为存储介质，文件路径固定为"employees.json"，实现了数据的持久化
- **内存缓存**：使用ArrayList<Employee>作为内存缓存，提高数据访问效率
- **CRUD操作**：实现了完整的增删改查方法，包括addEmployee()、updateEmployee()、deleteEmployee()和getAllEmployees()
- **JSON解析**：采用自定义的字符串解析方式处理JSON数据，无需依赖第三方库，简化了项目结构
- **异常处理**：在文件操作中添加了异常处理机制，提高了系统的稳定性

### 7.3 用户界面实现

#### 7.3.1 员工表单（EmployeeForm）
- **布局设计**：使用GridBagLayout布局管理器，实现了表单元素的灵活排列和对齐
- **输入控件**：包含五个JTextField输入字段，分别对应员工的五个属性
- **操作按钮**：提供"保存"和"清空"两个按钮，实现表单的核心功能
- **编辑模式**：通过editingIndex变量区分添加和编辑操作，-1表示添加新员工
- **数据验证**：在保存操作中添加了基本的数据类型验证，确保输入数据的合法性
- **用户反馈**：通过JOptionPane提供操作结果的提示信息，增强用户体验

#### 7.3.2 员工列表（EmployeeList）
- **布局设计**：使用BorderLayout布局，上方为员工列表，下方为操作按钮
- **列表组件**：使用JList<Employee>和DefaultListModel<Employee>实现员工信息的展示
- **选择模式**：设置为单选模式，确保一次只操作一个员工
- **操作按钮**：提供"编辑"和"删除"按钮，根据选择状态动态启用/禁用
- **交互设计**：删除操作前添加确认对话框，防止误操作
- **实时更新**：通过refreshList()方法实现列表数据的实时更新

### 7.4 系统核心实现

**EmployeeManagementSystem类**作为系统的核心，承担了以下职责：
- **组件初始化**：在构造函数中初始化所有系统组件，包括数据管理器、表单和列表
- **界面整合**：使用JTabbedPane创建标签面板，整合员工列表和表单两个主要功能模块
- **组件通信**：提供了组件间通信的接口，如refreshEmployeeList()和editEmployee()方法
- **启动入口**：包含main()方法，作为系统的启动入口点
- **线程安全**：使用SwingUtilities.invokeLater()确保UI操作在EDT线程中执行，保证线程安全

### 7.5 关键技术点

1. **分层架构**：系统采用清晰的分层设计，将表现层、业务逻辑层、数据访问层和数据模型层分离，提高了代码的可维护性和可扩展性

2. **数据持久化**：通过JSON文件实现数据持久化，无需数据库依赖，适合小型应用场景

3. **事件驱动**：采用Swing的事件驱动模型，通过ActionListener和ListSelectionListener处理用户交互

4. **动态UI更新**：实现了UI组件的动态更新，如按钮状态的变化和列表数据的刷新

5. **异常处理**：在关键操作中添加了异常处理机制，提高了系统的健壮性

6. **用户体验**：通过对话框、提示信息等方式增强用户体验，使操作流程更加直观友好

## 8. 运行说明

### 8.1 编译和运行
1. 确保安装了Java 8或更高版本
2. 在命令行中进入项目目录
3. 编译所有Java文件：
   ```
   javac *.java
   ```
4. 运行系统：
   ```
   java EmployeeManagementSystem
   ```

### 8.2 使用说明
1. **添加员工**：
   - 点击"添加/编辑员工"标签
   - 填写员工ID、姓名、年龄、部门和薪资信息
   - 点击"保存"按钮

2. **编辑员工**：
   - 在"员工列表"标签中选择要编辑的员工
   - 点击"编辑"按钮
   - 修改员工信息
   - 点击"保存"按钮

3. **删除员工**：
   - 在"员工列表"标签中选择要删除的员工
   - 点击"删除"按钮
   - 在确认对话框中点击"是"按钮

4. **查看员工列表**：
   - 点击"员工列表"标签，查看所有员工信息

## 9. 项目结构

```
├── Employee.java           # 员工数据模型
├── EmployeeDataManager.java  # 数据管理和持久化
├── EmployeeForm.java       # 员工信息添加和编辑表单
├── EmployeeList.java       # 员工信息列表和操作
├── EmployeeManagementSystem.java  # 系统核心和启动类
├── employees.json          # 员工数据存储文件（自动生成）
└── README.md               # 项目说明文档
```