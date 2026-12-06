# Pik Celebrations & Experiences — Product & Technical Specification (Module Y)

> **Product Principle**: *"Celebrate together without requiring people to believe the same things, follow the same traditions or participate in the same way."*
> **UNESCO Principle**: Distinguish broadly open public celebrations from rituals restricted to particular communities; build this distinction directly into the festival data model.

---

## 1. Six Interconnected Sections
1. **01 — Festival Universe**: Global & Indian cultural festival discovery (not just national/major religious holidays).
2. **02 — Vibe & Belief Profile**: Separate Personal Beliefs (optional/private), Cultural Connection, and Celebration Preferences.
3. **03 — Festive Style Studio**: Matching outfits, colour palettes, wardrobe intelligence, and shopping suggestions.
4. **04 — Festival Travel**: Experience-led travel + *Cinema to Reality* journeys around verified events.
5. **05 — Date & Activity Studio**: Creative, Nature, Adventure, Food, Entertainment, and Playful experiences.
6. **06 — Shared Memories & Goals**: Couples/friends/family/solo bucket lists, checkpoints, reminders, and Memory Lane integration.

---

## 2. Festival Universe & Structured Profiles
- **15 Festival Categories**: Religious, Cultural, Ethnic/Indigenous, Regional, Harvest, Seasonal, Calendar-specific New Years, Music/Dance, Food, Arts/Craft, Historical, Traditional Sports/Games, Nature/Flower, Local Fairs/Melas, Modern Public Celebrations.
- **India Seed Coverage** (requires local-source verification & community review): Punjab, Himachal Pradesh, Ladakh, Jammu & Kashmir, Uttarakhand, Rajasthan, Gujarat, Maharashtra, Goa, West Bengal, Assam, Nagaland, Manipur, Meghalaya, Mizoram, Arunachal Pradesh, Odisha, Bihar, Uttar Pradesh, Andhra Pradesh, Telangana, Tamil Nadu, Kerala, Karnataka, and regional/tribal communities.
- **International Coverage**: Nepal, Bhutan, Sri Lanka, Bangladesh, Pakistan, Japan, China, South Korea, Thailand, Indonesia, Malaysia, Philippines, Vietnam, Mexico, Brazil, Spain, Germany, Ireland, Scotland, US, Africa, Middle East, and Jewish/Christian/Buddhist/Sikh/Jain traditions worldwide.
- **21-Field Festival Profile**: Official name, alternative names/spellings, local-language names, region/practising communities, calendar system, date calculation method, date confidence, cultural history, meaning/context, traditional clothing, foods, music/dance, public activities, rituals & restricted practices, public participation guidance, etiquette, travel destinations, outfit suggestions, activity ideas, official event sources, last verification date.

---

## 3. Vibe & Belief Profile (Never Infer Religion from Participation)
- **Three Separate Dimensions**:
  1. **Personal Beliefs** (optional & private by default): Religious, Spiritual but not religious, Atheist, Agnostic, Secular, Prefer not to disclose, Self-described.
  2. **Cultural Connection**: Family/regional traditions, cultural heritage, community celebrations, food/clothing, cultural curiosity, none.
  3. **Celebration Preferences**: Colours/music, food/feasts, lights/decorations, traditional clothing, performances, nightlife, spiritual/religious, travel, family/friends/quiet gatherings, none.
- **Adaptive Questionnaire**: Short, optional, skippable questions; remembers exclusions (e.g., avoid firecrackers, overcrowded events, religious rituals).
- **Overlap Score**: Jaccard $F(A,B) = \frac{|P_A \cap P_B|}{|P_A \cup P_B|}$ (shared selections only, not a compatibility score; never use sensitive beliefs to secretly rank or filter).

---

## 4. Festive Style Studio & Wardrobe Intelligence
- **9 Outfit Modes**: Couple matching, Best-friend matching, Group matching, Family matching, Colour coordination, Traditional styling, Modern fusion, Festival-specific, Travel capsule.
- **4 Coordination Modes**: Exact matching, Complementary, Group palette, Fusion.
- **Outfit Ranking**: $S_o = w_1 C + w_2 T + w_3 W + w_4 B + w_5 P + w_6 A$ (Colour, sTyle, Weather, Budget, Personal preference, Activity suitability — adjustable weights per occasion).
- **Wardrobe Intelligence**: Upload/catalogue owned clothing -> recommend from existing wardrobe, suggest missing accessories, build trip packing lists, avoid multi-day repeats.

