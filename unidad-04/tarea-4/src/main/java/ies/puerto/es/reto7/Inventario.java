package ies.puerto.es.reto7;

import java.util.Arrays;
import java.util.Objects;
import java.util.UUID;

// TODO: Documenta esta clase con JavaDoc.
public class Inventario {
    private final String identificador;
    private Objeto[] elementos;

    // TODO: Implementar y documentar.
    public Inventario() {
        this.identificador = UUID.randomUUID().toString();
        this.elementos = new Objeto[3];
    }

    // TODO: Implementar y documentar.
    public Inventario(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        this.elementos = new Objeto[3];
    }

    // TODO: Implementar y documentar.
    public Inventario(String identificador, Objeto[] elementos) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        this.identificador = identificador;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos [i] == null) {
                continue;
            }
            for (int j = i + 1; j < elementos.length ; j++) {
                if (elementos[i].equals(elementos[j])) {
                    throw new IllegalArgumentException();
                }
            }
        }
        this.elementos = elementos.clone();
    }

    // TODO: Implementar y documentar.
    public String getIdentificador() {
        return identificador;
    }

    // TODO: Implementar y documentar.
    public Objeto[] getElementos() {
        return elementos.clone();
    }

    // TODO: Implementar y documentar.
    public boolean agregar(Objeto objeto) {
        if (objeto == null) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            int contador = 0;
            if (objeto.equals(elementos[i])){
                return false;
            }
            if (elementos[i] == null) {
                contador++;
            }
            if (contador == elementos.length) {
                return false;
            }
        }
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] == null) {
                elementos[i] = objeto;
                return true;
            }
        }
        return false;
    }

    // TODO: Implementar y documentar.
    public Objeto buscar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (Objects.equals(identificador, elementos[i].getIdentificador())) {
                return elementos[i];
            }
        }
        return null;
    }

    // TODO: Implementar y documentar.
    public boolean eliminar(String identificador) {
        if (identificador == null || identificador.isBlank()) {
            throw new IllegalArgumentException();
        }
        for (int i = 0; i < elementos.length; i++) {
            if (Objects.equals(identificador, elementos[i].getIdentificador())) {
                elementos[i] = null;
                return true;
            }
        }
        return false;
    }

    // TODO: Implementar y documentar.
    public int contar() {
        int contador = 0;
        for (int i = 0; i < elementos.length; i++) {
            if (elementos[i] != null) {
                contador++;
            }
        }
        return contador;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Inventario that = (Inventario) object;
        return Objects.equals(identificador, that.identificador);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(identificador);
    }

    @Override
    public String toString() {
        return "Inventario{" +
                "identificador='" + identificador + '\'' +
                ", elementos=" + Arrays.toString(elementos) +
                '}';
    }
}
