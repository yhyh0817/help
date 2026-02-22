# 网吧管理系统

## 项目概述

本项目是一个基于Java Swing的网吧管理系统，旨在实现网吧日常运营的核心功能，包括客户管理、电脑管理、上网记录管理和计费管理。系统采用分层架构设计，使用JSON文件作为数据存储媒介，实现了完整的CRUD操作和业务逻辑处理。

### 主要功能

1. **客户管理**：添加、修改、删除客户信息，管理客户账户余额
2. **电脑管理**：添加、修改、删除电脑信息，管理电脑使用状态和小时费率
3. **上网记录管理**：开始上网、结束上网，记录上网时长和费用
4. **计费管理**：查询上网记录，统计收入，按时间段和客户ID筛选记录

## 系统分析

### 需求分析

1. **功能需求**
   - 客户信息管理：存储和管理客户的基本信息和账户余额
   - 电脑设备管理：管理电脑的基本信息、使用状态和计费标准
   - 上网记录管理：记录客户的上网开始和结束时间
   - 计费系统：根据上网时长和电脑费率自动计算费用
   - 数据查询与统计：支持按时间段和客户ID查询记录，统计收入

2. **非功能需求**
   - 系统应具有良好的用户界面，操作简单直观
   - 数据应持久化存储，确保系统重启后数据不丢失
   - 系统应具有基本的错误处理能力，提供友好的错误提示
   - 系统应具有良好的可扩展性，便于后续功能的添加和修改

### 系统架构

本系统采用经典的MVC（Model-View-Controller）分层架构设计：

1. **Model层**：负责数据模型的定义和数据的存取操作
2. **View层**：负责用户界面的设计和用户交互的处理
3. **Controller层**：负责业务逻辑的处理，连接Model层和View层

### 数据存储

系统使用JSON文件作为数据存储媒介，主要包含两个数据文件：

1. **customers.json**：存储客户信息
2. **computers.json**：存储电脑信息

上网记录数据暂时存储在内存中，系统重启后会丢失。

## 概要设计

### 类图设计

```
┌─────────────────┐     ┌─────────────────┐     ┌─────────────────┐
│    Model层      │     │  Controller层   │     │     View层      │
├─────────────────┤     ├─────────────────┤     ├─────────────────┤
│ Customer        │◄────┤ CustomerController │◄───┤ CustomerPanel   │
│ Computer        │◄────┤ ComputerController │◄───┤ ComputerPanel   │
│ Record          │◄────┤ RecordController   │◄───┤ RecordPanel     │
│                 │◄────┤ BillingController  │◄───┤ BillingPanel    │
└─────────────────┘     └─────────────────┘     └─────────────────┘
          ▲                      ▲                      ▲
          │                      │                      │
          └──────────────────────┼──────────────────────┘
                                 │
                         ┌───────┴───────┐
                         │ MainFrame    │
                         └───────────────┘
```

### 模块划分

1. **Model模块**：包含Customer、Computer、Record三个核心数据模型类
2. **Controller模块**：包含CustomerController、ComputerController、RecordController、BillingController四个控制器类
3. **View模块**：包含MainFrame、CustomerPanel、ComputerPanel、RecordPanel、BillingPanel五个视图类
4. **Util模块**：包含JsonUtils工具类，用于JSON文件的读写操作

### 核心流程

1. **客户管理流程**：用户在CustomerPanel中输入客户信息，点击相应按钮触发Controller层的方法，Controller层处理业务逻辑并更新Model层的数据，最后将结果返回给View层显示

2. **电脑管理流程**：类似客户管理流程，用户在ComputerPanel中管理电脑信息

3. **上网记录流程**：用户在RecordPanel中输入记录信息，点击"开始上网"按钮，系统检查客户和电脑状态，创建上网记录并更新电脑状态；点击"结束上网"按钮，系统计算上网费用，更新记录状态和客户余额

4. **计费管理流程**：用户在BillingPanel中输入查询条件，点击"查询记录"按钮查询符合条件的上网记录；点击"统计收入"按钮统计指定时间段的收入

## 详细设计

### Model层设计

#### 1. Customer类

