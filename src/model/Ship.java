package src.model;

public class Ship {
    public double x, y, vx = 0, vy = 0;   // posición (x,y) y velocidad (vx,vy)
    public double angle = -Math.PI / 2;    // ángulo de rotación (apunta arriba inicialmente)
    public final double size = 14;         // tamaño visual de la nave
    private final int worldWidth;
    private final int worldHeight;
    private final double friction = 0.98;  // fricción para reducir velocidad gradualmente
    private final double maxSpeed = 8.0;   // velocidad máxima
    
    // Flags para controlar teclas presionadas
    public boolean rotatingLeft = false;
    public boolean rotatingRight = false;
    public boolean thrusting = false;

    // Constructor: inicializa la nave en una posición dada
    public Ship(double x, double y, int worldWidth, int worldHeight) {
        this.x = x;
        this.y = y;
        this.worldWidth = worldWidth;
        this.worldHeight = worldHeight;
    }

    // Método para rotar la nave
    public void rotate(double deltaAngle) {
        angle += deltaAngle;
    }

    // Método para acelerar en la dirección actual
    public void thrust(double acceleration) {
        vx += Math.cos(angle) * acceleration;
        vy += Math.sin(angle) * acceleration;
        
        // Limitar velocidad máxima
        double speed = Math.hypot(vx, vy);
        if (speed > maxSpeed) {
            vx = (vx / speed) * maxSpeed;
            vy = (vy / speed) * maxSpeed;
        }
    }

    // Método que actualiza la posición de la nave según su velocidad
    public void update() {
        // Aplicar rotación si las teclas están presionadas
        if (rotatingLeft) rotate(-0.1);
        if (rotatingRight) rotate(0.1);
        
        // Aplicar aceleración si la tecla está presionada
        if (thrusting) thrust(0.2);
        
        // Aplicar fricción
        vx *= friction;
        vy *= friction;
        
        // Actualizar posición
        x += vx;
        y += vy;
        
        // Wrap around (efecto Asteroids clásico)
        if (x < 0) x = worldWidth;
        if (x > worldWidth) x = 0;
        if (y < 0) y = worldHeight;
        if (y > worldHeight) y = 0;
    }
    
}

