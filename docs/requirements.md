# Core API requirements

These requirements describe the intended P0 behavior. Use the stable R01–R10 identifiers in issues, pull requests and tests. Track delivery status in GitHub Issues.

## Professional workspace

### R01 — Identity and profile

Professionals can register, sign in, edit their public profile and share a unique booking link. A professional can manage only their own resources. Anyone can view the same public information a client sees.

### R02 — Service catalog

Professionals can create, list, edit and deactivate their services. Each service has a name, price and duration set by its owner. Two professionals may offer the same service with different durations. Only active services accept new bookings. Deactivation preserves existing appointments.

### R03 — Working hours and exceptions

Professionals can add, change and remove recurring weekly working periods and one-off blocks. A day may contain several non-overlapping periods, allowing a lunch break. A block can cover part of a day or an entire day. Changes affecting bookings follow R09.

## Booking

### R04 — Public availability

For a professional, active service and date, return available start times. A valid appointment must start in the future, fit entirely within one working period and avoid blocks and existing reservations for that professional.

Appointments may touch at their boundaries. No buffer or minimum advance booking notice applies. Public results must omit private calendar entries, client details and reasons for unavailability.

### R05 — Appointment creation

Clients select a service and start time, provide their name and WhatsApp number, and can review the details and policies before submitting. Professionals can also book on a client’s behalf.

Both paths must recheck availability when saving and confirm successful bookings automatically. If two overlapping requests compete for the same professional, at most one may succeed. Different professionals can accept simultaneous appointments.

### R06 — Private appointment access

After a client books, provide an unguessable private link scoped to that appointment. Anyone holding the link can view its details and perform actions permitted by R07. Keep the link out of public listings and logs. A name or phone number alone grants no access.

### R07 — Client change policies

Professionals can independently enable client cancellations and rescheduling and set a separate minimum notice for each. Make both policies available before confirmation and through the private link. Enforce the applicable policy when the client submits a request, even if the link was opened earlier.

These restrictions govern client actions. Professionals retain control over upcoming appointments on their own schedule.

## Managing appointments

### R08 — Calendar, cancellation and rescheduling

Professionals can view today’s and future bookings, inspect details, cancel and reschedule. Cancellation releases the reserved interval and retains a record.

A successful reschedule reserves the new interval and releases the old one together. If the change fails, the original appointment remains intact. These guarantees apply to both actors.

### R09 — Conflicting schedule changes

Before applying a change to working hours or blocked periods, identify affected appointments for the professional. Allow the professional to decide how to proceed. Never silently cancel or move appointments.

### R10 — Manual contact

Validate the format of the WhatsApp number and make it available to the professional responsible for the appointment. The professional contacts the client outside Reservo. P0 verifies neither number ownership nor WhatsApp availability.

## Acceptance examples

| ID | Scenario | Expected result |
| --- | --- | --- |
| R01 | A professional requests another professional’s private appointment by ID | Access is denied and no client information is returned. |
| R02 | A client submits a previously selected service after deactivation | No new appointment is created. |
| R03–R04 | A 60-minute service starts at 11:30 and the morning ends at noon | Exclude that start even if the afternoon is free. |
| R04 | A booking ends at 10:00 | Another may start at 10:00 if the full service fits. |
| R05 | Two otherwise valid requests concurrently seek 09:00–10:00 and 09:30–10:30 on the same free schedule | Exactly one succeeds. The other reports a conflict. |
| R06 | Someone uses the private link for booking A to request booking B | No details of B are disclosed. |
| R07 | Client cancellation is disabled but rescheduling is allowed | Reject cancellation and allow a valid move within the notice policy. |
| R08 | Another client takes the replacement time before a move completes | The original reservation remains in place. |
| R09–R10 | A new block conflicts with two appointments | Show both to the owner with contact details and leave them unchanged pending a decision. |

## Open decisions

Resolve these in the relevant issue before implementing the affected rule. Update this document when a decision is made.

- **R02 and R07** — Which prices, durations and policies survive edits or rescheduling?
- **R04** — What determines the spacing of offered start times? Service duration alone does not settle this. Should there be a maximum booking horizon?
- **R04 and R07** — Which time zone defines the working day? Is a change allowed exactly at the notice cutoff?
- **R06** — How does a client receive a private link for a manually created booking?
- **R08** — Do we need past appointment views, completed and no-show states, or client history in P0?
- **R09** — Can professionals keep affected bookings as exceptions, or must they resolve conflicts before applying a change?