**文件路径**：`src/model/Customer.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| id | String | 客户唯一标识符 |
| name | String | 客户姓名 |
| phone | String | 客户联系电话 |
| balance | double | 客户账户余额 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| Customer() | 无 | 无 | 默认构造方法 |
| Customer(String id, String name, String phone, double balance) | id: 客户ID<br>name: 客户姓名<br>phone: 联系电话<br>balance: 账户余额 | 无 | 带参构造方法 |
| getId() | 无 | String | 获取客户ID |
| setId(String id) | id: 客户ID | 无 | 设置客户ID |
| getName() | 无 | String | 获取客户姓名 |
| setName(String name) | name: 客户姓名 | 无 | 设置客户姓名 |
| getPhone() | 无 | String | 获取联系电话 |
| setPhone(String phone) | phone: 联系电话 | 无 | 设置联系电话 |
| getBalance() | 无 | double | 获取账户余额 |
| setBalance(double balance) | balance: 账户余额 | 无 | 设置账户余额 |
| toString() | 无 | String | 重写toString方法，返回客户信息字符串 |

#### 2. Computer类

**文件路径**：`src/model/Computer.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| id | String | 电脑唯一标识符 |
| name | String | 电脑名称 |
| status | boolean | 电脑状态（true: 可用, false: 占用） |
| hourlyRate | double | 电脑小时费率 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| Computer() | 无 | 无 | 默认构造方法 |
| Computer(String id, String name, boolean status, double hourlyRate) | id: 电脑ID<br>name: 电脑名称<br>status: 电脑状态<br>hourlyRate: 小时费率 | 无 | 带参构造方法 |
| getId() | 无 | String | 获取电脑ID |
| setId(String id) | id: 电脑ID | 无 | 设置电脑ID |
| getName() | 无 | String | 获取电脑名称 |
| setName(String name) | name: 电脑名称 | 无 | 设置电脑名称 |
| isStatus() | 无 | boolean | 获取电脑状态 |
| setStatus(boolean status) | status: 电脑状态 | 无 | 设置电脑状态 |
| getHourlyRate() | 无 | double | 获取小时费率 |
| setHourlyRate(double hourlyRate) | hourlyRate: 小时费率 | 无 | 设置小时费率 |
| toString() | 无 | String | 重写toString方法，返回电脑信息字符串 |

#### 3. Record类

**文件路径**：`src/model/Record.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| id | String | 记录唯一标识符 |
| customerId | String | 客户ID |
| computerId | String | 电脑ID |
| startTime | Date | 开始上网时间 |
| endTime | Date | 结束上网时间 |
| cost | double | 上网费用 |
| completed | boolean | 记录是否完成 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| Record() | 无 | 无 | 默认构造方法 |
| Record(String id, String customerId, String computerId, Date startTime, Date endTime, double cost, boolean completed) | id: 记录ID<br>customerId: 客户ID<br>computerId: 电脑ID<br>startTime: 开始时间<br>endTime: 结束时间<br>cost: 费用<br>completed: 是否完成 | 无 | 带参构造方法 |
| getId() | 无 | String | 获取记录ID |
| setId(String id) | id: 记录ID | 无 | 设置记录ID |
| getCustomerId() | 无 | String | 获取客户ID |
| setCustomerId(String customerId) | customerId: 客户ID | 无 | 设置客户ID |
| getComputerId() | 无 | String | 获取电脑ID |
| setComputerId(String computerId) | computerId: 电脑ID | 无 | 设置电脑ID |
| getStartTime() | 无 | Date | 获取开始时间 |
| setStartTime(Date startTime) | startTime: 开始时间 | 无 | 设置开始时间 |
| getEndTime() | 无 | Date | 获取结束时间 |
| setEndTime(Date endTime) | endTime: 结束时间 | 无 | 设置结束时间 |
| getCost() | 无 | double | 获取费用 |
| setCost(double cost) | cost: 费用 | 无 | 设置费用 |
| isCompleted() | 无 | boolean | 获取记录是否完成 |
| setCompleted(boolean completed) | completed: 是否完成 | 无 | 设置记录是否完成 |
| toString() | 无 | String | 重写toString方法，返回记录信息字符串 |

### Controller层设计

#### 1. CustomerController类

**文件路径**：`src/controller/CustomerController.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| FILE_PATH | String | 客户数据文件路径 |
| customers | List<Customer> | 客户列表 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| CustomerController() | 无 | 无 | 构造方法，初始化客户数据 |
| loadCustomers() | 无 | 无 | 从JSON文件加载客户数据 |
| saveCustomers() | 无 | 无 | 保存客户数据到JSON文件 |
| addCustomer(Customer customer) | customer: 客户对象 | boolean | 添加客户，返回是否成功 |
| updateCustomer(Customer customer) | customer: 客户对象 | boolean | 修改客户，返回是否成功 |
| deleteCustomer(String id) | id: 客户ID | boolean | 删除客户，返回是否成功 |
| getCustomer(String id) | id: 客户ID | Customer | 查询客户，返回客户对象 |
| getAllCustomers() | 无 | List<Customer> | 获取所有客户列表 |
| updateBalance(String id, double amount) | id: 客户ID<br>amount: 余额变动金额 | boolean | 更新客户余额，返回是否成功 |