---

## 5. Festival Travel & *Cinema to Reality*
- **Experience-Led Travel**: Start from intention (e.g., *"Celebrate Holi in the mountains with friends, music & bonfires"*) and work backwards to verified destinations/events. Film themes (e.g., *YJHD-inspired mountain escape*) are creative inspiration only — destinations and events MUST be independently verified.
- **Trip Ranking**: $R(d) = w_1 F_d + w_2 E_d + w_3 T_d + w_4 B_d + w_5 W_d + w_6 G_d$ (apply hard budget, transport, and safety constraints FIRST).
- **15-Item Itinerary** + **9 Trip Types** (Couple, Friends, Solo, Group, Community, Festival, Adventure, Creative retreat, Cultural immersion) integrated with shared expense splitting.

---

## 6. Date & Activity Studio
- **6 Categories**: Creative (pottery, ceramic/canvas painting, candle/jewellery/perfume making, scrapbooking), Nature (planting a tree/plant, botanical gardens, stargazing, trails), Adventure (go-karting, bowling, escape rooms, climbing, kayaking, trekking), Food (cooking/baking classes, street-food trails, coffee tasting), Entertainment (live music, comedy, theatre, open-air cinema, karaoke), Playful (board-game cafés, mini golf, trivia, treasure hunts).
- **Creative Date Generator**: Objective-driven (e.g., *Create Something Together* -> Pottery Date; *Grow Something Together* -> Plant Date linked to Promise Garden).
- **Activity Ranking**: $A_r = w_1 I + w_2 B + w_3 D + w_4 L + w_5 V + w_6 N$ (with user-controlled novelty $N$).

---

## 7. Shared Bucket Lists, Calendar Engine & Combined Recommender
- **PostgreSQL Tables**: `shared_experiences`, `experience_participants` (requires explicit confirmation; never auto-enroll), `experience_checkpoints`, `experience_memories`.
- **Configurable Reminder Sequence**: Opt-in at `30d`, `21d`, `14d`, `7d`, `3d`, `1d`, `Festival day`, `After festival`.
- **Multi-Calendar Date Engine**: Gregorian, Hindu lunisolar, Islamic Hijri, Hebrew, Chinese lunisolar, Tibetan, regional solar, local community — store predicted vs. officially confirmed date, source, verification date, and confidence (never publish predicted dates as confirmed).
- **Data Sources**: Incredible India, Ministry of Tourism (`utsav.gov.in`), UNESCO Intangible Cultural Heritage, timeanddate Holidays API, Calendarific API, TathaAstu API, verified regional organisers.
- **Combined Multi-Objective Recommender**: $R = w_f F + w_i I + w_a A + w_t T + w_b B + w_s S$ — hard constraints (event availability, valid dates, max budget, stated boundaries, age limits, verified safety) MUST filter before ranking.

---

## 8. Technical Architecture, APIs & Safeguards
- **7 Sub-Modules**: Festival Intelligence, Celebration Preference Intelligence, Festive Style Intelligence, Experience Discovery Engine, Experience Travel Engine, Shared Experience Engine, Reminder & Calendar Engine.
- **17 Data Entities**: `Festival`, `FestivalAlias`, `FestivalTradition`, `FestivalDate`, `FestivalEvent`, `CulturalPractice`, `CelebrationPreference`, `CelebrationBoundary`, `Outfit`, `OutfitCombination`, `Activity`, `Venue`, `ExperiencePlan`, `Trip`, `SharedGoal`, `ExperienceMemory`, `Reminder`.
- **REST Endpoints**: `/api/v1/festivals*`, `/api/v1/celebration-preferences`, `/api/v1/outfits*`, `/api/v1/activities*`, `/api/v1/trips*`, `/api/v1/shared-experiences*`, `/api/v1/reminders*`.
- **12 Mandatory Safeguards**: No religious/caste/ethnicity inference from name/location/photos/festivals; optional private beliefs; celebration $\neq$ belief; respect restricted rituals (UNESCO); cultural accuracy; no stereotyping; respect exclusions; no forced matching outfits/goals; venue & travel safety verification; media consent; financial transparency.
- **10-Phase Roadmap**: Release 1 (Indian + international calendar, festival profiles, belief-separated preferences, reminders, outfit suggestions, creative dates, shared bucket lists & planning) -> Release 2 (live verified venues/events, full festival travel, deeper wardrobe integrations).
