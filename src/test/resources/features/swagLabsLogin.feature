#language:es

Característica: Validar el flujo de autenticación

  Esquema del escenario: Prueba de autenticación correcta
    Dado que el usuario ingresa a la pagina de Swag Labs
    Cuando intenta completar la autenticacion
      | usuario   | contrasena   |
      | <usuario> | <contrasena> |
    Entonces se valida el <mensaje> en la pagina de inicio
    Ejemplos:
      | usuario       | contrasena   | mensaje  |
      | standard_user | secret_sauce | Products |


  Esquema del escenario: Prueba de autenticación incorrecta
    Dado que el usuario ingresa a la pagina de Swag Labs
    Cuando intenta completar la autenticacion
      | usuario   | contrasena   |
      | <usuario> | <contrasena> |
    Entonces se valida el <mensaje> al intentar autenticarse
    Ejemplos:
      | usuario         | contrasena   | mensaje                               |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out. |