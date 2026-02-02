# Getting Started

The goal of the task is to create a mini Doodle. You should design and implement a
high-performance simulation of a meeting scheduling platform using Spring Boot and Java
technologies. The service should enable users to manage their time slots, schedule meetings,
and view their custom calendar availability.
In this service, users should be able to define available slots, which can later be converted into
meetings. Each user should have a personal calendar where their time is managed.
Calendar as the term in the task should be present only in the domain in the service.
A slot can be booked as a meeting with a specific title and participants. The system should
support querying free or busy slots, providing an aggregated view for a selected time frame. All
data should be persisted to allow for proper management and querying.

**Functionalities to implement:**

**Time slot management** - allow users to create available time slots with configurable duration in
calendars, delete or modify existing time slots, and mark time slots as busy or free according to
their availability.

**Meeting scheduling** - enable users to convert available slots into meetings, add meeting details
such as title, description, and participants.
Assume the platform may be used by hundreds of users with thousands of slots. Strive to
design your solution according to that.

According to the description of the exercise I need to:

- Register users
- Management slots (create, list (range of time) and delete)
- Covert slots into meetings

**Tasks**

task_1: Create a functionality to create users. I suppose the user can create a Calendar during the registration.

````json
{
  "email": "user_email@server.com",
  "name": "Lewis",
  "lastname": "Florez"
}

````
response 201:
```json
{
    "id": "2d8ad0b8-bf53-41a6-baef-cdec5a2c44a0",
    "email": "user_lewisfr@server.com",
    "name": "Carles lewis",
    "lastName": "Florez"
}
```

response 400:
```json
{
  "detail": "User already exist in the system",
  "instance": "/users",
  "status": 400,
  "title": "Bad Request"
}
```


task_2:  Create a functionality to users create slots.

```http request
POST /users/{userId}/slots
```
Request
```json
{
  "startTime": "2026-02-01T19:00:00.000Z",
  "endTime": "2026-02-01T21:59:00.000Z"
}
```
Response 201:
```json
{
  "id": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
  "startTime": "2026-02-01T21:00:12.079Z",
  "endTime": "2026-02-01T22:00:12.079Z",
  "duration": 60,
  "status": "FREE"
}
```

Response 400
```json
{
  "detail": "Slot is overlapping",
  "instance": "/users/085a7443-279d-461a-b5ce-19499b6e9767/slots",
  "status": 400,
  "title": "Bad Request"
}
```

task_3:  Create a functionality to users delete slots.

```http request
DELETE /users/{userId}/slots/{slotId}
```

task_4: Convert a slot in a meeting.
    - Check that slot is FREE
    - Mark slot like BUSY
    - Create a meeting
    - Add participants
    - Review delete slot endpoint

task_5: Search participants
    - return participants to add a meeting

task_6 Get a slot with information about meeting
...
..
.


```shell
mvn test-compile org.pitest:pitest-maven:mutationCoverage
```

## Quick Start

The fastest way to run the complete application:

### Start all services (backend, database)
```bash
docker compose up -d
```
### View logs
```bash
docker compose logs -f
```

## Project Structure
The idea for solution was use hexagonal architecture and domain driven design.

