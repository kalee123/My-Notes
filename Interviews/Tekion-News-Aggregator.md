# Tekion: Multi-source News Aggregator

*Noted on 2026-11-28*

The take-home problem from my Tekion interview: "Multi-source News Aggregator and Unified News Presentation System".

## Problem statement

Build a system that fetches news from multiple sources, normalizes the data into a unified internal format,
and presents it through a single unified interface. The system should be able to ingest articles from
different source formats, deduplicate overlapping news items, and expose a coherent presentation layer for
consumers.

AI coding and AI-assisted coding are allowed and encouraged. However, you must understand your solution
fully and be able to explain your design, tradeoffs, and implementation decisions during follow-up discussion.

## Functional requirements

### 1. Multi-source ingestion

- The system must support ingesting news articles from multiple sources.
- Assume that each source may return data in a different schema/format.
- You may use mock sources, static files, or real APIs if you prefer.

At minimum, support 3 independent sources.

### 2. Normalization

The system must normalize all incoming articles into a common internal format. The normalized format should
capture at least:

- article id or source reference
- title
- summary or description
- source name
- publication timestamp
- article URL
- category/topic if available

### 3. Deduplication

- The system should identify and handle duplicate or near-duplicate articles coming from different sources.
- Deduplication logic should be implemented and documented clearly.
- The system should preserve source attribution even when articles are merged.

### 4. Unified presentation layer

The system must expose a unified way to consume aggregated news. You may implement this as:

- a console-based presenter,
- an API backend, or
- a minimal UI if you want

The system should support:

- listing aggregated news items
- sorting by recency
- filtering by source
- filtering by category/topic
- viewing the underlying source attributions for a presented story

### 5. Refresh and update behavior

- The system should be able to ingest refreshed source data and update the aggregated view.
- New articles should be added correctly.
- Duplicates should continue to be handled correctly.

### 6. Error handling

The system should handle:

- malformed source data
- source failures
- missing fields
- partial ingestion failures

The system should continue operating reasonably even when one source fails.

## Deliverables

Please submit:

1. Source code
2. README containing:
   - how to run the program
   - assumptions made
   - design overview
   - normalization strategy
   - deduplication strategy
   - limitations, if any
3. Unit tests for core logic
4. *(Cut off in my screenshots. It starts "Sample execution output or demonstration...", and the list that
   follows ends with: deduplication, filtering/sorting, update behavior.)*

## Evaluation focus

We will evaluate:

- correctness of ingestion and normalization
- quality of data modeling
- robustness of deduplication logic
- extensibility for new sources
- presentation/query capability
- handling of partial failures
- test quality
- readability and maintainability of code

## Notes

- External APIs are optional. Mock data is acceptable if it demonstrates the design well.
- The focus is on system design and implementation quality, not UI polish.

## Test instructions

**Submission:** Submit a ZIP file. Max file size is 100MB.
