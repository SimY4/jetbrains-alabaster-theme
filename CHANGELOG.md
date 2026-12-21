<!-- Keep a Changelog guide -> https://keepachangelog.com -->

# Alabaster Theme Changelog

## [Unreleased]

## [0.4.7] - 2026-12-21

- annotators support for IDEA 2023.1–2024.1 restored
- correct declaration of Python plugin dependency for annotators.
- correct declaration of rust plugin dependency for IDEA 2023.1-2023.3.

## [0.4.6] - 2026-12-21

- Fix KotlinAnnotator compatibility with 2026.3 version.

## [0.4.5] - 2026-11-30

- feat: Mono Dark aligned with the original: dim base text, comments on dark background.
- fix: class and region marker comments not being highlighted.
- fix: groovy list/map to object conversion highlighting.
- fix: parent scheme colours leaking into Scala Java collections, Kotlin context arguments, Markdown code blocks and quotes, Bash builtins, Java annotation attributes.
- fix: dark mode HTML attribute value, XML prologue/attribute/entity, CSS colour, regexp redundant escape and properties invalid escape highlighting.
- fix: language annotators no longer change highlighting in non-Alabaster color schemes.
- fix: clojure definitions highlight only the defined name, not every symbol in the form.
- fix: go true and false highlighted as constants, like nil.
- build: generated color schemes are validated against an XSD.

## [0.4.4] - 2026-10-29

- fix: debugger line and smart step into guides highlighting
- fix: live template attribute highlighting

## [0.4.3] - 2026-09-09

- feat: Change inline parameter highlighting to metadata.
- feat: Change inlay hints highlighting to metadata.
- feat: Mermaid syntax support.
- fix: error tooltip being completely black.

## [0.4.2] - 2026-06-19

- fix: scala type parameter highlighting.
- fix: kotlin type parameter highlighting.
- fix: groovy static method access highlighting.
- fix: angular template signal highlighting.

## [0.4.1] - 2026-04-18

- Modernised plugin build and release pipeline.
- Disable HTML tag tree rainbow highlighting.

## [0.4.0] - 2026-04-17

This release introduces Alabaster Mono and Mono Dark theme variants as well as few other fixes

- BG comment text is now yellowish colour again.
- Active and Inactive selections are now highlighted differently
- Doc comment guide highlighting added
- Highlighted reference highlighting adjusted

## [0.3.17] - 2026-04-14

Minor fixes mainly addressing Dark Mode colouring.

- property files property keys are now highlighted as intended in dark mode
- XML tags and custom tags are now highlighted as intended in dark mode
- HTML tags are custom tags are now highlighted as intended in dark mode
- HTML entity is now highlighted as intended
- JSP bounds are now highlighted as punctuation
- editorconfig hightlighting improvements
- JSONPath hightlighting improvements
- Lombok config hightlighting improvements
- MongoDB JSON hightlighting improvements
- SQL hightlighting improvements
- SpEL hightlighting improvements

## [0.3.16] - 2026-04-09

- fix: invalid string escape highlighting in dark mode.
- fix: uniform error highlighting.

## [0.3.15] - 2026-04-06

This release addresses bright blue background in BG color scheme.

## [0.3.14] - 2026-04-06

- Adjusted colors to closely match the original
- IDE islands now have borders

## [0.3.13] - 2026-03-18

- Changes to caret and selection highlighting
- Fixes to not top stack trace line highlighting in debug mode
- Fixes to SpEl language highlighting
- Fixes to Groovy language highlighting
- JSON keyword highlighting
- TOML boolean highlighting
- YAML anchor/reference highlighting

## [0.3.12] - 2026-03-03

