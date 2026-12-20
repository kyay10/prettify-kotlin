# prettify-kotlin

![Build](https://github.com/kyay10/prettify-kotlin/workflows/Build/badge.svg)
[![Version](https://img.shields.io/jetbrains/plugin/v/23188-prettify-kotlin.svg)](https://plugins.jetbrains.com/plugin/23188-prettify-kotlin)
[![Downloads](https://img.shields.io/jetbrains/plugin/d/23188-prettify-kotlin.svg)](https://plugins.jetbrains.com/plugin/23188-prettify-kotlin)

<!-- Plugin description -->
A plugin that uses IntelliJ Platform's code folding feature to display Kotlin code in configurable ways This is useful
for Kotlin DSLs that define custom "operators" (e.g. ```<-```) or use illegal characters (e.g. ```Σ```).

The prettification can be configured using the annotations provided in
`"io.github.kyay10:prettify-kotlin-annotation:1.2"`, or by configuring custom rules in the settings.

It's recommended that you turn off the foreground and background colors for folded text in the IDE
<kbd>Settings/Preferences</kbd> > <kbd>Editor</kbd> > <kbd>Color Scheme</kbd> > <kbd>General</kbd> > <kbd>
Text</kbd> > <kbd>Folded text</kbd>

The following forms of prettification are supported (and can be combined together):

- `@Pretty(name)`: displays the declaration as `name`
  - `infixOnly = true` only prettifies the function when used in an `infix` call
    - This avoids the awkward looking `foo.<-(bar)`
- `@Prefix(left, right)`: replaces `foo(bar)` with `foo<left>bar<right>`
  - As the name suggests, this lets you display functions as "prefix" operators
  - For instance, You can use `@Pretty("~") @Prefix fun invert(number: Int)` to display `invert(255)` as `~255`
- `@Postfix(dot)`: replaces `bar.foo` with `bar<dot>foo`
  - As the name suggests, this lets you display functions as "postfix" operators
  - This supports functions and properties!
  - You can "recreate" `infix` operators this way if you really wanted:
    `@Prefix(" ") @Postfix(" ") fun Int.foo(s: String)` displays `5.foo("")` as `5 foo ""`
- `@AutoLambda(left, arrow, right)`: replaces `{ x -> ... }` with `<left> x <arrow> ... <right>`
  - This lets you hide the lambda braces, or define your custom lambda "syntax"
  - For instance, you can pretend that Kotlin is Python: `fun foo(@AutoLambda(":") block: () -> Unit)` displays
    `foo { ... }` as `foo: ...`

The settings allow you to configure the annotations on external declarations. They also provide these extra features:

- Regex-based prettification: supports the same find-and-replace syntax from the JDK
  - This allows you to configure powerful rules
  - For instance, ```^`([^`]+)`$``` -> `$1` displays backticked identifiers without the backticks!
- Token prettification: replaces Kotlin tokens (keywords, operators, etc)
  - You can use this to e.g. replace `in` with `∈`!
<!-- Plugin description end -->

This plugin is inspired
by [zjhmale/intellij-closure-pretty-symbol](https://github.com/zjhmale/intellij-clojure-pretty-symbol)

## Installation

- Using the IDE built-in plugin system:

  <kbd>Settings/Preferences</kbd> > <kbd>Plugins</kbd> > <kbd>Marketplace</kbd> > <kbd>Search for "Prettify
  Kotlin"</kbd> >
  <kbd>Install</kbd>

- Manually:

  Download the [latest release](https://github.com/kyay10/prettify-kotlin/releases/latest) and install it manually using
  <kbd>Settings/Preferences</kbd> > <kbd>Plugins</kbd> > <kbd>⚙️</kbd> > <kbd>Install plugin from disk...</kbd>

---
Plugin based on the [IntelliJ Platform Plugin Template][template].

[template]: https://github.com/JetBrains/intellij-platform-plugin-template