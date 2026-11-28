# IDFC Round 1: Garden Watering

*2026-11-28*

The coding problem from my IDFC round 1 interview.

## Problem

A gardener waters a row of plants with a watering can. The river is just before the first plot. Some plots
have a well instead of a plant. A well holds enough water to fill the can once, and then it is dry.

The gardener starts at the river with a full can and waters the plants in order. When the can does not hold
enough for the next plant, the gardener walks to the nearest place that still has water, fills up, and comes
back.

Return the total number of steps walked and the number of refill trips.

## Rules

- The river is at plot -1 and never runs dry. The plots are numbered 0, 1, 2, ...
- The gardener starts at the river with a full can. Moving one plot costs 1 step.
- Plants are watered in order. Each plant needs its full amount at once.
- Walking onto a well that still has water fills the can, and the well becomes dry. A dry well does nothing.
- If the can does not hold enough for the next plant, the gardener walks to the nearest point that still has
  water (the river, or a well behind or ahead), fills the can and walks back. This is one refill trip.
- If the river and a well are equally close, the gardener uses the river.
- The walk ends as soon as the last plant is watered.

## Input

- `plots`: a list where a number is a plant's need and `W` is a well, with at least one plant.
- `capacity`: the size of the can.

Every need is between 1 and `capacity`.

## Output

The total steps, and the number of refill trips. Filling up when walking onto a well is not a trip.

## Example

```
Input:  plots = [2, W, 4, 3, 3, W, 1, 2, 3, W, 1], capacity = 4
Output: steps = 47, trips = 4
```

**Explanation:** Walking from the river to plot 10 takes 11 steps. Plot 0 uses 2 of the 4 in the can, the well
at plot 1 fills it back to 4 (and then dries), and plot 2 uses all 4. After that the can runs short four times:

| Plot | Needs | Has | What happens | Steps added |
|---|---|---|---|---|
| 3 | 3 | 0 | The nearest water is well 5, 2 ahead. Well 5 is now dry. | +4 |
| 4 | 3 | 1 | Well 5 is dry. The river is 5 back and well 9 is 5 ahead, a tie, so the gardener uses the river. Well 9 keeps its water. | +10 |
| 7 | 2 | 0 | Plot 6 used the last 1. Well 9 is 2 ahead. | +4 |
| 8 | 3 | 2 | Every well is dry, so back to the river, 9 away. | +18 |

`11 + 4 + 10 + 4 + 18 = 47`, trips = 4

```
plot        -1     0    1    2    3    4    5    6    7    8    9    10
          River    2    W    4    3    3    W    1    2    3    W    1
can after   4      2    4    0    1    1    1    0    2    1    1    0

                             plot 3 -> well 5: +4      plot 7 -> well 9: +4
                             plot 4 -> river:  +10     plot 8 -> river:  +18
```

"can after" is the water left in the can after finishing that plot, including any refill trip made there.

## Points that are easy to miss

- The river is at -1, so reaching plot 0 already costs 1 step, and plot `i` is `i + 1` steps from the river.
- Stepping onto a well with water always fills the can and dries the well, even if the can is not empty.
  That is not a trip.
- A refill trip can use a well **ahead** of the current plot. That well is then dry when the gardener
  walks over it later.
- A trip costs twice the distance: there and back.
- The tie rule only covers river versus well. The statement does not say what happens when a well behind
  and a well ahead are equally close.
