# Changelog

Every release of the Media Literacy Engine is listed here, newest first. The build takes its version number from the newest numbered heading below, so a packaged copy of the engine always matches an entry in this file.

## How version numbers work

A version has three numbers, `MAJOR.MINOR.PATCH`, and each release raises exactly one of them.

- **MAJOR** (1.0.0 to 2.0.0): an app built on the engine may need to change its code. A technique is added, removed or renamed (apps often handle each technique by name), or a public class or function is removed or changes its shape. Until the engine is public, a new technique is a MINOR release instead, with the change spelled out in its **For apps** note; once it is public, it is a MAJOR one.
- **MINOR** (1.0.0 to 1.1.0): what the engine flags changes, but an app needs no code change. A new rule pack, a new codebook version, new or retired rules, or reworded explanations and reader questions.
- **PATCH** (1.0.0 to 1.0.1): a fix that changes no verdict. A crash, a feed the parser could not read, a typo in documentation.

Every entry names the **rule pack** and **codebook** it ships, and has a **For apps** note saying what an app has to do when it upgrades. Each release is also tagged in git as `vX.Y.Z`.

Work that is finished but not yet released sits under **Unreleased** at the top. Apps should only ever use a numbered release.

## Unreleased

Nothing yet.

## 1.6.0 (2026-12-09)

Rule pack 45, codebook 16. Fewer wrong flags and four new patterns, from the December 2026 flag review (31/33 clear, 31/33 helps, 7/50 obvious misses) and a Know News export. The engine also builds for iOS.

- **Fewer wrong flags:** a negated explanation ("can't explain why"), a reason the headline gives right after a dash, a past "what if" ("could have been very different"), abbreviations inside a question ("Could A.I. Help…?"), a literal "won't have to", an example after "like this", a closing quote before "revealed", "realized how limited X was", "N ways X is…", urgency inside a named official's quote, "death sparks outrage", an editorial "Should we…?" debate, "devs detail how and why", and hyphenated words in the early-science check ("Bacteria-Killing Viruses"). "What happens next" is now a gentle flag instead of a strong one.
- **New patterns:** "one of its cruelest practices" and similar, a closing "and causing problems", "emergency is here" and "break glass now", and a job-loss scare aimed at the reader inside a question.
- **Kept as they were:** "could have been exposed" is still a guess, "reveals how and why" still holds back the answer, and an advice column's label ("Ask Amy:") still leaves a reader's dilemma flagged. Plain open questions ("Can Nigeria's opposition unite…?") and a guess credited to a named source ("…, Musk says") stay unflagged, however reliable the source.
- **Kotlin Multiplatform:** `model` and `flagging` now build for the JVM, iOS devices (`iosArm64`) and the iOS simulator (`iosSimulatorArm64`). The rule pack is compiled into the library instead of read as a JVM resource. CI builds the iOS targets and runs a set of portable tests on the iOS simulator. `feeds` stays JVM-only.

**For apps.** No code change: no technique is added or renamed, and no public class or function changed. Gradle builds keep the same coordinates (`com.medialiteracy:model`, `com.medialiteracy:flagging`) and pick the platform through Gradle module metadata, so copy the platform folders from `build/engine-release/` along with the root ones: `model`, `model-jvm`, `model-iosarm64` and `model-iossimulatorarm64`, the same four for `flagging`, and `feeds` as before. A build that reads plain Maven POMs without Gradle metadata must depend on `model-jvm` and `flagging-jvm`. Some headlines that were flagged before are no longer flagged, and a few new ones are.

## 1.5.2 (2026-12-02)

Rule pack 44, codebook 16. Both unchanged, and no verdict changes. Notes in the edge cases and the labeled datasets use American spelling and neutral wording throughout, and a few comments and reference notes are reworded.

**For apps.** Nothing to handle. Every headline gets the same verdict as in 1.5.1.

## 1.5.1 (2026-12-02)

Rule pack 44, codebook 16. Both unchanged, and no verdict changes. Wording in code comments, test notes and dataset notes is tidied, and a row a person labeled now names its labeler `reviewer`. The spot-check answers are renamed to `docs/benchmark/spot-check-2026-10/reviewer-labels.json`. `node tools/check.mjs` now fails when a doc states the wrong version, rule pack or codebook, and a new test checks that the README examples print exactly what the engine prints. The README screenshots show the current Know News screens, and the README no longer has a "Use it in your app" section; the library is unchanged.

**For apps.** Nothing to handle. Every headline gets the same verdict as in 1.5.0.

## 1.5.0 (2026-11-30)

Rule pack 44, codebook 16. A guess nobody owns that carries an early-science claim is now shown as early science alone, as codebook 16 already said: "Scientists discover miracle cure that could end ageing" names Early science and no longer Speculation beside it. The level does not change, because early science alone is already strong. The documentation is brought up to this release: the README examples match what the engine prints, the techniques table and the taxonomy describe a guess nobody owns, position 22 records the reasoning, the roadmap and benchmark figures are current, and the methodology lists every dataset the benchmark uses.

