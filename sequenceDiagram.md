# Class Diagram

```mermaid
classDiagram
    class User {
        -String id
        +User(String id)
        +getId() String
    }

    class Group {
        -String groupId
        -List~User~ participants
    }

    class Expense {
        -String paidBy
        -String paidTo
        -BigDecimal amount
        +Expense(String paidBy, String paidTo, BigDecimal amount)
        +getPaidBy() String
        +getPaidTo() String
        +getAmount() BigDecimal
    }

    class ExpenseCalculationEngine {
        <<interface>>
        +calculateExpense(BigDecimal amount, List~User~ userList) Map~String, BigDecimal~
    }

    class EqualExpenseDistribution {
        +calculateExpense(BigDecimal amount, List~User~ userList) Map~String, BigDecimal~
    }

    class ExpenseManager {
        -Map~String, List~Expense~~ paidBySheet
        -Map~String, BigDecimal~ debits
        -Map~String, BigDecimal~ credits
        -ExpenseCalculationEngine expenseCalculationEngine
        -UserService userService
        +ExpenseManager(ExpenseCalculationEngine)
        +addExpense(User paidBy, BigDecimal amount, List~User~ userList) boolean
        +showBalances(String id) BigDecimal
        -expenseSplit(BigDecimal amount, List~User~ userList) Map~String, BigDecimal~
    }

    class UserService {
        -Map~String, User~ userMap
        +UserService()
        +createUser(String id) User
        +getUser(String id) User
    }

    class GroupService {
        -Map~String, List~User~~ groupsMap
        +GroupService()
        +createGroup(List~User~ participants) void
        +updateGroup(List~User~ participants, String groupId) void
    }

    EqualExpenseDistribution ..|> ExpenseCalculationEngine : implements
    ExpenseManager --> ExpenseCalculationEngine : uses
    ExpenseManager --> UserService : uses
    ExpenseManager --> Expense : creates
    ExpenseManager --> User : uses
    UserService --> User : manages
    GroupService --> User : manages
    Group --> User : contains