## DATABASE STRUCTURE

This document outlines the database schema for the LeetCode Buddy application.

### `problems` table

This table caches data for LeetCode problems to speed up lookups and reduce reliance on external API calls. When a user requests a problem, the application first queries this table. If the problem is not found, it is fetched from the external LeetCode API and then stored here for future access.

Besides the essential `title_slug` and `description`, we should store other useful attributes to support features like filtering by difficulty or topic. Some data, like `acceptance_rate`, is volatile and may become stale. The application should include a mechanism to periodically refresh such data.

| Column Name             | Data Type         | Constraints              | Description                                                                 |
| ----------------------- | ----------------- | ------------------------ | --------------------------------------------------------------------------- |
| `id`                    | `UUID`            | `PRIMARY KEY`            | Internal unique identifier for the record.                                  |
| `question_id`           | `INTEGER`         | `UNIQUE`, `NOT NULL`     | The internal ID used by LeetCode.                                           |                |
| `title`                 | `VARCHAR(255)`    | `NOT NULL`               | The title of the problem (e.g., "Two Sum").                                 |
| `title_slug`            | `VARCHAR(255)`    | `UNIQUE`, `NOT NULL`     | The URL slug for the problem (e.g., "two-sum").                             |
| `description`           | `TEXT`            | `NOT NULL`               | The full problem description in Markdown or HTML.                           |
| `difficulty`            | `VARCHAR(10)`     | `NOT NULL`               | Difficulty level: 'Easy', 'Medium', or 'Hard'.                              |
| `topic_tags`            | `JSONB` or `TEXT` |                          | A list of topic tags associated with the problem (e.g., ["Array", "Hash Table"]). |
| `created_at`            | `TIMESTAMP`       | `NOT NULL`               | Timestamp when the record was created in this database.                     |
| `updated_at`            | `TIMESTAMP`       | `NOT NULL`               | Timestamp when the record was last updated.                                 |

### Data Synchronization Strategy

It is crucial to recognize that problem data, while mostly static, can change over time. LeetCode may update a problem's description for clarity, adjust its difficulty, or add new test cases. Fields like `acceptance_rate` are even more volatile.

To ensure our cached data remains reasonably fresh without overwhelming external services, we will implement a batch-oriented background synchronization strategy.

**Synchronization Policy:**

1.  **Scheduled Background Job:** A background job (e.g., a cron job running daily) will be responsible for identifying and refreshing stale problem data. This centralizes the update logic and prevents scattered, on-demand API calls.
2.  **Identifying Stale Records:** The job will query the `problems` table to find all records where the `updated_at` timestamp is older than a configurable "staleness threshold" (e.g., 30 days).
3.  **Batch Processing:** To avoid flooding the LeetCode API with requests, the job will process the list of stale problems in small, manageable batches (e.g., 10-20 problems per batch) with a small delay between each batch.
4.  **Update Timestamp:** Upon successful synchronization of a batch, the `updated_at` timestamp for each updated problem will be set to the current time.

This strategy effectively manages API usage, ensures data is kept reasonably fresh, and scales gracefully as the number of cached problems grows. It replaces the on-demand refresh model with a more controlled and efficient background process.

