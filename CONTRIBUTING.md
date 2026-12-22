# Contributing to Reservo

Use English for code identifiers, documentation, issues, commits and pull requests. Keep each change focused enough to review in one sitting.

## Define the work

Check existing GitHub Issues before opening a new one. For a feature, describe the expected behavior, scope and acceptance criteria. For a bug, include reproduction steps and the expected and actual results. Use fictional client data in examples.

Reference relevant [requirement IDs](docs/requirements.md), such as R05 for booking. Apply a label for the type of work and assign a milestone when the change belongs to a planned release.

## Name the branch

Start from the updated default branch. Choose the prefix that describes the main purpose of the change. Use lowercase words separated by hyphens.

| Prefix | Purpose | Example |
| --- | --- | --- |
| `feat/` | New functionality | `feat/service-creation` |
| `fix/` | Bug fixes | `fix/appointment-overlap` |
| `docs/` | Documentation | `docs/initial-documentation` |
| `refactor/` | Code restructuring | `refactor/availability-calculation` |
| `test/` | Tests | `test/booking-concurrency` |
| `chore/` | Maintenance and configuration | `chore/backend-setup` |

Include tests alongside the behavior they cover. Use a separate `test/` branch when the main goal is to improve test coverage.

## Write commits

Keep related changes together. Use a short imperative summary in the form `type: description`. Use the same types as the branch table, without the slash. An optional scope identifies the affected feature.

- `docs: describe the booking workflow`
- `feat(services): allow professionals to register a service`
- `fix(appointments): reject overlapping reservations`

## Verify the change

- Check the diff for unrelated edits, secrets, client data and private booking links.
- For behavior changes, test the expected result and relevant failure cases. Include a regression test for a bug fix where practical.
- For documentation changes, preview the Markdown and check relative links.
- Update affected documentation in the same pull request. Record significant architectural decisions and trade-offs in `docs/decisions/` when useful.

## Open a pull request

Push the branch and open a pull request against the default branch. Use the [pull request template](.github/pull_request_template.md). Explain the reason for the change, summarize the result and report what you verified. Mention checks you could not run.

Use `Closes #12` when merging the change should resolve issue 12. Use `Refs #12` for partial progress. Omit the issue reference when none applies.

Review the diff against the acceptance criteria, address feedback and check any configured automation before merging. Delete the merged branch when it is no longer needed.
