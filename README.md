# Tarea 32 PSP  

# Dos webs que funcionan: 

![img_1.png](img_1.png)  

# Una web que no responde:  

![img_2.png](img_2.png)


### Declaración de uso de la IA:  

Claude me ha recomendado cambiar el cliente, asi me ha quedado:  

HttpClient cliente = HttpClient.newBuilder()
.connectTimeout(Duration.ofSeconds(3))
.followRedirects(HttpClient.Redirect.NORMAL)
.build();

Le he pedido que me genere las comparaciones:  
![img.png](img.png)  

Me generó tambien los enlaces:  

![img_3.png](img_3.png)

Le he pedido que me ayudase con las correcciones.