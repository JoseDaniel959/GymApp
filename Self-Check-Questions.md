**Application Architecture and Layering**
1. What problems does application architecture help solve?

answer: a layered architecture creates a new layer for the application,so each layer has its own responsabilites (domain,dao,Service)

2. What are the typical responsibilities of the domain, data access, service, and presentation layers?
answer: 
- domain layer is respobile of the creation of objects that the application needs. This layer consist of simple classes and not application logic
- data acces or DAO is the class responsible of instantianting an object which we can use to interact with the database.
- Service layer is responsible of handling the application logic.
- The presentation layer is in charged of showing visually the application to the user, it creates the html,css and js

3. What is separation of concerns, and why is it important?

answer: separation of concerns refers to the structure of an application where it's broken down in differente layers or categories that are responsible of one thing. For example
dao layer is responsible of handling the CRUD operations with the database.

4. What are high cohesion and low coupling?

High cohesion refers to how closely related the responsibilities of a class or module are. A class with high cohesion has a clear and well-defined purpose, and its methods are focused on achieving that purpose.

Low coupling refers to having minimal dependencies between different classes or modules. This means that changes in one component should have as little impact as possible on other components.

Both principles are important because they make applications easier to maintain, test, extend, and modify.


5. How can package structure communicate architectural intent?

it communicates its intent on how is organized the folder structure. So when you look to the project strcuture, you can understand what thre responsabilities of the packages are

6. Why should a client or controller not access a DAO directly?

A client or a Controller should never acces the dao directly because is not their responsability to have an object that interacts with the database. The unique layer that can acces directly to the dao
it's the service layer.

7. Why should a service not directly manipulate database connections or shared storage maps?

Service should not manipulate database connections because they only care about the business logic of the application. If the application had 
code related on handling database conections then it would be a bad implementaion of a layered architecture and separation of concerns

8. In which direction should dependencies flow in a layered application?

Controller depends on a Service dependecy
Service depends on a Dao dependecy.
Dao depends on an api that can acces the database 


9. What problems can circular dependencies indicate?

Circular dependencies indicate that two or more classes or modules depend on each other, creating tight coupling.
This can be a sign of poor separation of concerns or an incorrectly structured architecture.
As a result, the application becomes harder to maintain, test, and modify because changes in one component can affect other components.

10. How can an application remain maintainable as its functionality grows?

An application can remain maintainable while the code its placed properly on each layer.It useful mantain a code format as camelCase.Avoiding creating 
tighl coupled components.

11. What is the difference between execution flow and dependency direction?

12. How would you identify a class that has too many responsibilities?
I would identify that class when it uses many objects from other clasess, if it a long class then it is another factor to allow for.

13. When does introducing another architectural layer improve the design?
when a new layer of abstraction is required, for example a repository layer, some configuration layer, or a frontend layer.

14. When does an additional layer create unnecessary complexity?
Which parts of the GYM application should remain independent of the selected persistence technology?

**Domain Modelling**

What are the principal domain concepts in the GYM application?
What is the difference between a domain entity and a value object?
Which property defines the identity of a trainee, trainer, or training?
What information is shared by trainees and trainers?
Should User be represented through inheritance, composition, or a separate association?
What are the advantages and disadvantages of each approach?
What relationships exist between trainees, trainers, trainings, and training types?
Which domain relationships are one-to-one, one-to-many, or many-to-many?
What business rules must always remain true for a training?
Can a training exist without a trainee or trainer?
Should a training type be an enumeration or a persistent reference entity?
Which domain rules can be enforced inside objects?
Which rules require access to repositories or other services?
What is an anemic domain model?
Is an anemic domain model always inappropriate?
How does the domain model differ from the relational database model?
Why should database design not be copied mechanically into the Java object model?

Architectural Patterns and Component Responsibilities


DAO and Repository
What problem does the Data Access Object pattern solve?
What is the difference between a DAO and a Repository?
What storage details should a DAO hide?
What operations should TraineeDao, TrainerDao, and TrainingDao provide?
Should a DAO contain username-generation or authentication logic?
Should a DAO return null, Optional, or throw an exception when data is absent?
How does a DAO abstraction make persistence implementations replaceable?
What persistence-specific details should not escape the DAO layer?

Service Layer
What is the responsibility of the service layer?
Which GYM business operations belong in services?
Where should transaction boundaries be defined?
Why should services depend on abstractions rather than concrete persistence implementations?
Should a service return persistence entities directly to external clients?
What is the difference between application workflow and data access logic?
How can service methods prevent invalid state changes?

Facade
What problem does the Facade pattern solve?
How is a facade different from a service?
Should a facade contain business logic or primarily coordinate services?
When is a facade useful?
When would a facade become an unnecessary pass-through layer?
How can the GYM facade prevent clients from bypassing application rules?