## Stack
- Spring boot 4
- Java 21
- Postgres
- JPA
- OpenApi (http://localhost:8080/swagger-ui/index.html)
- Pitest
- Hibernate
- Hexagonal Architecture

-- Pending to add
- Integration test
- Performance test
- Unit test for architecture 


```shell
mini-doodle
.
├── Dockerfile
├── README.md
├── docker-compose.yaml
├── mvnw
├── mvnw.cmd
├── pom.xml
└── src
    ├── main
    │   ├── java
    │   │   └── com
    │   │       └── doodle
    │   │           └── mini
    │   │               ├── MiniDoodleApplication.java
    │   │               ├── application
    │   │               │   ├── package-info.java
    │   │               │   └── services
    │   │               │       ├── MeetingServiceImpl.java
    │   │               │       ├── SlotServiceImpl.java
    │   │               │       └── UserServiceImpl.java
    │   │               ├── domain
    │   │               │   ├── commands
    │   │               │   │   ├── CreateMeetingCommand.java
    │   │               │   │   ├── CreateSlotCommand.java
    │   │               │   │   ├── CreateUserCommand.java
    │   │               │   │   ├── DeleteMeetingCommand.java
    │   │               │   │   └── DeleteSlotCommand.java
    │   │               │   ├── entities
    │   │               │   │   ├── Calendar.java
    │   │               │   │   ├── Meeting.java
    │   │               │   │   ├── MeetingParticipant.java
    │   │               │   │   ├── Slot.java
    │   │               │   │   └── User.java
    │   │               │   ├── exceptions
    │   │               │   │   ├── FoundResourceException.java
    │   │               │   │   ├── InvalidDomainObjectException.java
    │   │               │   │   ├── InvalidParticipantMeeting.java
    │   │               │   │   ├── InvalidParticipantMeetingException.java
    │   │               │   │   ├── InvalidSlotException.java
    │   │               │   │   └── NotFoundResourceException.java
    │   │               │   ├── package-info.java
    │   │               │   ├── port
    │   │               │   │   ├── in
    │   │               │   │   │   ├── MeetingService.java
    │   │               │   │   │   ├── SlotService.java
    │   │               │   │   │   └── UserService.java
    │   │               │   │   ├── out
    │   │               │   │   │   ├── CalendarRepository.java
    │   │               │   │   │   ├── MeetingRepository.java
    │   │               │   │   │   ├── SlotRepository.java
    │   │               │   │   │   └── UserRepository.java
    │   │               │   │   └── package-info.java
    │   │               │   └── vo
    │   │               │       ├── ID.java
    │   │               │       ├── SlotRange.java
    │   │               │       └── SlotStatus.java
    │   │               └── infrastructure
    │   │                   ├── config
    │   │                   │   └── OpenApiConfig.java
    │   │                   ├── in
    │   │                   │   ├── dto
    │   │                   │   │   ├── package-info.java
    │   │                   │   │   ├── request
    │   │                   │   │   └── response
    │   │                   │   ├── handler
    │   │                   │   │   └── GlobalHandlerException.java
    │   │                   │   ├── mappers
    │   │                   │   │   ├── MeetingMapper.java
    │   │                   │   │   ├── SlotMapper.java
    │   │                   │   │   └── UserMapper.java
    │   │                   │   └── resources
    │   │                   │       ├── MeetingApi.java
    │   │                   │       ├── MeetingResource.java
    │   │                   │       ├── SlotApi.java
    │   │                   │       ├── SlotResource.java
    │   │                   │       ├── UserApi.java
    │   │                   │       └── UserResource.java
    │   │                   ├── out
    │   │                   │   ├── adapters
    │   │                   │   │   ├── CalendarAdapter.java
    │   │                   │   │   ├── MeetingAdapter.java
    │   │                   │   │   ├── SlotAdapter.java
    │   │                   │   │   └── UserAdapter.java
    │   │                   │   ├── mappers
    │   │                   │   │   ├── CalendarMapperPersistence.java
    │   │                   │   │   ├── MeetingMapperPersistence.java
    │   │                   │   │   ├── ParticipantMapperPersistence.java
    │   │                   │   │   ├── SlotMapperPersistence.java
    │   │                   │   │   └── UserMapperPersistence.java
    │   │                   │   ├── package-info.java
    │   │                   │   └── persistence
    │   │                   │       ├── entities
    │   │                   │       ├── package-info.java
    │   │                   │       └── repositories
    │   │                   └── package-info.java
    │   └── resources
    │       ├── application-prod.yaml
    │       ├── application.yaml
    │       └── db
    │           └── changelog
    │               ├── changelog-master.yaml
    │               └── release-1
    │                   ├── release-1.yaml
    │                   └── scripts
    │                       ├── create_calendars-table.sql
    │                       ├── create_meeting_participants-table.sql
    │                       ├── create_meetings-table.sql
    │                       ├── create_slots-table.sql
    │                       └── create_users-table.sql
    └── test
        └── java
            └── com
                └── doodle
                    └── mini
                        ├── MiniDoodleApplicationTests.java
                        ├── application
                        │   └── services
                        │       ├── MeetingServiceImplTest.java
                        │       ├── SlotServiceImplTest.java
                        │       └── UserServiceImplTest.java
                        └── infrastructure
                            └── in
                                └── resources
                                    ├── AbstractWebMvcTest.java
                                    ├── MeetingResourceTest.java
                                    ├── SlotResourceTest.java
                                    └── UserResourceTest.java

```
## Test

### Jacoco

![jacoco.png](docs/jacoco.png)

### Pitest
![pitest.png](docs/pitest.png)