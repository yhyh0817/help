# 学生管理系统 README

## 项目概述

本学生管理系统是一个基于Java Swing的图形界面应用程序，用于管理学生信息。系统支持学生信息的添加、修改、删除、查询等基本功能，并将数据存储在JSON文件中，实现了数据的持久化存储。

## 目录结构

```
lcl/
├── src/
│   ├── Student.java          # 学生类，定义学生实体
│   ├── DataManager.java      # 数据管理类，处理数据的读写操作
│   ├── StudentGUI.java       # 图形界面类，实现用户交互界面
│   └── StudentManagementSystem.java # 主类，系统入口
├── students.json             # 学生数据存储文件
└── README.md                 # 项目说明文档
```

## 系统分析

### 需求分析

1. **基本功能需求**
   - 添加新学生信息
   - 修改已有学生信息
   - 删除学生信息
   - 查询学生信息
   - 显示所有学生信息

2. **数据存储需求**
   - 数据持久化存储
   - 数据格式规范

3. **用户界面需求**
   - 直观易用的图形界面
   - 响应式操作反馈
   - 错误处理与提示

### 可行性分析

- **技术可行性**：使用Java Swing实现图形界面，使用文件IO实现数据存储，技术成熟可靠。
- **经济可行性**：无需外部依赖，仅使用Java标准库，开发成本低。
- **操作可行性**：界面设计简洁明了，操作流程符合用户习惯。

## 概要设计

### 系统架构

系统采用分层架构设计：
- **数据层**：Student类，定义学生数据结构
- **数据访问层**：DataManager类，处理数据的读写操作
- **表示层**：StudentGUI类，实现用户界面和交互逻辑
- **控制层**：StudentManagementSystem类，系统入口，协调各组件

### 数据结构设计

- **Student**：包含id、name、age、gender、className五个属性
- **JSON文件**：存储学生数据的数组结构

### 功能模块设计

1. **数据管理模块**：负责学生数据的加载和保存
2. **界面显示模块**：负责学生信息的表格显示
3. **添加学生模块**：负责添加新学生信息
4. **修改学生模块**：负责修改已有学生信息
5. **删除学生模块**：负责删除学生信息
6. **查询学生模块**：负责根据关键词查询学生信息

## 详细设计

### 1. Student类

**文件路径**：`src/Student.java`

**类功能**：定义学生实体，包含学生的基本信息和相关操作方法。

**属性说明**：

| 属性名 | 类型 | 访问修饰符 | 描述 |
|-------|------|-----------|------|
| id | String | private | 学生ID |
| name | String | private | 学生姓名 |
| age | int | private | 学生年龄 |
| gender | String | private | 学生性别 |
| className | String | private | 学生班级 |

**方法说明**：

| 方法名 | 返回类型 | 参数列表 | 描述 |
|-------|---------|---------|------|
| Student() | 无 | 无 | 无参构造方法 |
| Student(String id, String name, int age, String gender, String className) | 无 | id: 学生ID<br>name: 学生姓名<br>age: 学生年龄<br>gender: 学生性别<br>className: 学生班级 | 有参构造方法，初始化学生信息 |
| getId() | String | 无 | 获取学生ID |
| setId(String id) | void | id: 学生ID | 设置学生ID |
| getName() | String | 无 | 获取学生姓名 |
| setName(String name) | void | name: 学生姓名 | 设置学生姓名 |
| getAge() | int | 无 | 获取学生年龄 |
| setAge(int age) | void | age: 学生年龄 | 设置学生年龄 |
| getGender() | String | 无 | 获取学生性别 |
| setGender(String gender) | void | gender: 学生性别 | 设置学生性别 |
| getClassName() | String | 无 | 获取学生班级 |
| setClassName(String className) | void | className: 学生班级 | 设置学生班级 |
| toString() | String | 无 | 重写toString方法，返回学生信息字符串 |

### 2. DataManager类

