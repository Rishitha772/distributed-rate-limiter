# Distributed Rate Limiter using Token Bucket and Sliding Window Algorithms

## Overview

This project implements a distributed rate limiting system in Java to control API traffic and prevent request flooding. The system supports multiple rate limiting algorithms including Fixed Window, Token Bucket, and Sliding Window.

---

## Problem Statement

Modern applications receive thousands of requests every second. Without rate limiting, excessive requests from a single user can overload the server and affect other users.

This project simulates how real-world systems such as AWS, payment gateways, and cloud APIs manage traffic.

---

## Features

- Fixed Window Algorithm
- Token Bucket Algorithm
- Sliding Window Algorithm
- Per-user request tracking
- Retry-After calculation
- Request statistics
- Request blocking
- Burst traffic handling

---

## Technologies Used

- Java
- HashMap
- Queue
- LinkedList
- Object-Oriented Programming

---

## Project Structure

```text
RateLimiterProject
│
├── RequestInfo.java
├── FixedWindowLimiter.java
├── TokenBucket.java
├── TokenBucketLimiter.java
├── SlidingWindowLimiter.java
├── Main.java
```

---

## Fixed Window Algorithm

A fixed number of requests are allowed during a fixed time interval.

Example:

```text
Limit: 3 requests / 10 seconds

Request 1 → Allowed
Request 2 → Allowed
Request 3 → Allowed
Request 4 → Blocked
```

---

## Token Bucket Algorithm

Each user has a bucket containing tokens.

- Each request consumes one token.
- Tokens are refilled over time.
- Allows burst traffic.

Example:

```text
Capacity = 5 tokens

Request 1 → Allowed
Request 2 → Allowed
Request 3 → Allowed
Request 4 → Allowed
Request 5 → Allowed

Bucket Empty

Request 6 → Blocked
```

---

## Sliding Window Algorithm

Stores timestamps of requests and removes old requests outside the window.

Example:

```text
Window Size = 5 seconds
Limit = 3 requests

Request 1 → Allowed
Request 2 → Allowed
Request 3 → Allowed
Request 4 → Blocked
```

---

## Retry After Feature

When a request is blocked, the system calculates the retry time.

Example:

```text
Blocked. Retry after 9 seconds.
```

---

## Request Statistics

The system tracks:

- Total Requests
- Allowed Requests
- Blocked Requests

Example:

```text
Total Requests: 5
Allowed Requests: 3
Blocked Requests: 2
```

---

## Time Complexity

| Operation | Complexity |
|----------|------------|
| Fixed Window | O(1) |
| Token Bucket | O(1) |
| Sliding Window | O(n) |

---

## Concepts Demonstrated

- System Design
- API Traffic Management
- Rate Limiting
- HashMap
- Queue
- Data Structures
- Object-Oriented Programming
- Request Throttling
- Performance Optimization

---

## Real World Applications

- AWS APIs
- Payment Gateways
- Login Systems
- Banking Applications
- Cloud Services
- Public APIs

---

## Future Improvements

- Spring Boot REST APIs
- Redis Integration
- Distributed Rate Limiting
- Dashboard Monitoring
- API Gateway Integration

---

## Resume Description

Developed a distributed rate limiting system in Java implementing Fixed Window, Token Bucket, and Sliding Window algorithms to control API traffic, support burst requests, and prevent request flooding.