SOLID Principles and Dependency Design
What does the Single Responsibility Principle mean?
What could be a separate reason for a service class to change?
What does the Open/Closed Principle mean in practice?
How can a new persistence implementation be added without rewriting business services?
What does the Liskov Substitution Principle require from DAO implementations?
What is Interface Segregation?
Is one large generic DAO interface better than several focused interfaces?
What is the Dependency Inversion Principle?
How does Dependency Inversion differ from Dependency Injection?
Why should a service depend on a DAO interface rather than an in-memory or Hibernate implementation?
Should every class have an interface?
When does an interface create a useful boundary?
When is an interface merely unnecessary abstraction?
How can inheritance violate substitutability?
When is composition preferable to inheritance?
Can applying SOLID principles mechanically make a small application more difficult to understand?

Spring Core, IoC, and Dependency Injection
What is Inversion of Control?
What responsibility is inverted when Spring manages application objects?
What is Dependency Injection?
How is Dependency Injection related to IoC?
What is the difference between Dependency Injection and the Service Locator pattern?
What is a Spring bean?
What is the purpose of ApplicationContext?
What is the difference between an ordinary Java object and a Spring-managed bean?
Which GYM application components should be Spring beans?
Should domain entities be singleton Spring beans?
What is constructor injection?
What is setter injection?
What is field injection?
Which injection style is preferable for required dependencies, and why?
When can setter injection be appropriate?
Why does constructor injection improve testability?
How does Spring resolve a dependency by type?
What happens when multiple beans implement the same interface?
What problems do @Qualifier and @Primary solve?
What is a circular dependency, and why can it indicate an architectural problem?
Does using Spring automatically create loose coupling?
How could the same application object graph be created without Spring?

**Spring Bean Configuration and Lifecycle**
1. What is the difference between component scanning and explicit Java configuration?

answer: The difference is that when using Java configuration you are responsible of creating the beans within this configuration class, whereas when using the component scanning
it creates the beans for you, but only for those classes anotated.

2. What is the purpose of @Configuration?
The main purpose of thi annotation its to create a class that manages the configuration of your whole spring applictaion. It may configure your database, it may initialize some beans
it may create a servelet for you application. This is useful because we can create the configuration here instead of creating new classes or new objects in our application

3. What is the purpose of @Bean?
Beans is a method anotation to indicate to spring that this methods must create an object for its container. Beans can be declare on classes that are annotated, but it's mainly used
on the @Configuration class

What is the difference between @Component, @Service, and @Repository?
When should a component be declared with @Bean instead of a stereotype annotation?
What is the default Spring bean scope?
How does a Spring singleton differ from the classic Singleton pattern?
When is a Spring bean instantiated?
What initialization stages does a Spring bean pass through?
What is a lifecycle callback?
What is the purpose of @PostConstruct?
What is a BeanPostProcessor?
When are postProcessBeforeInitialization and postProcessAfterInitialization called?
What kinds of framework functionality use bean post-processing?
Why is a custom BeanPostProcessor usually unnecessary for simple data loading?
What simpler alternatives can initialize application data?
What should happen if startup-data initialization fails?
Should the application continue running with partially initialized data?
How can bean initialization remain separate from business logic?
How can you test that the Spring context is configured correctly?

**External Configuration and Resource Loading**
Why should file paths and database properties not be hard-coded?
What is a property placeholder?
How does Spring load an external property file?
What is the purpose of @PropertySource?
What is the purpose of @Value?
What is Spring’s Resource abstraction?
What is the difference between a classpath resource and a filesystem resource?
When should each resource type be used?
Which component should receive the path to the initialization file?
Which component should parse the initialization file?
Which component should store the parsed entities?
What should happen when a required property is absent?
How should malformed initialization records be handled?
How can startup initialization be made idempotent?
How can external configuration differ between local, test, and production environments?
Which configuration values are sensitive and must not be committed to source control?

In-Memory Persistence
Why is a Java Map suitable for the first version of the application?
What should be used as the map key?
What does a separate namespace for each entity type mean?
Should each entity type have a separate map?
Who should own the storage maps?
Why should services not receive direct access to shared maps?
Should DAOs expose their internal collections?
What can happen if a mutable internal collection is returned to a caller?
What is the difference between HashMap and ConcurrentHashMap?
Is HashMap safe for concurrent access?
How should insertion and update operations be distinguished?
What should happen when an update targets an entity that does not exist?
How should identifiers be generated?
What happens to in-memory data when the application stops?
What consistency guarantees does in-memory storage provide?
What limitations will be solved by introducing a relational database?
How can the storage implementation be replaced without modifying service logic?

