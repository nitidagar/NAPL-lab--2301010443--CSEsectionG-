package main

import "testing"

func TestAddItem(t *testing.T) {

	inv := Inventory{}

	err := inv.AddItem(Item{1, "Laptop", 5, 50000})

	if err != nil {
		t.Errorf("AddItem failed: %v", err)
	}

	if len(inv.Items) != 1 {
		t.Errorf("Expected 1 item, got %d", len(inv.Items))
	}
}

func TestUpdateItem(t *testing.T) {

	inv := Inventory{}
	inv.AddItem(Item{1, "Laptop", 5, 500})

	err := inv.UpdateItem(1, "Computer", 10, 60000)

	if err != nil {
		t.Errorf("UpdateItem failed: %v", err)
	}

	if inv.Items[0].Name != "Computer" {
		t.Errorf("Expected Computer, got %s", inv.Items[0].Name)
	}
}

func TestRemoveItem(t *testing.T) {

	inv := Inventory{}
	inv.AddItem(Item{1, "Laptop", 5, 50000})

	err := inv.RemoveItem(1)

	if err != nil {
		t.Errorf("RemoveItem failed: %v", err)
	}

	if len(inv.Items) != 0 {
		t.Errorf("Expected empty inventory")
	}
}

// Test GetSummary function
func TestGetSummary(t *testing.T) {

	inv := Inventory{}

	inv.AddItem(Item{1, "Laptop", 2, 50000})
	inv.AddItem(Item{2, "Mouse", 3, 500})

	summary := inv.GetSummary()

	if summary.TotalValue != 101500 {
		t.Errorf("Expected 101500, got %.2f", summary.TotalValue)
	}

	if summary.ItemCount != 2 {
		t.Errorf("Expected 2 items, got %d", summary.ItemCount)
	}
}