**For apps.** Nothing to handle in code. Fewer headlines show Speculation next to Early science.

## 1.4.0 (2026-11-30)

Rule pack 43, codebook 16. A guess nobody owns is now flagged, fewer wrong flags, and a few more teases caught, all from the same Know News exports.

Rule pack 43 and codebook 16 flag a guess nobody owns. When the outlet's own "could", "may" or "might" carries the news and the headline names nobody as the one guessing, the headline gets a gentle Speculation flag with the question "Whose guess is this, and what is it based on?": "California suit against OpenAI could be a roadmap for other states", "What the blue wave could mean for California's economy". The hedge itself is honest wording. What the headline holds back is whose guess it is. Since codebook 10 a lone "could" had been fair. Two Know News exports marked 13 such headlines as misses, and of three versions measured, only this one caught all 13. Left alone: a guess credited to anyone (a speaker, a study, "…, regulator says", "Fears…"), signed opinion, first person, questions, quotations, weather forecasts, a legal next step ("could face charges"), permission and advice, a past "could" ("could only watch"), idioms, the month, names ("Devil May Cry"), and "5 ways states could…".

- Labeled rows with a "could", "may" or "might" were relabeled under codebook 16: two blind passes and an adjudicator, held-out rows unseen by the rule writer. 64 tuning and 13 held-out headlines moved from honest to Speculation.
- Measured on held-out headlines: honest headlines left alone 1,215 of 1,250 (97.2%), up from 97.1%, with one honest headline newly flagged in context-2026; clickbait caught 132 of 299, up from 113.
- The cost is real. Ordinary news hedges are now flagged too: "Sony may cut PS3 prices", "Saturn moon may contain liquid water". On the 2016 research set, which uses its own definition, about 140 headlines labeled honest are now flagged.
- Headlines that already had another technique and now also have this one show two techniques, so they move from gentle to strong.
- The sealed test set `sealed-2026-11-30` was labeled under codebook 15, so on 2026-12-28 it is scored on rule pack 42, the pack it was sealed at, not on this one.

Rule pack 42 catches teases those exports missed: "comes with a catch" (a catch the headline names, such as "a $299 monthly catch", is left alone), a closing "— with an asterisk", "one big flaw" and "one big gripe", "People are pissed about…", "a mind-bending milestone", and "X. What's the reality?". None of these matches a headline labeled honest in the tuning sets.

Rule pack 41 removed wrong flags. A review of two exports from the Know News app found headlines flagged for the wrong reason: an idiom read as anger ("EU takes aim at tech giants", "an oil feud"), a literal word read as alarm ("strike at a military air base", "chilling with your partner", "Horror Box Office"), a band name read as a sneer ("Bone Thugs-N-Harmony"), a named speaker or a poll read as a vague crowd ("30% of polled players", "ambulance drivers say"), and a label or idiom read as a held-back name ("F1 in Qatar: … this track", "can't keep this up"). Rule pack 41 leaves 34 such headlines alone. The pack notes list each change.

- "takes aim at", "strike at" and "strikes at" no longer flag.
- "don't miss" now gives a gentle flag instead of a strong one, and stands down for open enrollment.
- "humiliation" alone no longer flags.

Measured cost: on the held-out headlines of the harvested set, one more honest headline is left alone (849 to 850 of 876), and two fewer clickbait headlines are caught (72 to 70 of 164). That trade is deliberate. A wrong flag costs a teaching tool more than a missed one.

**For apps.** Nothing to handle in code. No technique is added or renamed. Some headlines that were flagged before are no longer flagged, and more headlines now carry a gentle Speculation flag with its own question.

The 1.1.0 entry now says why that version has no git tag.

## 1.3.1 (2026-11-22)

Rule pack 40, codebook 15. Documentation only, no verdict changes. The README has a new "Why it exists" section on where MLE came from, and METHODOLOGY.md §1 opens with a longer version of it. The README version badge is corrected.

**For apps.** nothing to do. The engine flags exactly as 1.3.0 does.

## 1.3.0 (2026-11-22)

Rule pack 40, codebook 15. Reworded, no verdict changes. The technique `vague_sourcing` is now called **Vague sourcing** (was "Unnamed sources"), because the old name read as a complaint about all anonymous sourcing, including protected sources that serious reporting depends on. Its reader question is now "Who, specifically, is saying this?" and its explanation says it leans on "sources" or "experts" without saying who. The id, rules and weights are unchanged.

Reader questions reworded, also with no verdict changes:

