• Jackson expone todos los getters públicos como propiedades JSON
    → Por eso es que cuando se responde una petición, entonces se imprimen los
      getters.

• Los campos privados NO importan — sólo importan los getters

• Para booleanos, Jackson usa isXxx() además de getXxx()

• Jackson ignora getters anotados con @JsonIgnore

• Jackson permite cambiar el nombre de una propiedad con @JsonProperty

• Jackson ignora métodos estáticos

• Para evitar getters, puedes decirle a Jackson que use sólo campos
    → @JsonAutoDetect(fieldVisibility = JsonAutoDetect.Visibility.ANY,
        getterVisibility = JsonAutoDetect.Visibility.NONE)