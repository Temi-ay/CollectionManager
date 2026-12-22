## Collection Manager
A Java program made in eclipse that allows you to manage your collections (film, books, game), you can add, delete, edit and search for collection

## ScreenShot
![Collection Manager Image](Screenshot.png)

## Try It
[Download Release](https://github.com/Temi-ay/CollectionManager/releases/tag/v1.0)

## Features
You can manage books, films and games

You can view, add, delete and edit 

You can search for an item based on the status(wishlist, owned, completed)

It automatically saves

You can search by Author(book)/Platform(game)/Director(Film)

## How it works
Item class is the parent class
Book/Film/Game inherit for Item and only add extra which for book is the author, for Film director and platform for Game
Collection Manager does the work of save, load, add, edit ... methods
Main(Collect) shows the menu and accept and check user input