**文件路径**：`src/DataManager.java`

**类功能**：负责学生数据的加载和保存，实现数据的持久化存储。

**属性说明**：

| 属性名 | 类型 | 访问修饰符 | 描述 |
|-------|------|-----------|------|
| FILE_PATH | String | private static final | 数据存储文件路径，固定为"students.json" |

**方法说明**：

| 方法名 | 返回类型 | 参数列表 | 描述 |
|-------|---------|---------|------|
| loadStudents() | List<Student> | 无 | 从文件加载学生数据 |
| saveStudents(List<Student> students) | void | students: 学生列表 | 保存学生数据到文件 |
| findStudentEnd(String json, int start) | int | json: JSON字符串<br>start: 起始位置 | 查找学生JSON对象的结束位置 |
| parseStudent(String studentJson) | Student | studentJson: 学生JSON字符串 | 解析学生JSON字符串为Student对象 |
| extractField(String json, String fieldName) | String | json: JSON字符串<br>fieldName: 字段名 | 从JSON字符串中提取指定字段的值 |

### 3. StudentGUI类

**文件路径**：`src/StudentGUI.java`

**类功能**：实现用户交互界面，处理用户操作事件。

**属性说明**：

| 属性名 | 类型 | 访问修饰符 | 描述 |
|-------|------|-----------|------|
| students | List<Student> | private | 学生列表 |
| dataManager | DataManager | private | 数据管理器 |
| studentTable | JTable | private | 学生信息表格 |
| tableModel | DefaultTableModel | private | 表格数据模型 |
| searchField | JTextField | private | 搜索输入框 |

**方法说明**：

| 方法名 | 返回类型 | 参数列表 | 描述 |
|-------|---------|---------|------|
| StudentGUI(List<Student> students, DataManager dataManager) | 无 | students: 学生列表<br>dataManager: 数据管理器 | 构造方法，初始化界面 |
| initUI() | void | 无 | 初始化用户界面 |
| loadStudentsToTable() | void | 无 | 加载学生数据到表格 |
| showAddStudentDialog() | void | 无 | 显示添加学生对话框 |
| showEditStudentDialog() | void | 无 | 显示修改学生对话框 |
| deleteStudent() | void | 无 | 删除选中的学生 |
| refreshTable() | void | 无 | 刷新表格数据 |
| searchStudents() | void | 无 | 根据关键词搜索学生 |

### 4. StudentManagementSystem类

**文件路径**：`src/StudentManagementSystem.java`

**类功能**：系统入口类，初始化各组件并启动应用程序。

**方法说明**：

| 方法名 | 返回类型 | 参数列表 | 描述 |
|-------|---------|---------|------|
| main(String[] args) | void | args: 命令行参数 | 主方法，系统入口 |

## 系统功能与实现方法

### 1. 数据存储功能

**实现方法**：使用JSON文件存储学生数据，通过DataManager类的loadStudents()和saveStudents()方法实现数据的读写操作。

**核心代码**：

```java
// 加载学生数据
public List<Student> loadStudents() {
    List<Student> students = new ArrayList<>();
    File file = new File(FILE_PATH);
    if (!file.exists()) {
        return students;
    }

    try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
        StringBuilder json = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            json.append(line);
        }

        // 解析JSON数据
        // ...
    } catch (Exception e) {
        e.printStackTrace();
    }

    return students;
}

// 保存学生数据
public void saveStudents(List<Student> students) {
    try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH))) {
        writer.write("[");
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            writer.write("{");
            writer.write("\"id\":\"" + student.getId() + "\",");
            writer.write("\"name\":\"" + student.getName() + "\",");
            writer.write("\"age\":" + student.getAge() + ",");
            writer.write("\"gender\":\"" + student.getGender() + "\",");
            writer.write("\"className\":\"" + student.getClassName() + "\"");
            writer.write("}");
            if (i < students.size() - 1) {
                writer.write(",");
            }
        }
        writer.write("]");
    } catch (Exception e) {
        e.printStackTrace();
    }
}
```

