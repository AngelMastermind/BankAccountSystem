Algoritmo BancoCuentas
	
    // Variables
    Definir cuenta Como Caracter
    Definir tipoCuenta, nombre, opcion, op Como Cadena
    Definir monto, saldo Como Real
	
    Escribir "BANCO"
	
    // Crear la cuenta
    Repetir
        Escribir Sin Saltar "1. Ahorros  2. Corriente  Elige: "
        Leer opcion
        Escribir Sin Saltar "Tu nombre: "
        Leer nombre
		
        Si opcion = "1" Entonces
            tipoCuenta <- "AHORROS"
            saldo <- 0
            Escribir "Cuenta de Ahorros creada para ", nombre
            Escribir "Saldo inicial: $0"
            Escribir ""
        Sino
            Si opcion = "2" Entonces
                tipoCuenta <- "CORRIENTE"
                saldo <- 0
                Escribir "Cuenta Corriente creada para ", nombre
                Escribir "Saldo inicial: $0 (sobregiro permitido hasta $500)"
                Escribir ""
            Sino
                Escribir "Elige 1 o 2"
            FinSi
        FinSi
    Hasta Que opcion = "1" O opcion = "2"
	
    // Menú principal
    Repetir
        Escribir "Saldo: $", saldo
        Escribir "1. Depositar"
        Escribir "2. Retirar"
        Escribir "3. Salir"
        Escribir Sin Saltar "Opcion: "
        Leer op
		
        Si op = "1" Entonces
            Escribir Sin Saltar "Monto: "
            Leer monto
			
            Si monto > 0 Entonces
                Si tipoCuenta = "AHORROS" Entonces
                    saldo <- saldo + monto + (monto * 0.05)
                    Escribir "Interes aplicado"
                Sino
                    saldo <- saldo + monto
                FinSi
            Sino
                Escribir "Monto debe ser mayor a 0"
            FinSi
			
        Sino
            Si op = "2" Entonces
                Escribir Sin Saltar "Monto: "
                Leer monto
				
                Si monto > 0 Entonces
                    Si tipoCuenta = "AHORROS" Entonces
                        Si saldo >= monto Entonces
                            saldo <- saldo - monto
                        Sino
                            Escribir "No hay saldo"
                        FinSi
                    Sino
                        Si saldo - monto >= -500 Entonces
                            saldo <- saldo - monto
                            Si saldo < 0 Entonces
                                Escribir "Estas en sobregiro"
                            FinSi
                        Sino
                            Escribir "Limite de sobregiro"
                        FinSi
                    FinSi
                Sino
                    Escribir "Monto debe ser mayor a 0"
                FinSi
				
            Sino
                Si op = "3" Entonces
                    Escribir "Chau ", nombre
                Sino
                    Escribir "Opcion no valida"
                FinSi
            FinSi
        FinSi
		
    Hasta Que op = "3"
	
FinAlgoritmo