package main

import "fmt"

type Book struct {
	Title  string
	Price  float64
	Copies int
}

func (b Book) TotalValue() float64 {
	return b.Price * float64(b.Copies)
}

func (b *Book) ApplyDiscount(percent float64) {
	b.Price = b.Price - (b.Price * percent / 100)
}

func main() {
	book1 := Book{"Land of Dreams", 500, 3}
	book2 := Book{"Mathematics", 350, 2}

	fmt.Println("Book 1 Total Value:", book1.TotalValue())
	fmt.Println("Book 2 Total Value:", book2.TotalValue())

	book1.ApplyDiscount(10)

	fmt.Println("New Price of Book 1:", book1.Price)
	fmt.Println("New Total Value of Book 1:", book1.TotalValue())
}
