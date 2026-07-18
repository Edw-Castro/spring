# 🔹 Resumen: @RequestScope vs @SessionScope

En Spring, ambos scopes sirven para manejar **estado temporal**, pero con **alcances distintos**.

---

## 1️⃣ @RequestScope

**Qué hace:**  
- Crea un **bean que vive durante toda la petición HTTP**.  
- Se destruye automáticamente al finalizar la petición.  
- Se comparte entre servicios y capas internas durante ese request.

**Cuándo usarlo:**  
- Guardar información temporal de la petición que varios servicios necesitan, por ejemplo:  
  - Usuario autenticado  
  - Tenant o multi-tenant  
  - Correlation ID para logs  
  - Idioma detectado

**Ejemplo:**
```java
@Component
@RequestScope
public class CurrentUser {
    private User user;
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
}

// Filtro que inicializa el bean
@Component
public class AuthenticationFilter implements Filter {
    @Autowired
    private CurrentUser currentUser;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) {
        User user = decodeToken(((HttpServletRequest) request).getHeader("Authorization"));
        currentUser.setUser(user);
        chain.doFilter(request, response);
    }
}

// Servicio que accede al usuario sin pasarlo como parámetro
@Service
class OrderService {
    @Autowired
    private CurrentUser currentUser;

    public void createOrder(Order order) {
        User user = currentUser.getUser();
        // lógica de creación de pedido
    }
}
