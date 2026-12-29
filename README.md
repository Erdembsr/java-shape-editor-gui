# Shape Editor (Java Swing)

A small Java Swing application that draws a square and lets the user change its
size, fill and color. Every action is written to a log area.

## Features

- **Functions > Clear Log**: empties the log area
- **Functions > Drawing**
  - *Toggle Fill*: switches between outline and filled square
  - *Input Width* / *Input Height*: sets the size from the input field
    (a whole number from 1 to 100; the sides of a square stay equal)
- **Change Color**
  - *Use color from list*: applies the color chosen in the combo box
  - *Input Color*: applies a color name (RED, GREEN, BLUE, BLACK, ORANGE,
    MAGENTA) or a hex code such as `#FF8800` typed in the input field
- **Help > About**

Invalid input is reported in the log and in a dialog.

## Project structure

- `ShapeEditor`: the window, menus and event handling
- `RectanglePanel`: panel that draws a rectangle
- `SquarePanel`: rectangle with equal sides
- `InputUtil`: input validation helpers

## Run

```
javac -d out src/shapeeditor/*.java
java -cp out shapeeditor.ShapeEditor
```
