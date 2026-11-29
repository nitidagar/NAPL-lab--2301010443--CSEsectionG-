package main

import (
	"errors"
	"fmt"
)

// Item structure
type Item struct {
	ID       int
	Name     string
	Quantity int
	Price    float64
}

// Inventory stores items in a slice
type Inventory struct {
	Items []Item
}

// Add item
func (inv *Inventory) AddItem(item Item) error {
	if item.ID <= 0 || item.Name == "" || item.Quantity < 0 || item.Price < 0 {
		return errors.New("invalid item details")
	}

	for _, v := range inv.Items {
		if v.ID == item.ID {
			return errors.New("item already exists")
		}
	}

	inv.Items = append(inv.Items, item)
	return nil
}

// Update item
func (inv *Inventory) UpdateItem(id int, name string, quantity int, price float64) error {
	if id <= 0 || name == "" || quantity < 0 || price < 0 {
		return errors.New("invalid item details")
	}

	for i, item := range inv.Items {
		if item.ID == id {
			inv.Items[i].Name = name
			inv.Items[i].Quantity = quantity
			inv.Items[i].Price = price
			return nil
		}
	}

	return errors.New("item not found")
}

// Remove item
func (inv *Inventory) RemoveItem(id int) error {
	for i, item := range inv.Items {
		if item.ID == id {
			inv.Items = append(inv.Items[:i], inv.Items[i+1:]...)
			return nil
		}
	}

	return errors.New("item not found")
}

// Summary structure
type Summary struct {
	TotalValue float64
	ItemCount  int
}

// Calculate summary using goroutine and channel
func (inv *Inventory) GetSummary() Summary {
	ch := make(chan Summary)

	go func(items []Item) {
		var result Summary

		for _, item := range items {
			result.TotalValue += float64(item.Quantity) * item.Price
			result.ItemCount++
		}

		ch <- result
	}(inv.Items)

	return <-ch
}

// Main function
func main() {
	inv := Inventory{}

	// Add different items
	err := inv.AddItem(Item{1, "Mobile Phone", 8, 15000})
	if err != nil {
		fmt.Println("Error:", err)
	}

	err = inv.AddItem(Item{2, "Headphones", 12, 1200})
	if err != nil {
		fmt.Println("Error:", err)
	}

	err = inv.AddItem(Item{3, "Smart Watch", 6, 3500})
	if err != nil {
		fmt.Println("Error:", err)
	}

	// Display inventory
	fmt.Println("===== INVENTORY ITEMS =====")

	for _, item := range inv.Items {
		fmt.Printf("ID: %d | Name: %s | Quantity: %d | Price: %.2f\n",
			item.ID, item.Name, item.Quantity, item.Price)
	}

	// Update item
	fmt.Println("\n===== UPDATE ITEM =====")

	err = inv.UpdateItem(1, "Smartphone", 10, 18000)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Item updated successfully")
	}

	// Remove item
	fmt.Println("\n===== REMOVE ITEM =====")

	err = inv.RemoveItem(2)
	if err != nil {
		fmt.Println("Error:", err)
	} else {
		fmt.Println("Item removed successfully")
	}

	// Display final inventory
	fmt.Println("\n===== FINAL INVENTORY =====")

	for _, item := range inv.Items {
		fmt.Printf("ID: %d | Name: %s | Quantity: %d | Price: %.2f\n",
			item.ID, item.Name, item.Quantity, item.Price)
	}

	// Display summary
	fmt.Println("\n===== INVENTORY SUMMARY =====")

	summary := inv.GetSummary()

	fmt.Println("Total Items:", summary.ItemCount)
	fmt.Printf("Total Inventory Value: %.2f\n", summary.TotalValue)
}