### 2. 添加学生功能

**实现方法**：通过showAddStudentDialog()方法显示添加学生对话框，用户输入学生信息后，验证数据合法性，然后添加到学生列表并保存到文件。

**核心代码**：

```java
private void showAddStudentDialog() {
    JDialog dialog = new JDialog(this, "添加学生", true);
    // 初始化对话框
    // ...

    saveButton.addActionListener(e -> {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String gender = (String) genderComboBox.getSelectedItem();
            String className = classNameField.getText().trim();

            // 验证数据
            if (id.isEmpty() || name.isEmpty() || className.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 检查ID是否重复
            for (Student student : students) {
                if (student.getId().equals(id)) {
                    JOptionPane.showMessageDialog(dialog, "ID已存在", "错误", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            // 添加学生
            Student newStudent = new Student(id, name, age, gender, className);
            students.add(newStudent);
            dataManager.saveStudents(students);
            loadStudentsToTable();
            dialog.dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "年龄必须是数字", "错误", JOptionPane.ERROR_MESSAGE);
        }
    });

    // ...
}
```

### 3. 修改学生功能

**实现方法**：通过showEditStudentDialog()方法显示修改学生对话框，用户修改学生信息后，验证数据合法性，然后更新学生信息并保存到文件。

**核心代码**：

```java
private void showEditStudentDialog() {
    int selectedRow = studentTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "请选择要修改的学生", "提示", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    // 获取选中的学生
    String id = (String) tableModel.getValueAt(selectedRow, 0);
    final Student studentToEdit;
    Student temp = null;
    for (Student student : students) {
        if (student.getId().equals(id)) {
            temp = student;
            break;
        }
    }
    studentToEdit = temp;

    // 显示修改对话框
    // ...

    saveButton.addActionListener(e -> {
        try {
            String name = nameField.getText().trim();
            int age = Integer.parseInt(ageField.getText().trim());
            String gender = (String) genderComboBox.getSelectedItem();
            String className = classNameField.getText().trim();

            // 验证数据
            if (name.isEmpty() || className.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "请填写所有必填字段", "错误", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // 更新学生信息
            studentToEdit.setName(name);
            studentToEdit.setAge(age);
            studentToEdit.setGender(gender);
            studentToEdit.setClassName(className);

            dataManager.saveStudents(students);
            loadStudentsToTable();
            dialog.dispose();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(dialog, "年龄必须是数字", "错误", JOptionPane.ERROR_MESSAGE);
        }
    });

    // ...
}
```

### 4. 删除学生功能

**实现方法**：通过deleteStudent()方法删除选中的学生，先显示确认对话框，用户确认后删除学生并保存到文件。

**核心代码**：

```java
private void deleteStudent() {
    int selectedRow = studentTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "请选择要删除的学生", "提示", JOptionPane.INFORMATION_MESSAGE);
        return;
    }

    int confirm = JOptionPane.showConfirmDialog(this, "确定要删除这个学生吗？", "确认删除", JOptionPane.YES_NO_OPTION);
    if (confirm != JOptionPane.YES_OPTION) return;

    String id = (String) tableModel.getValueAt(selectedRow, 0);
    students.removeIf(student -> student.getId().equals(id));
    dataManager.saveStudents(students);
    loadStudentsToTable();
}
```

### 5. 查询学生功能

**实现方法**：通过searchStudents()方法根据关键词搜索学生，搜索范围包括学生ID、姓名和班级。

**核心代码**：

```java
private void searchStudents() {
    String keyword = searchField.getText().trim().toLowerCase();
    tableModel.setRowCount(0);
    for (Student student : students) {
        if (student.getId().toLowerCase().contains(keyword) ||
            student.getName().toLowerCase().contains(keyword) ||
            student.getClassName().toLowerCase().contains(keyword)) {
            Object[] row = {
                student.getId(),
                student.getName(),
                student.getAge(),
                student.getGender(),
                student.getClassName()
            };
            tableModel.addRow(row);
        }
    }
}
```