#### 2. ComputerController类

**文件路径**：`src/controller/ComputerController.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| FILE_PATH | String | 电脑数据文件路径 |
| computers | List<Computer> | 电脑列表 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| ComputerController() | 无 | 无 | 构造方法，初始化电脑数据 |
| loadComputers() | 无 | 无 | 从JSON文件加载电脑数据 |
| saveComputers() | 无 | 无 | 保存电脑数据到JSON文件 |
| addComputer(Computer computer) | computer: 电脑对象 | boolean | 添加电脑，返回是否成功 |
| updateComputer(Computer computer) | computer: 电脑对象 | boolean | 修改电脑，返回是否成功 |
| deleteComputer(String id) | id: 电脑ID | boolean | 删除电脑，返回是否成功 |
| getComputer(String id) | id: 电脑ID | Computer | 查询电脑，返回电脑对象 |
| getAllComputers() | 无 | List<Computer> | 获取所有电脑列表 |
| updateStatus(String id, boolean status) | id: 电脑ID<br>status: 电脑状态 | boolean | 更新电脑状态，返回是否成功 |

#### 3. RecordController类

**文件路径**：`src/controller/RecordController.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| records | List<Record> | 上网记录列表 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| RecordController() | 无 | 无 | 构造方法，初始化记录数据 |
| startInternet(String id, String customerId, String computerId) | id: 记录ID<br>customerId: 客户ID<br>computerId: 电脑ID | boolean | 开始上网，创建上网记录 |
| endInternet(String id) | id: 记录ID | Record | 结束上网，返回记录对象 |
| getRecord(String id) | id: 记录ID | Record | 查询记录，返回记录对象 |
| getAllRecords() | 无 | List<Record> | 获取所有记录列表 |

#### 4. BillingController类

**文件路径**：`src/controller/BillingController.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| recordController | RecordController | 记录控制器 |
| customerController | CustomerController | 客户控制器 |
| computerController | ComputerController | 电脑控制器 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| BillingController() | 无 | 无 | 构造方法，初始化控制器 |
| calculateCost(Record record, Computer computer) | record: 记录对象<br>computer: 电脑对象 | double | 计算上网费用 |
| endInternetAndCalculateCost(String recordId, String computerId) | recordId: 记录ID<br>computerId: 电脑ID | boolean | 结束上网并计算费用 |
| getRevenueByDateRange(Date startDate, Date endDate) | startDate: 开始日期<br>endDate: 结束日期 | double | 统计指定时间段的收入 |

### View层设计

#### 1. MainFrame类

**文件路径**：`src/view/MainFrame.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| tabbedPane | JTabbedPane | 选项卡面板，用于切换不同功能模块 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| MainFrame() | 无 | 无 | 构造方法，初始化主界面 |

#### 2. CustomerPanel类

