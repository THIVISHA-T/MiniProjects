rates = {
    "Economy": 10,
    "Premium": 18,
    "SUV": 25
}
def calculate_fare(km, vehicle_type, hour):
    if vehicle_type not in rates:
        return None
    
    #calculate fare
    
    base_rate = rates[vehicle_type]
    total = km * base_rate

    if 17 <= hour <= 20:
        total = total * 1.5

    return total

print("=== CityCab Fare Calculator ===")

try:
    km = float(input("Enter distance (in km): "))
    vehicle_type = input("Enter vehicle type (Economy / Premium / SUV): ")
    hour = int(input("Enter hour of travel (0-23): "))

    fare = calculate_fare(km, vehicle_type, hour)

    if fare is None:
        print("\nService Not Available for selected vehicle type.")
    else:
        print("\n------ Price Receipt ------")
        print("Distance:", km, "km")
        print("Vehicle:", vehicle_type)
        print("Hour:", hour)

        if 17 <= hour <= 20:
            print("Surge Applied: Yes (1.5x)")
        else:
            print("Surge Applied: No")

        print("Total Fare: ₹", round(fare, 2))
        print("---------------------------")

except:
    print("Invalid input! Try again.")
