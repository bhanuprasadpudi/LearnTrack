# Design Notes

## Why ArrayList instead of array
ArrayList grows dynamically and is easier for add/remove operations in menu apps.

## Where static is used
`IdGenerator` uses static counters and static methods so IDs can be generated globally.

## Where inheritance is used
`Student` extends `Person`, so common fields/methods stay in one place and code duplication is reduced.