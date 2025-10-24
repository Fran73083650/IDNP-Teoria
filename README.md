Integrantes:
-Hanccoccallo Achircana, Frank Duks
-Chancuaña Alvis Klismann

Link GitHub: https://github.com/Fran73083650/IDNP-Teoria

Explicacion:
¿Por qué NO hace scrolling y cómo detecta Compose los cambios?
Lo que ocurre para que NO se haga scrolling está en el parámetro key = { it.id } dentro del LazyColumn. Cuando Compose detecta que la variable cursos cambió, en vez de redibujar toda la lista ciegamente, compara cada item usando su key (el ID). Compose revisa: "El item con key=1 sigue siendo el mismo objeto en memoria (misma referencia) ✓ no lo redibujo, el item con key=2 igual ✓, el item con key=3... ¡este es un objeto DIFERENTE en memoria! (porque .copy() creó uno nuevo) entonces SOLO redibujo este item, el key=4 y key=5 son los mismos ✓". Como solo redibuja el item específico que cambió y todos los demás permanecen intactos en sus posiciones originales, el scroll NO se mueve en absoluto. Si NO usaras el key, Compose pensaría que toda la lista es nueva y la redibujaría completamente desde cero, lo que causaría que el scroll saltara a posiciones impredecibles. El key le dice a Compose "identifica cada item por su ID, no por su posición en la lista", lo que permite actualizaciones quirúrgicas sin perturbar la experiencia del usuario.
