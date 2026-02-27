matriz = []
print("Ingresar los valores de la matriz 5x5")
for i in range(5):
    f = []
    for j in range(5):
        v = int(input(f"Entrada [{i}][{j}]: "))
        f.append(v)
    matriz.append(f)
print("\nLa matriz generada es: ")
for f in matriz:
    for Entrada in f:
        print(Entrada, end="\t")
    print()
