---
name: Namma-Haadi
colors:
  surface: '#fbf8ff'
  surface-dim: '#d7d8f4'
  surface-bright: '#fbf8ff'
  surface-container-lowest: '#ffffff'
  surface-container-low: '#f4f2ff'
  surface-container: '#edecff'
  surface-container-high: '#e6e6ff'
  surface-container-highest: '#e0e0fc'
  on-surface: '#181a2e'
  on-surface-variant: '#404943'
  inverse-surface: '#2d2f44'
  inverse-on-surface: '#f1efff'
  outline: '#707973'
  outline-variant: '#bfc9c1'
  surface-tint: '#2c694e'
  primary: '#0f5238'
  on-primary: '#ffffff'
  primary-container: '#2d6a4f'
  on-primary-container: '#a8e7c5'
  inverse-primary: '#95d4b3'
  secondary: '#7f5600'
  on-secondary: '#ffffff'
  secondary-container: '#f9ad00'
  on-secondary-container: '#664500'
  tertiary: '#882026'
  on-tertiary: '#ffffff'
  tertiary-container: '#a8383b'
  on-tertiary-container: '#ffcecc'
  error: '#ba1a1a'
  on-error: '#ffffff'
  error-container: '#ffdad6'
  on-error-container: '#93000a'
  primary-fixed: '#b1f0ce'
  primary-fixed-dim: '#95d4b3'
  on-primary-fixed: '#002114'
  on-primary-fixed-variant: '#0e5138'
  secondary-fixed: '#ffdeae'
  secondary-fixed-dim: '#ffba3f'
  on-secondary-fixed: '#281800'
  on-secondary-fixed-variant: '#604100'
  tertiary-fixed: '#ffdad8'
  tertiary-fixed-dim: '#ffb3b0'
  on-tertiary-fixed: '#410007'
  on-tertiary-fixed-variant: '#861f25'
  background: '#fbf8ff'
  on-background: '#181a2e'
  surface-variant: '#e0e0fc'
typography:
  headline-lg:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 30px
    fontWeight: '800'
    lineHeight: 38px
  headline-md:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 24px
    fontWeight: '700'
    lineHeight: 30px
  headline-sm:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 20px
    fontWeight: '700'
    lineHeight: 26px
  body-lg:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 18px
    fontWeight: '400'
    lineHeight: 28px
  body-md:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 16px
    fontWeight: '400'
    lineHeight: 24px
  label-lg:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 14px
    fontWeight: '700'
    lineHeight: 20px
    letterSpacing: 0.5px
  label-md:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 12px
    fontWeight: '600'
    lineHeight: 16px
  headline-lg-mobile:
    fontFamily: Atkinson Hyperlegible Next
    fontSize: 26px
    fontWeight: '800'
    lineHeight: 32px
rounded:
  sm: 0.25rem
  DEFAULT: 0.5rem
  md: 0.75rem
  lg: 1rem
  xl: 1.5rem
  full: 9999px
spacing:
  base: 8px
  margin-mobile: 20px
  margin-desktop: 64px
  gutter: 16px
  touch-target-min: 48px
  card-padding: 24px
---

## Brand & Style

The brand personality is **Helpful, Local, and Resilient**. This design system is built to serve users in rural environments where digital literacy varies and physical conditions (sunlight, dust, movement) challenge standard UI patterns. The emotional response should be one of immediate utility and community trust—less like a "tech product" and more like a dependable local tool.

The visual style is **Corporate / Modern** mixed with **Tactile** elements. It prioritizes high-contrast functionalism to ensure the app remains usable in bright outdoor settings. Every element is designed with a "safety-first" mindset, utilizing clear visual metaphors and generous hit targets to minimize friction for users who may be navigating difficult terrain while using the interface.

## Colors

The palette is derived from the rural landscape and safety signaling. The primary **Earthy Green** represents growth, safety, and "Good to Go" status for roads. The secondary **Safety Yellow** is reserved for "Caution" or "Muddy" conditions, ensuring high visibility. The tertiary **Urgent Red** is used sparingly for "Flooded" or "Danger" alerts to trigger immediate recognition.

A high-contrast light theme is the default to combat screen glare in outdoor sunlight. Backgrounds use a slightly warm, off-white "Paper" tint to reduce eye strain while maintaining a clean, professional appearance. Grayscale neutrals are pushed toward deep charcoals rather than pure blacks to maintain a softer, more organic feel without sacrificing legibility.

## Typography

This design system utilizes **Atkinson Hyperlegible Next** across all levels. This font was specifically selected for its focus on character differentiation, which significantly aids users with low vision or varying literacy levels. 

To ensure accessibility in the field, the base body size is set to 18px, larger than standard applications. Headlines are bold and distinct to provide a clear information hierarchy at a glance. We avoid thin weights entirely to ensure characters do not "wash out" under heavy sunlight or low-quality screen protectors.

## Layout & Spacing

The layout philosophy follows a **Fluid Grid** model with exaggerated safe areas. A standard 8px spacing rhythm is used, but touch targets are strictly enforced at a minimum of 48px (and ideally 56px for primary actions) to accommodate use while walking or in vibrating vehicles.

On mobile devices, a single-column layout is preferred for road reports and feed items to maximize horizontal space for large text and icons. Margins are kept wide (20px) to prevent accidental taps near the bezel. On larger screens, the layout transitions to a multi-column grid while maintaining the large scale of individual components rather than shrinking them.

## Elevation & Depth

Visual hierarchy is primarily achieved through **Tonal Layers** and **Low-contrast Outlines**. Given the outdoor use-case, heavy ambient shadows are avoided as they can become muddy or invisible in bright light. 

Instead, this design system uses subtle 1px borders in a darker shade of the background color to define containers. Active or "floating" elements, such as the 'Report Road Status' button, use a crisp, high-opacity shadow to appear physically lifted. Containers use color-coding (e.g., a green-tinted surface for a safe road) to convey status depth rather than relying on shadow-based elevation alone.

## Shapes

The shape language is **Rounded**, using 0.5rem (8px) as the base radius. This provides a friendly, community-focused feel that avoids the "sharpness" of institutional or government apps while remaining more structured than a playful consumer app. 

Large-format cards and primary action buttons utilize `rounded-lg` (1rem) to emphasize their "tappability" and make them feel like distinct, physical objects. Icons are housed within circular or soft-square containers to ensure they stand out as interactive status indicators.

## Components

### Buttons
Buttons are tall (min 56px) with centered, bold labels. Primary actions use the Earthy Green background with white text. Secondary actions use high-contrast outlines.

### Status Cards
The core of the experience. These large cards use a "Left-Icon" pattern. A large, high-contrast icon (e.g., a car splashing for "Muddy") sits on the left, with the status name in `headline-md` and the timestamp/location in `body-md`. The entire card color-shifts based on status (Red/Yellow/Green left-border).

### Progress Indicators
Used for community mapping goals. These use thick, chunky bars that are easy to read from a distance, following the primary green color for completion.

### Input Fields
Fields feature thick borders and clear "Active" states using the primary green. Labels are always visible (never placeholder-only) to assist users with cognitive load.

### Status Chips
Small, rounded pills used to filter map views. These toggle between a neutral grey and their functional status color (Red/Yellow/Green) when selected.