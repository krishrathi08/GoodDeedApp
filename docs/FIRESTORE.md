# Firestore data model

Collections used by the app. Field names follow the Kotlin data classes.

## `users/{uid}` (`UserProfile`)
`uid`, `name`, `email`, `profilePicUrl` (Base64 or URL), `bio`, `joinDate` (ms), `phone`, `city`,
`availability[]`, `skills[]`, `userType` (`USER` or `ORGANIZER`), `participatedEventIds[]`,
`upcomingEventIds[]`, `totalHours`, `eventsAttended`, `ngosHelped`.

## `events/{eventId}` (`Event`)
`id`, `organizerId`, `organizerName`, `organizerLogoUrl`, `title`, `description`, `category`, `location`,
`date` (ms), `time`, `imageUrl`, `durationInHours`, `registeredUserIds[]`.

## `posts/{postId}` (`Post`)
`id`, `user` (`userId`, `userName`, `profilePicUrl`), `caption`, `postImageUrl`, `type` (`USER` or `NGO`),
`timestamp`, `likes`, `taggedEventId` (nullable).

### `posts/{postId}/comments/{commentId}` (`Comment`)
`id`, `user` (same shape as above), `text`, `timestamp`.

## `notifications/{id}` (organizer `Notification`)
`id`, `organizerId`, `message`, `type`, `isRead`, `timestamp`.

See `firestore.rules.example` for a starting rules file.
