package ies.puerto.es.mision1;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class Mision1Test {
    @Test
    void estructuraTest() throws Exception {
        assertTrue(java.lang.reflect.Modifier.isPublic(Motor.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Motor.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Motor.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Motor.class.getDeclaredField("velocidadMaxima").getModifiers()));
        assertEquals(int.class, Motor.class.getDeclaredField("velocidadMaxima").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Motor.class.getDeclaredField("velocidad").getModifiers()));
        assertEquals(int.class, Motor.class.getDeclaredField("velocidad").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Motor.class.getDeclaredField("identificador").getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPublic(Bateria.class.getModifiers()));
        assertTrue(java.lang.reflect.Modifier.isPrivate(Bateria.class.getDeclaredField("identificador").getModifiers()));
        assertEquals(String.class, Bateria.class.getDeclaredField("identificador").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Bateria.class.getDeclaredField("nombre").getModifiers()));
        assertEquals(String.class, Bateria.class.getDeclaredField("nombre").getType());
        assertTrue(java.lang.reflect.Modifier.isPrivate(Bateria.class.getDeclaredField("motor").getModifiers()));
        assertEquals(Motor.class, Bateria.class.getDeclaredField("motor").getType());
        assertTrue(java.lang.reflect.Modifier.isFinal(Bateria.class.getDeclaredField("identificador").getModifiers()));
        var metodoPrincipal = Mision1.class.getMethod("main", String[].class);
        assertTrue(java.lang.reflect.Modifier.isStatic(metodoPrincipal.getModifiers()));
        assertEquals(void.class, metodoPrincipal.getReturnType());
    }
    @Test
    void constructorDefectoTest() throws Exception {
        { Motor motor1 = new Motor(), motor2 = new Motor();
        assertNotNull(motor1.getIdentificador());
        assertFalse(motor1.getIdentificador().isBlank());
        assertNotEquals(motor1.getIdentificador(), motor2.getIdentificador());
        assertEquals(80, motor1.getVelocidadMaxima());
        assertEquals(0, motor1.getVelocidad()); } { Bateria kart1 = new Bateria(), kart2 = new Bateria();
        assertNotNull(kart1.getIdentificador());
        assertFalse(kart1.getIdentificador().isBlank());
        assertNotEquals(kart1.getIdentificador(), kart2.getIdentificador());
        assertEquals("Kart básico", kart1.getNombre());
        assertNotNull(kart1.getMotor());
        assertNotSame(kart1.getMotor(), kart2.getMotor()); } 
    }
    @Test
    void constructorCompletoTest() throws Exception {
        { Motor motor = new Motor("X", 80, 0);
        assertEquals("X", motor.getIdentificador());
        assertEquals(80, motor.getVelocidadMaxima());
        assertEquals(0, motor.getVelocidad()); } { Bateria kart = new Bateria("X", "Kart básico", new Motor());
        assertEquals("X", kart.getIdentificador());
        assertEquals("Kart básico", kart.getNombre()); } 
    }
    @Test
    void validacionTest() throws Exception {
        assertThrows(IllegalArgumentException.class, ()->new Motor(" "));
        assertThrows(IllegalArgumentException.class, ()->new Bateria(" "));
        assertThrows(IllegalArgumentException.class, ()->new Bateria().setNombre(" "));
        assertThrows(NullPointerException.class, ()->new Bateria("X", "Kart básico", null));
    }
    @Test
    void igualdadTest() throws Exception {
        { Motor motor1 = new Motor("X"), motor2 = new Motor("X");
        assertEquals(motor1, motor2);
        assertEquals(motor1.hashCode(), motor2.hashCode());
        assertNotEquals(motor1, new Motor("Y"));
        assertNotEquals(motor1, null);
        assertTrue(motor1.toString().contains("X")); } { Bateria kart1 = new Bateria("X"), kart2 = new Bateria("X");
        assertEquals(kart1, kart2);
        assertEquals(kart1.hashCode(), kart2.hashCode());
        assertNotEquals(kart1, new Bateria("Y"));
        assertNotEquals(kart1, null);
        assertTrue(kart1.toString().contains("X")); } 
    }
    @Test
    void mecanicaInicialTest() throws Exception {
        Motor motor = new Motor("M", 80, 0);
        motor.acelerar(90);
        assertEquals(80, motor.getVelocidad());
    }
    @Test
    void estadoTest() throws Exception {
        Motor motor = new Motor("M", 80, 20);
        motor.frenar(50);
        assertEquals(0, motor.getVelocidad());
    }
    @Test
    void limitesTest() throws Exception {
        Motor motor = new Motor("M", 80, 20);
        assertThrows(IllegalArgumentException.class, ()->motor.acelerar(-1));
        assertEquals(20, motor.getVelocidad());
    }
    @Test
    void colaboracionTest() throws Exception {
        Motor motor = new Motor("M", 80, 0);
        Bateria kart = new Bateria("K", "Rayo", motor);
        assertSame(motor, kart.getMotor());
        kart.acelerar(30);
        assertEquals(30, motor.getVelocidad());
    }
    @Test
    void integracionTest() throws Exception {
        Bateria kart = new Bateria();
        kart.acelerar(20);
        kart.frenar(5);
        assertEquals(15, kart.getMotor().getVelocidad());
    }
}
