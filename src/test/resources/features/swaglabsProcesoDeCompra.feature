#language:es

  Característica: Validar el proceso de compras

    Antecedentes:
      Dado que el usuario ingresa a la pagina de Swag Labs
      Cuando se registra correctamente con sus credenciales
        | usuario       | contrasena   |
        | standard_user | secret_sauce |

    Escenario: Completar proceso de compra
      Dado que el usuario agrega los productos al carrito
      Cuando Termina el proceso de compra
        | nombre | apellido | codigoPostal |
        | Carlos | Castro   | 0007         |
      Entonces Deberia ver el mensaje Thank you for your order