- Improvements to YAML language highlighting
- Improvements to pebble language highlighting
- Improvements to [highlight matching braces plugin](https://plugins.jetbrains.com/plugin/10465-highlightbracketpair) highlighting

## [0.3.11] - 2026-02-26

- Folded brackets are now highlighted the same way as regular brackets
- Caret cursor highlighting changes
- Matching braces highlighting changes
- Indent guides highlighting changes

## [0.3.10] - 2026-02-25

Start highlighting punctuation with greyish colour to align better with original.

## [0.3.9] - 2026-02-09

This release contains fixes to declaration highlighting for non-bg themes.

## [0.3.8] - 2026-02-09

This release ports some of the ideas from the most recent blogpost about Clojure highlighting into IntelliJ. These changes only affect Clojure language support:

- Clojure parenthesis and brackets are now highlighted grey (all except topmost pair of braces which are still highlighted black)
- Clojure namespace prefixes are now also greyed out
- Clojure characters are now highlighted as constants
- Adjust colours of string, comment, declaration and metadata elements
- Simplified theme template by removing unnecessary option overrides
- Custom language comments and number literal highlighting fixes
- Kotlin punctuation highlighting fixes

## [0.3.7] - 2025-12-31

Minor changes in this release:

- De-bald brackets around groovy closures.
- Scala enum singleton values highlighted as constants.
- Inlay hints in a non-BG theme now has a slight background accent to help with highlighting Kotlin's generated code.

## [0.3.6] - 2025-12-09

Minor changes in this release:

- Tone down JavaScript member functions highlighting.
- Scala named parameters highlighting fixes.
- Updated to latest intellij-platform-plugin-template
- Updated to pebble 4.0.0

## [0.3.5] - 2025-11-23

This release adds Rust and Clojure annotators to help with highlighting. Both Rust and Clojure received an uplift with many adjustments to actualize their highlighting.

Other changes in this release:

- Reverted changes to selection background to fix the regression in code completion selection visibility.
- Project search colors now match in-file search colors
- Static final fields are not highlighted as constants.

## [0.3.4] - 2025-11-22

This release is focusing on improving search and editor interfaces highlighting.

And a few other changes:

- Added unmatched braces highlighting
- Highlight enum constants

## [0.3.3] - 2025-11-19

This release is mainly focuses on improving string and regex highlighting in regards to valid and invalid escape sequences. Highlighting behavior should now follow the original theme more closely.

And also brings a few fixes:

- Change highlighting of unused to be similar to deprecated highlighting not to mix it with metadata highlighting.
- JavaScript fields are no longer highlighted.
- Fixed XML attribute highlighting in BG

## [0.3.2] - 2025-11-16

This release adds highlighting for deprecated and unused chunks of code.

Fixes the background ordering issue causing text to appear with different unmatched backgrounds.

And fixes and issue with Go annotator was not being property registered.

## [0.3.1] - 2025-11-12

A quick follow up addressing missing language attribute on annotator configurations.

And two new additional annotators for Python and Go.

## [0.3.0] - 2025-11-12

Third attempt to add annotator to `true`, `false` and `null` keywords. Java, JavaScript, Kotlin and Scala made it into first cut. As always, feedback and bug reports are welcome.

Additionally, fixed Kotlin name arguments highlighting.

## [0.2.8] - 2025-11-10

### Fixed

- Fixed debugger colours once more.

## [0.2.7] - 2025-11-10

### Changed

- VCS current branch commit highlighting is not blueish anymore.

## [0.2.6] - 2025-11-08

### Fixed

- JS and Python decorators highlighting
- Python predefined definitions highlighting
- Fixed regex highlighting
- Fixed interpolated strings highlighting in several languages
- Fixed closure braces boldness
- Fixed Kotlin properties highlighting
- Fixed Kotlin colon highlighting
- Fixed Go highlighting for calls vs declarations

## [0.2.5] - 2025-11-08

### Fixed

- Editor background colors not having an effect

## [0.2.4] - 2025-11-08

### Changed

- Errors highlighting to be more subtle
- More fixes to calls vs declaration highlighting

## [0.2.3] - 2025-11-05

### Added

- New template for generating theme JSON files for all different variants and flavors of the theme.

### Fixed

- Fixed errors highlighting
- Fixed ctrl clickable highlighting
- Fixed sidebar being hardly distinguishable from editor background

## [0.2.2] - 2025-11-04

### Changed

- Islands support for Alabaster Themes
- Metadata highlighting

### Fixed

- Fixed regex and block comment tag highlighting
- Fixed debugger colours
- Fixed highlighting of matching braces
- Fixed highlighting for search results
- Fixes for XPath and Shell script highlighting
- Dim down file colours

## [0.2.1] - 2025-11-03

### Changed

- New templating engine for generating color schemes across different variants and flavors of the theme.
- More work on porting Alabaster Themes

## [0.2.0] - 2025-10-29

### Added

- Alabaster Theme plugin icon

### Changed

- More work on porting Alabaster Themes

### Fixed

- Release pipeline
- Theme and colour scheme name clashes

## [0.1.0] - 2025-10-27

### Added

- Initial port of Alabaster Themes by Tonsky from [Alabaster Color Scheme](https://github.com/tonsky/intellij-alabaster)

[Unreleased]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.7...HEAD
[0.4.7]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.6...v0.4.7
[0.4.6]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.5...v0.4.6
[0.4.5]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.4...v0.4.5
[0.4.4]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.3...v0.4.4
[0.4.3]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.2...v0.4.3
[0.4.2]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.1...v0.4.2
[0.4.1]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.4.0...v0.4.1
[0.4.0]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.17...v0.4.0
[0.3.17]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.16...v0.3.17
[0.3.16]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.15...v0.3.16
[0.3.15]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.14...v0.3.15
[0.3.14]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.13...v0.3.14
[0.3.13]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.12...v0.3.13
[0.3.12]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.11...v0.3.12
[0.3.11]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.10...v0.3.11
[0.3.10]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.9...v0.3.10
[0.3.9]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.8...v0.3.9
[0.3.8]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.7...v0.3.8
[0.3.7]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.6...v0.3.7
[0.3.6]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.5...v0.3.6
[0.3.5]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.4...v0.3.5
[0.3.4]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.3...v0.3.4
[0.3.3]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.2...v0.3.3
[0.3.2]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.1...v0.3.2
[0.3.1]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.3.0...v0.3.1
[0.3.0]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.8...v0.3.0
[0.2.8]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.7...v0.2.8
[0.2.7]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.6...v0.2.7
[0.2.6]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.5...v0.2.6
[0.2.5]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.4...v0.2.5
[0.2.4]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.3...v0.2.4
[0.2.3]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.2...v0.2.3
[0.2.2]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.1...v0.2.2
[0.2.1]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.2.0...v0.2.1
[0.2.0]: https://github.com/SimY4/jetbrains-alabaster-theme/compare/v0.1.0...v0.2.0
[0.1.0]: https://github.com/SimY4/jetbrains-alabaster-theme/commits/v0.1.0
