import random 
def password_generator():
    alphabets = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ"
    numbers = "1234567890"
    symbols = "!@#$%^&*(*())"
    preference_1 = input('Do you want to include numbers: [Y/N]')
    preference_2 = input("Do you want to include symbols[Y/n]")
    Preference = preference_1.upper()
    Preference__2 = preference_2.upper()
    if not Preference:
        ("please include an option and only include Y and N \n"
        "Y for Yes and N for No") 
    elif Preference == "Y":
        choice = alphabets + numbers
        print("your choice has been saved ")
    elif Preference == "N":
        choice = alphabets
        print("your choice has been saved ")
    else:
        print("Enter only Y or N \n"
        "Y for Yes and N for No")
    if not Preference__2:
        ("please include an option and only include Y and N \n"
        "Y for Yes and N for No") 
    elif Preference__2 == "Y":
        choice = choice + symbols
        print("your choice has been saved ")
    elif Preference__2 == "N":
        print("your choice has been saved ")
    else:
        print("Enter only Y or N \n"
        "Y for Yes and N for No")
    password = ''.join(
        random.choices(choice , k = int(input("please input the length of the password you want"))))
    return password


print(password_generator())