**文件路径**：`src/view/CustomerPanel.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| idField | JTextField | 客户ID输入框 |
| nameField | JTextField | 客户姓名输入框 |
| phoneField | JTextField | 联系电话输入框 |
| balanceField | JTextField | 账户余额输入框 |
| addBtn | JButton | 添加按钮 |
| updateBtn | JButton | 修改按钮 |
| deleteBtn | JButton | 删除按钮 |
| refreshBtn | JButton | 刷新按钮 |
| table | JTable | 客户信息表格 |
| model | DefaultTableModel | 表格数据模型 |
| customerController | CustomerController | 客户控制器 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| CustomerPanel() | 无 | 无 | 构造方法，初始化客户管理界面 |
| addCustomer() | 无 | 无 | 添加客户 |
| updateCustomer() | 无 | 无 | 修改客户 |
| deleteCustomer() | 无 | 无 | 删除客户 |
| refreshTable() | 无 | 无 | 刷新表格数据 |
| clearFields() | 无 | 无 | 清空输入框 |

#### 3. ComputerPanel类

**文件路径**：`src/view/ComputerPanel.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| idField | JTextField | 电脑ID输入框 |
| nameField | JTextField | 电脑名称输入框 |
| hourlyRateField | JTextField | 小时费率输入框 |
| statusCheckBox | JCheckBox | 电脑状态复选框 |
| addBtn | JButton | 添加按钮 |
| updateBtn | JButton | 修改按钮 |
| deleteBtn | JButton | 删除按钮 |
| refreshBtn | JButton | 刷新按钮 |
| table | JTable | 电脑信息表格 |
| model | DefaultTableModel | 表格数据模型 |
| computerController | ComputerController | 电脑控制器 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| ComputerPanel() | 无 | 无 | 构造方法，初始化电脑管理界面 |
| addComputer() | 无 | 无 | 添加电脑 |
| updateComputer() | 无 | 无 | 修改电脑 |
| deleteComputer() | 无 | 无 | 删除电脑 |
| refreshTable() | 无 | 无 | 刷新表格数据 |
| clearFields() | 无 | 无 | 清空输入框 |

#### 4. RecordPanel类

