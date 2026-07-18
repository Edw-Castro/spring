## Diferentes formas de @Autowired

#### La forma clásica:

`@Autowired`
`private ProductReository repository;`

### Forma de setter

Aquí se no se usa el el @Autowired en la variable
`private ProductReository repository;` 

Pero @Autowired sí se se debe usar en el set
`@Autowired`
`public void setRepository(ProductReository repository)`
`{`
    ` this.repository = repository;`
`}`

#### Nota   
cuando lo que se usa para instancia es directamente el constrcutor,
no se necesita @Autowired, es decir cuando se hace esto:
`public ProductServiceImpl(ProductReository repository) `
    `{`
        `   this.repository = repository;`
    `}`

### Nota Final

Lo anterior funciona para todas las clases, repository solo fue
la clase elegida pra ejemplo, pero también sirve esto en service.