- Speculation: "Who says it could happen, and on what evidence?" (was "Has this actually happened, or might it happen?", which the word "could" already answers).
- Study as proof: "What did the study measure, and does the story show what else it found?" (shorter, with the same two checks).
- Early science: "Has this been tested on people, or only in a lab or on animals?"
- Social scraping: "How many people is this, and where did they say it?"
- Withheld detail: the closing-tease question is now "What does the end of the headline promise, and why doesn't it just say it?", the same-answer question now ends "and could the headline have said it?", and the what-clause question gets back its missing "it".
- Four rule questions that repeated their technique's question word for word were removed (`term:could`, `signal:unnamed_study`, `signal:loaded_premise_question`, `signal:crowd_reaction`). Those hits now show the technique's question, which is the same text.

**For apps.** Nothing to handle in code: the id is the same. Anywhere an app hard-codes the old display name "Unnamed sources" or any of the old questions above, change it to match. Show `hit.askYourself`, not `hit.question`: `question` is now null for the four rules listed above.

## 1.2.0 (2026-11-21)

Rule pack 40, codebook 15. This adds a technique; the engine is not public yet, so it is a MINOR release (see How version numbers work).

New in rule pack 40: **Social scraping** (`social_scraping`) is a new technique. It covers a crowd of unknown size and its reaction reported as the news: "Fans are furious over…", "People are just realizing…", "The internet reacts to…", "Strictly viewers say same thing as…", "GTA 6 players are already ditching…". Its reader question: how many people is this, and where? Stories like this are often built from a few social media posts. A real count ("35 million people"), a named person making the claim, people in the story stating a fact ("Florida parents say their baby…"), a study or poll, and a bug report are left alone. The crowd phrases Unnamed sources used to flag ("people are saying", "shoppers say", "fans brand") move here. See [position 21](docs/positions.md#21-a-crowd-reported-as-the-news-is-its-own-technique).

**For apps.** Handle the eleventh technique, `Category.CROWD` (id `social_scraping`, family `speculation`), anywhere techniques are listed or switched on, including any `when` over `Category` without an `else`. Give it an icon, label and on/off setting if techniques have those, on by default. Headlines that showed Unnamed sources for "people are saying" or "shoppers say" now show Social scraping.

## 1.1.0 (2026-11-18)

Rule pack 39, codebook 14. This adds a technique; the engine is not public yet, so it is a MINOR release (see How version numbers work).

This version has no git tag. Its changes were first published with 1.2.0.

New in rule pack 39: **Loaded question** (`loaded_question`) is its own technique, split from Opinion as fact. It covers a question that carries a claim, verdict or worry the headline does not state outright: "Was X right to…?", "Has the next financial crisis begun?", "Is X really…?", "… Should he?", "Ransomware has a new target. Is your backup ready?". Its reader question: turn the question into a statement: would the outlet print that, and does the story back it up? The leading questions and closing nudges that Opinion as fact used to flag move here, and a few new shapes are caught. Like Opinion as fact, it never applies to signed opinion, reviews or letters. See [position 20](docs/positions.md#20-a-loaded-question-is-its-own-technique).

- The Opinion family's description now says "judgment" (American spelling) instead of "judgement".

**For apps.** Handle the tenth technique, `Category.QUESTION` (id `loaded_question`, family `editorializing`), anywhere techniques are listed or switched on, including any `when` over `Category` without an `else`. Give it an icon, label and on/off setting if techniques have those, on by default. Headlines that showed Opinion as fact for a question now show Loaded question.

## 1.0.0 (2026-11-17)

Rule pack 38, codebook 13. The first release.

The engine flags nine headline techniques, each with a plain explanation and a question for the reader: Alarmist framing, Conflict framing, Speculation, Unnamed sources, Study as proof, Withheld detail, Manufactured urgency, Early science and Opinion as fact. It runs on rules alone, on the device, with no network calls. It ships as four modules: `model`, `flagging`, `feeds`, and `engine`, which brings the other three.

New in rule pack 38: **Study as proof** (`study_as_proof`) is its own technique, split from Unnamed sources. It covers headlines that offer an unnamed study, survey, poll or data set as the proof of their point ("…, study finds", "Poll: …"). The same headlines are flagged as before; only the technique on them changes. See [position 19](docs/positions.md#19-a-study-offered-as-proof-is-its-own-technique).

**For apps.** Builds made before this release also said 1.0.0, because the number was never set; they are not this release. An app moving from one of those builds should:

- handle the ninth technique, `Category.STUDY` (id `study_as_proof`, family `speculation_sourcing`), anywhere it lists or switches on techniques, including any `when` over `Category` without an `else`;
- give it an icon, label and on/off setting if techniques have those, on by default;
- expect different flags if its old build carried an earlier rule pack. Since rule pack 35 a flag needs a construction (how the words work together), not just a listed word, and names one technique unless two are each strong enough to flag the headline alone.