**文件路径**：`src/view/RecordPanel.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| idField | JTextField | 记录ID输入框 |
| customerIdField | JTextField | 客户ID输入框 |
| computerIdField | JTextField | 电脑ID输入框 |
| startBtn | JButton | 开始上网按钮 |
| endBtn | JButton | 结束上网按钮 |
| refreshBtn | JButton | 刷新按钮 |
| table | JTable | 上网记录表格 |
| model | DefaultTableModel | 表格数据模型 |
| recordController | RecordController | 记录控制器 |
| customerController | CustomerController | 客户控制器 |
| computerController | ComputerController | 电脑控制器 |
| billingController | BillingController | 计费控制器 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| RecordPanel() | 无 | 无 | 构造方法，初始化上网记录管理界面 |
| startInternet() | 无 | 无 | 开始上网 |
| endInternet() | 无 | 无 | 结束上网 |
| refreshTable() | 无 | 无 | 刷新表格数据 |
| clearFields() | 无 | 无 | 清空输入框 |

#### 5. BillingPanel类

**文件路径**：`src/view/BillingPanel.java`

**类结构**：

| 变量名 | 类型 | 作用 |
|--------|------|------|
| customerIdField | JTextField | 客户ID输入框 |
| startDateField | JTextField | 开始日期输入框 |
| endDateField | JTextField | 结束日期输入框 |
| queryBtn | JButton | 查询按钮 |
| statisticsBtn | JButton | 统计按钮 |
| refreshBtn | JButton | 刷新按钮 |
| table | JTable | 计费记录表格 |
| model | DefaultTableModel | 表格数据模型 |
| totalRevenueLabel | JLabel | 总收入标签 |
| recordController | RecordController | 记录控制器 |
| billingController | BillingController | 计费控制器 |

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| BillingPanel() | 无 | 无 | 构造方法，初始化计费管理界面 |
| queryRecords() | 无 | 无 | 查询记录 |
| statisticsRevenue() | 无 | 无 | 统计收入 |
| refreshTable() | 无 | 无 | 刷新表格数据 |

### Util层设计

#### JsonUtils类

**文件路径**：`src/util/JsonUtils.java`

**方法**：

| 方法名 | 参数 | 返回值 | 作用 |
|--------|------|--------|------|
| readJsonFromFile(String filePath) | filePath: 文件路径 | String | 从JSON文件读取数据 |
| writeJsonToFile(String json, String filePath) | json: JSON字符串<br>filePath: 文件路径 | void | 写入JSON数据到文件 |
| toJsonList(List<?> list) | list: 对象列表 | String | 将对象列表转换为JSON字符串 |
| fromJsonList(String json, Class<T> clazz) | json: JSON字符串<br>clazz: 类对象 | List<T> | 将JSON字符串转换为对象列表 |

## 系统实验与测试

### 测试环境

- **操作系统**：Windows 10
- **Java版本**：Java 8或更高版本
- **开发工具**：IntelliJ IDEA 2021.3

### 功能测试

#### 1. 客户管理测试

| 测试用例 | 测试步骤 | 预期结果 | 实际结果 |
|---------|---------|---------|--------|
| 添加客户 | 1. 输入客户ID、姓名、电话、余额<br>2. 点击"添加"按钮 | 客户添加成功，表格显示新客户信息 | 成功 |
| 修改客户 | 1. 输入已存在的客户ID<br>2. 修改其他信息<br>3. 点击"修改"按钮 | 客户信息修改成功，表格显示修改后的信息 | 成功 |
| 删除客户 | 1. 输入已存在的客户ID<br>2. 点击"删除"按钮 | 客户删除成功，表格不再显示该客户信息 | 成功 |
| 刷新表格 | 1. 执行添加/修改/删除操作<br>2. 点击"刷新"按钮 | 表格数据更新，显示最新的客户信息 | 成功 |

#### 2. 电脑管理测试

| 测试用例 | 测试步骤 | 预期结果 | 实际结果 |
|---------|---------|---------|--------|
| 添加电脑 | 1. 输入电脑ID、名称、状态、小时费率<br>2. 点击"添加"按钮 | 电脑添加成功，表格显示新电脑信息 | 成功 |
| 修改电脑 | 1. 输入已存在的电脑ID<br>2. 修改其他信息<br>3. 点击"修改"按钮 | 电脑信息修改成功，表格显示修改后的信息 | 成功 |
| 删除电脑 | 1. 输入已存在的电脑ID<br>2. 点击"删除"按钮 | 电脑删除成功，表格不再显示该电脑信息 | 成功 |
| 刷新表格 | 1. 执行添加/修改/删除操作<br>2. 点击"刷新"按钮 | 表格数据更新，显示最新的电脑信息 | 成功 |

#### 3. 上网记录管理测试

| 测试用例 | 测试步骤 | 预期结果 | 实际结果 |
|---------|---------|---------|--------|
| 开始上网 | 1. 输入记录ID、客户ID、电脑ID<br>2. 点击"开始上网"按钮 | 开始上网成功，表格显示新上网记录，电脑状态变为"占用" | 成功 |
| 结束上网 | 1. 输入已存在的记录ID和电脑ID<br>2. 点击"结束上网"按钮 | 结束上网成功，记录状态变为"已完成"，显示费用，电脑状态变为"可用" | 成功 |
| 刷新表格 | 1. 执行开始/结束上网操作<br>2. 点击"刷新"按钮 | 表格数据更新，显示最新的上网记录 | 成功 |

#### 4. 计费管理测试

| 测试用例 | 测试步骤 | 预期结果 | 实际结果 |
|---------|---------|---------|--------|
| 查询记录 | 1. 输入开始日期、结束日期<br>2. 可选输入客户ID<br>3. 点击"查询记录"按钮 | 表格显示符合条件的上网记录 | 成功 |
| 统计收入 | 1. 输入开始日期、结束日期<br>2. 点击"统计收入"按钮 | 显示指定时间段的总收入 | 成功 |
| 刷新表格 | 1. 执行查询/统计操作<br>2. 点击"刷新"按钮 | 表格数据更新，显示所有已完成的上网记录 | 成功 |

### 异常测试

| 测试用例 | 测试步骤 | 预期结果 | 实际结果 |
|---------|---------|---------|--------|
| 添加重复客户 | 1. 输入已存在的客户ID<br>2. 点击"添加"按钮 | 提示"添加失败，客户ID已存在" | 成功 |
| 修改不存在客户 | 1. 输入不存在的客户ID<br>2. 点击"修改"按钮 | 提示"修改失败，客户不存在" | 成功 |
| 删除不存在客户 | 1. 输入不存在的客户ID<br>2. 点击"删除"按钮 | 提示"删除失败，客户不存在" | 成功 |
| 余额输入非数字 | 1. 在余额输入框输入非数字字符<br>2. 点击"添加"或"修改"按钮 | 提示"请输入有效的数字" | 成功 |
| 开始上网时客户不存在 | 1. 输入不存在的客户ID<br>2. 点击"开始上网"按钮 | 提示"客户不存在" | 成功 |
| 开始上网时电脑不存在 | 1. 输入不存在的电脑ID<br>2. 点击"开始上网"按钮 | 提示"电脑不存在" | 成功 |
| 开始上网时电脑不可用 | 1. 输入已被占用的电脑ID<br>2. 点击"开始上网"按钮 | 提示"电脑不可用" | 成功 |
| 结束上网时记录不存在 | 1. 输入不存在的记录ID<br>2. 点击"结束上网"按钮 | 提示"结束上网失败，记录不存在或已完成" | 成功 |
| 日期格式错误 | 1. 输入错误格式的日期<br>2. 点击"查询记录"或"统计收入"按钮 | 提示"请输入有效的日期格式 (yyyy-MM-dd)" | 成功 |

## 课程设计总结

### 项目完成情况

本项目成功实现了网吧管理系统的核心功能，包括客户管理、电脑管理、上网记录管理和计费管理。系统采用分层架构设计，代码结构清晰，功能完整，界面友好，达到了预期的设计目标。

### 技术亮点

1. **分层架构设计**：采用MVC分层架构，职责分明，便于代码维护和扩展
2. **JSON数据存储**：使用JSON文件作为数据存储媒介，实现了数据的持久化存储
3. **完整的业务逻辑**：实现了从开始上网到结束上网的完整业务流程，包括费用计算和状态更新
4. **友好的用户界面**：使用Java Swing构建了直观易用的用户界面，提供了良好的用户体验
5. **健壮的错误处理**：实现了基本的错误处理机制，提供了友好的错误提示

### 存在的问题与改进方向

1. **数据存储方式**：目前上网记录数据存储在内存中，系统重启后会丢失，未来可考虑使用数据库或JSON文件持久化存储
2. **数据验证**：目前的数据验证较为简单，未来可增加更严格的数据验证，如电话号码格式验证、ID格式验证等
3. **用户权限管理**：目前系统没有用户权限管理功能，未来可增加登录功能和权限控制
4. **报表功能**：目前系统的统计功能较为简单，未来可增加更丰富的报表功能，如柱状图、饼图等可视化统计
5. **网络功能**：目前系统是单机版，未来可考虑增加网络功能，支持多终端同时操作

### 课程设计收获

1. **编程能力提升**：通过项目实践，提高了Java编程能力，特别是Swing GUI编程和JSON数据处理能力
2. **架构设计经验**：学习了MVC分层架构设计模式，了解了如何构建一个结构清晰、易于维护的应用程序
3. **问题解决能力**：在项目开发过程中，遇到了各种问题，通过查阅资料和调试，提高了解决问题的能力
4. **团队协作意识**：虽然本项目是个人完成，但通过模拟实际项目的开发流程，培养了团队协作的意识和能力
5. **文档编写能力**：通过编写详细的项目文档，提高了技术文档的编写能力

## 运行说明

### 环境要求

- Java 8或更高版本
- 任意Java IDE（如IntelliJ IDEA、Eclipse等）

### 运行步骤

1. **克隆项目**：将项目代码克隆到本地

2. **导入项目**：在IDE中导入项目

3. **编译项目**：编译项目代码，生成class文件

4. **运行项目**：运行Main类的main方法，启动系统

5. **使用系统**：通过系统界面进行各项操作

### 数据初始化

首次运行系统时，customers.json和computers.json文件可能不存在，系统会自动创建空文件。用户可以通过系统界面添加初始数据。

## 代码结构

```
sh/
├── bin/             # 编译输出目录
├── out/             # 构建输出目录
├── src/             # 源代码目录
│   ├── controller/  # 控制器层
│   ├── model/       # 模型层
│   ├── util/        # 工具类
│   ├── view/        # 视图层
│   └── Main.java    # 主类
├── computers.json   # 电脑数据文件
├── customers.json   # 客户数据文件
└── README.md        # 项目文档
```

## 结语

本项目是一个功能完整、结构清晰的网吧管理系统，实现了网吧日常运营的核心功能。通过本项目的开发，不仅掌握了Java Swing GUI编程和JSON数据处理技术，还学习了MVC分层架构设计模式和软件工程的基本流程。未来，我们可以在此基础上进一步完善系统功能，提高系统性能，使其成为一个更加实用的网吧管理工具。