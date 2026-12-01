package main

import "fmt"

func main() {
	var n int
	fmt.Scan(&n)

	arr := make([]int, n)

	for i := 0; i < n; i++ {
		fmt.Scan(&arr[i])
	}

	fmt.Println("Slice:", arr)

	largest := arr[0]
	smallest := arr[0]

	for i := 0; i < n; i++ {
		if arr[i] > largest {
			largest = arr[i]
		}
		if arr[i] < smallest {
			smallest = arr[i]
		}
	}

	fmt.Println("Largest:", largest)
	fmt.Println("Smallest:", smallest)

	freq := make(map[int]int)

	for i := 0; i < n; i++ {
		freq[arr[i]]++
	}

	fmt.Println("Frequency:")
	for num, count := range freq {
		fmt.Println(num, ":", count)
	}

	var index int
	fmt.Scan(&index)

	if index < 0 || index >= len(arr) {
		fmt.Println("Invalid index")
	} else {
		arr = append(arr[:index], arr[index+1:]...)
	}

	fmt.Println("Updated Slice:", arr)
}
