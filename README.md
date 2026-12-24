# ASSIGNMENT 2 - Vehicle management system 
### Project Overview
````
This is Java program that manages different vehicles and their drivers. 
It has three types: car, Motorcycle, Truck.

The project uses:
inheritance(get common fields, methods from Vehicle), 
Abstraction(Vehicle is abstract class, other subclass writes its own engine), 
Association(one driver can be assigned to many vehicles).
````
### Class hierarchy
````
Vehicle - superclass abstract.
    Car - has doors and fuel type.
    Motorcycle - has a sidecar.
    Truck - has capacity and number of axles.
Driver - has name and license number.

Methods - Car, Motorcycle and Truck override startEngine() and stopEngine(). 
Each class print its own message.

Access modifier:
private - inside the same class.
protected - brand, year used in subclasses.
public - can be used from another class.
Default - showDriver() can be used only in the same package.
````
### Compile and run
````
cd src/main/java
javac *.java
java Main
````
### Screenshot uml
![UML diagram](docs/Screenshots/Vehicle_UML.png)
### Screenshot output
![Program output](docs/Screenshots/Output.png)


### Reflection
````
Inheritance made the design simpler. I wrote brand, year, displayInfo() only once in Vehicle, 
and all subclasses use them. Methods overriding helped me change the behaviour of each vehicle. 
In the loop, Java calls the correct method for each object.

One challenge was to understand access modifiers.Protected field can be used in subclasses, 
but a private field cannot. Default access works only inside one package. I also had a problem 
in the constructor, the attribute year outputs 0 because the parameter name had a typo. 
I fixed it, and the program showed correct year.
````
