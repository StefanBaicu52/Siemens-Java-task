# PostureAI

An app that analyzes your posture from photos and short videos, identifies postural deviations, and gives you a personalized exercise plan to fix them.

---

## The Problem

Most people with back, neck, or shoulder pain turn to Google. They find generic advice, try random exercises that don't target their actual issue, and either make no progress or make things worse. A physio could spot the real problem in minutes — but not everyone has easy access to one.

PostureAI bridges that gap. It gives people a structured, personalized starting point based on what's actually wrong with *their* posture, not a generic "stretch more" recommendation.

---

## How It Works

### 1. Guided capture

The user goes through 6 predefined poses — standing from the side, front, and back; seated at a desk; bending forward; arms raised. For each pose the app shows a silhouette overlay so the user knows how to position themselves correctly. They can also upload a short 360° video and the app extracts the right frames automatically.

The predefined angles matter because posture analysis only works if the input is consistent. Random photos from random angles aren't analyzable in any meaningful way.

### 2. AI analysis

The images go to a vision AI model that identifies key anatomical landmarks — ear, shoulder, hip, knee, ankle — and measures deviations from normal alignment. It detects things like forward head posture, rounded shoulders, hyperlordosis, anterior pelvic tilt, and scapular asymmetry.

The output is a structured diagnosis: which regions are affected, how severe the deviation is, and what the likely underlying pattern is (for example, "upper crossed syndrome" — tight chest and neck, weak deep neck flexors and lower traps).

### 3. Visual report

The user's photos come back annotated — a vertical plumb line, angle measurements at key joints, color coding from green (within normal range) to red (significant deviation), and a side-by-side with an ideal reference silhouette. The report is also exportable as a PDF, which is useful if the person eventually sees a physiotherapist and wants to show them a baseline.

### 4. Personalized exercise plan

Based on the diagnosis, the app generates a three-tier plan:

- **Release** — stretches and mobility work for whatever is tight and pulling the body out of alignment
- **Strengthen** — targeted exercises for the muscles that are weak and not providing support
- **Reinforce** — movement patterns that train the body to maintain the corrected posture during daily activity

Every exercise comes with illustrated instructions and a short explanation of why it's in the plan — not just what to do, but what problem it's addressing. The plan is organized into a weekly schedule of 4 sessions, roughly 20–30 minutes each.

### 5. Progress tracking

Every 4 weeks the app prompts a re-scan. It tracks a Posture Score per region over time so the user can see whether the exercises are actually working, and updates the plan based on the new results.

---

## Why This Is Useful

- People get actionable, specific guidance instead of generic internet advice
- The exercise plan targets the actual root cause, not just the symptoms
- Progress is measurable — users can see improvement or know when to escalate to a professional
- The PDF report makes it easy to hand off to a physio if needed, with a documented baseline

---

## Limitations

PostureAI is a screening tool, not a clinical device. It works well for common postural patterns in otherwise healthy adults. It's not appropriate for acute or radiating pain, post-injury recovery, or anything that needs imaging. Every report includes a clear note about when to see a professional instead.