## 系统实验与测试

### 测试环境

- 操作系统：Windows 10
- JDK版本：Java 8或更高版本
- 开发工具：IntelliJ IDEA

### 测试用例

#### 1. 添加学生测试

**测试步骤**：
1. 点击"添加学生"按钮
2. 输入学生信息：ID="001"，姓名="张三"，年龄="18"，性别="男"，班级="计算机1班"
3. 点击"保存"按钮

**预期结果**：
- 学生信息成功添加到表格中
- students.json文件中包含新添加的学生信息

#### 2. 修改学生测试

**测试步骤**：
1. 选择表格中的学生"张三"
2. 点击"修改学生"按钮
3. 修改年龄为"19"
4. 点击"保存"按钮

**预期结果**：
- 表格中该学生的年龄更新为"19"
- students.json文件中该学生的年龄更新为"19"

#### 3. 删除学生测试

**测试步骤**：
1. 选择表格中的学生"张三"
2. 点击"删除学生"按钮
3. 在确认对话框中点击"是"

**预期结果**：
- 表格中该学生信息被删除
- students.json文件中该学生信息被删除

#### 4. 查询学生测试

**测试步骤**：
1. 在搜索框中输入"计算机"
2. 点击"搜索"按钮

**预期结果**：
- 表格中只显示班级包含"计算机"的学生

### 测试结果

| 测试用例 | 测试结果 | 备注 |
|---------|---------|------|
| 添加学生 | 通过 | 成功添加学生信息 |
| 修改学生 | 通过 | 成功修改学生信息 |
| 删除学生 | 通过 | 成功删除学生信息 |
| 查询学生 | 通过 | 成功查询学生信息 |

## 课程设计总结

### 系统特点

1. **功能完整**：实现了学生信息的添加、修改、删除、查询等基本功能。
2. **界面友好**：使用Java Swing实现了直观易用的图形界面。
3. **数据持久化**：使用JSON文件存储数据，实现了数据的持久化存储。
4. **代码结构清晰**：采用分层架构设计，代码结构清晰，易于维护和扩展。
5. **错误处理完善**：对用户输入进行了合法性验证，提供了友好的错误提示。

### 技术亮点

1. **自定义JSON解析**：不依赖第三方库，使用自定义方法解析JSON数据，减少了系统依赖。
2. **响应式设计**：界面操作响应迅速，用户体验良好。
3. **数据验证**：对用户输入进行了全面的验证，确保数据的合法性。
4. **事件处理**：使用事件监听器处理用户操作，代码结构清晰。

### 不足之处

1. **JSON解析效率**：自定义的JSON解析方法效率较低，对于大量数据可能会有性能问题。
2. **数据安全**：没有实现用户认证和授权机制，数据安全性较低。
3. **界面美观度**：使用的是Java Swing默认组件，界面美观度有待提高。
4. **功能扩展性**：系统功能相对简单，扩展性有限。

### 改进方向

1. **使用第三方JSON库**：如Gson或Jackson，提高JSON解析效率。
2. **添加用户认证**：实现用户登录和权限管理功能，提高系统安全性。
3. **优化界面设计**：使用更现代化的UI库，如JavaFX，提高界面美观度。
4. **增加高级功能**：如学生信息导入/导出、统计分析等功能，提高系统实用性。

### 总结

本学生管理系统是一个功能完整、界面友好的Java应用程序，实现了学生信息的基本管理功能。系统采用了分层架构设计，代码结构清晰，易于维护和扩展。通过本次课程设计，我们掌握了Java Swing图形界面编程、文件IO操作、JSON数据处理等技术，提高了我们的软件开发能力。

虽然系统还存在一些不足之处，但基本满足了课程设计的要求，为后续的学习和开发打下了坚实的基础。