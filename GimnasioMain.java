import java.util.ArrayList;

// Clase base Persona
class Persona {
    protected String nombre;
    protected String apellido;
    
    // Constructor
    public Persona(String nombre, String apellido) {
        this.nombre = nombre;
        this.apellido = apellido;
    }
    
    // Métodos get y set
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }
    
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}

// Clase Miembro que hereda de Persona
class Miembro extends Persona {
    private int numeroMembresia;
    private String tipoMembresia;
    private boolean activo;
    private ArrayList<Rutina> rutinas;
    private Entrenador miEntrenador;
    
    // Constructor
    public Miembro(String nombre, String apellido, int numeroMembresia, String tipoMembresia) {
        super(nombre, apellido); // llama al constructor de Persona
        this.numeroMembresia = numeroMembresia;
        this.tipoMembresia = tipoMembresia;
        this.activo = true;
        this.rutinas = new ArrayList<Rutina>();
    }
    
    // Métodos get y set
    public int getNumeroMembresia() {
        return numeroMembresia;
    }
    
    public void setNumeroMembresia(int numeroMembresia) {
        this.numeroMembresia = numeroMembresia;
    }
    
    public String getTipoMembresia() {
        return tipoMembresia;
    }
    
    public void setTipoMembresia(String tipoMembresia) {
        this.tipoMembresia = tipoMembresia;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public ArrayList<Rutina> getRutinas() {
        return rutinas;
    }
    
    public Entrenador getMiEntrenador() {
        return miEntrenador;
    }
    
    public void setMiEntrenador(Entrenador entrenador) {
        this.miEntrenador = entrenador;
    }
    
    // Método para agregar una rutina
    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }
    
    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Miembro #" + numeroMembresia + ": " + getNombreCompleto());
        System.out.println("Tipo de membresía: " + tipoMembresia);
        System.out.println("Estado: " + (activo ? "Activo" : "Inactivo"));
        if (miEntrenador != null) {
            System.out.println("Entrenador: " + miEntrenador.getNombreCompleto());
        }
        System.out.println("Rutinas asignadas: " + rutinas.size());
    }
}

// Clase Entrenador que hereda de Persona
class Entrenador extends Persona {
    private String especialidad;
    private ArrayList<Miembro> misAlumnos;
    private ArrayList<Rutina> rutinasCreadas;
    
    // Constructor
    public Entrenador(String nombre, String apellido, String especialidad) {
        super(nombre, apellido);
        this.especialidad = especialidad;
        this.misAlumnos = new ArrayList<Miembro>();
        this.rutinasCreadas = new ArrayList<Rutina>();
    }
    
    // Métodos get y set
    public String getEspecialidad() {
        return especialidad;
    }
    
    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }
    
    public ArrayList<Miembro> getMisAlumnos() {
        return misAlumnos;
    }
    
    public ArrayList<Rutina> getRutinasCreadas() {
        return rutinasCreadas;
    }
    
    // Método para asignar un alumno
    public void asignarAlumno(Miembro miembro) {
        misAlumnos.add(miembro);
        miembro.setMiEntrenador(this);
    }
    
    // Método para crear una rutina
    public void crearRutina(Rutina rutina) {
        rutinasCreadas.add(rutina);
    }
    
    // Método para contar alumnos
    public int contarAlumnos() {
        return misAlumnos.size();
    }
    
    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Entrenador: " + getNombreCompleto());
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Número de alumnos: " + misAlumnos.size());
        System.out.println("Rutinas creadas: " + rutinasCreadas.size());
    }
}

// Clase Rutina
class Rutina {
    private String nombre;
    private String descripcion;
    private String nivel;
    private boolean activa;
    private ArrayList<Ejercicio> ejercicios;
    private ArrayList<Miembro> practicantes;
    private Entrenador creador;
    
    // Constructor
    public Rutina(String nombre, String descripcion, String nivel, Entrenador creador) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.activa = true;
        this.ejercicios = new ArrayList<Ejercicio>();
        this.practicantes = new ArrayList<Miembro>();
        this.creador = creador;
    }
    
    // Métodos get y set
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getNivel() {
        return nivel;
    }
    
    public void setNivel(String nivel) {
        this.nivel = nivel;
    }
    
    public boolean isActiva() {
        return activa;
    }
    
    public void setActiva(boolean activa) {
        this.activa = activa;
    }
    
    public ArrayList<Ejercicio> getEjercicios() {
        return ejercicios;
    }
    
    public ArrayList<Miembro> getPracticantes() {
        return practicantes;
    }
    
    public Entrenador getCreador() {
        return creador;
    }
    
    // Método para agregar ejercicio
    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
    }
    
    // Método para asignar practicante
    public void asignarPracticante(Miembro miembro) {
        practicantes.add(miembro);
        miembro.agregarRutina(this);
    }
    
    // Método para contar practicantes
    public int contarPracticantes() {
        return practicantes.size();
    }
    
    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Rutina: " + nombre);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Nivel: " + nivel);
        System.out.println("Estado: " + (activa ? "Activa" : "Inactiva"));
        System.out.println("Creador: " + creador.getNombreCompleto());
        System.out.println("Practicantes: " + practicantes.size());
        System.out.println("Ejercicios: " + ejercicios.size());
    }
}

// Clase Ejercicio
class Ejercicio {
    private String nombre;
    private String descripcion;
    private String grupoMuscular;
    private int series;
    private int repeticiones;
    
    // Constructor
    public Ejercicio(String nombre, String descripcion, String grupoMuscular, int series, int repeticiones) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.grupoMuscular = grupoMuscular;
        this.series = series;
        this.repeticiones = repeticiones;
    }
    
    // Métodos get y set
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getDescripcion() {
        return descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    public String getGrupoMuscular() {
        return grupoMuscular;
    }
    
    public void setGrupoMuscular(String grupoMuscular) {
        this.grupoMuscular = grupoMuscular;
    }
    
    public int getSeries() {
        return series;
    }
    
    public void setSeries(int series) {
        this.series = series;
    }
    
    public int getRepeticiones() {
        return repeticiones;
    }
    
    public void setRepeticiones(int repeticiones) {
        this.repeticiones = repeticiones;
    }
    
    // Método para mostrar información
    public void mostrarInfo() {
        System.out.println("Ejercicio: " + nombre);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Grupo muscular: " + grupoMuscular);
        System.out.println("Series: " + series + " x " + repeticiones + " repeticiones");
    }
}

// Clase principal del sistema
class SistemaGimnasio {
    private ArrayList<Miembro> listaMiembros;
    private ArrayList<Entrenador> listaEntrenadores;
    private ArrayList<Rutina> listaRutinas;
    private ArrayList<Ejercicio> listaEjercicios;
    
    // Constructor
    public SistemaGimnasio() {
        listaMiembros = new ArrayList<Miembro>();
        listaEntrenadores = new ArrayList<Entrenador>();
        listaRutinas = new ArrayList<Rutina>();
        listaEjercicios = new ArrayList<Ejercicio>();
    }
    
    // Método para registrar miembro
    public void registrarMiembro(Miembro miembro) {
        listaMiembros.add(miembro);
        System.out.println("Miembro registrado: " + miembro.getNombreCompleto());
    }
    
    // Método para registrar entrenador
    public void registrarEntrenador(Entrenador entrenador) {
        listaEntrenadores.add(entrenador);
        System.out.println("Entrenador registrado: " + entrenador.getNombreCompleto());
    }
    
    // Método para crear rutina
    public void crearRutina(Rutina rutina) {
        listaRutinas.add(rutina);
        rutina.getCreador().crearRutina(rutina);
        System.out.println("Rutina creada: " + rutina.getNombre());
    }
    
    // Método para registrar ejercicio
    public void registrarEjercicio(Ejercicio ejercicio) {
        listaEjercicios.add(ejercicio);
        System.out.println("Ejercicio registrado: " + ejercicio.getNombre());
    }
    
    // Método para buscar miembro por número
    public Miembro buscarMiembro(int numeroMembresia) {
        for (int i = 0; i < listaMiembros.size(); i++) {
            Miembro miembro = listaMiembros.get(i);
            if (miembro.getNumeroMembresia() == numeroMembresia) {
                return miembro;
            }
        }
        return null; // no encontrado
    }
    
    // Método para buscar entrenador por nombre
    public Entrenador buscarEntrenador(String nombre, String apellido) {
        for (int i = 0; i < listaEntrenadores.size(); i++) {
            Entrenador entrenador = listaEntrenadores.get(i);
            if (entrenador.getNombre().equals(nombre) && entrenador.getApellido().equals(apellido)) {
                return entrenador;
            }
        }
        return null; // no encontrado
    }
    
    // Método para buscar rutina por nombre
    public Rutina buscarRutina(String nombre) {
        for (int i = 0; i < listaRutinas.size(); i++) {
            Rutina rutina = listaRutinas.get(i);
            if (rutina.getNombre().equals(nombre)) {
                return rutina;
            }
        }
        return null; // no encontrado
    }
    
    // Método para asignar entrenador a miembro
    public void asignarEntrenadorAMiembro(int numeroMembresia, String nombreEntrenador, String apellidoEntrenador) {
        Miembro miembro = buscarMiembro(numeroMembresia);
        Entrenador entrenador = buscarEntrenador(nombreEntrenador, apellidoEntrenador);
        
        if (miembro != null && entrenador != null) {
            entrenador.asignarAlumno(miembro);
            System.out.println("Entrenador " + entrenador.getNombreCompleto() + " asignado a " + miembro.getNombreCompleto());
        } else {
            System.out.println("No se pudo hacer la asignación. Verifique los datos.");
        }
    }
    
    // Método para asignar rutina a miembro
    public void asignarRutinaAMiembro(int numeroMembresia, String nombreRutina) {
        Miembro miembro = buscarMiembro(numeroMembresia);
        Rutina rutina = buscarRutina(nombreRutina);
        
        if (miembro != null && rutina != null && rutina.isActiva()) {
            rutina.asignarPracticante(miembro);
            System.out.println("Rutina '" + rutina.getNombre() + "' asignada a " + miembro.getNombreCompleto());
        } else {
            System.out.println("No se pudo asignar la rutina. Verifique los datos.");
        }
    }
    
    // REPORTE 1: Rutina con más practicantes
    public void mostrarRutinaConMasPracticantes() {
        if (listaRutinas.size() == 0) {
            System.out.println("No hay rutinas registradas.");
            return;
        }
        
        Rutina rutinaPopular = null;
        int maxPracticantes = 0;
        
        for (int i = 0; i < listaRutinas.size(); i++) {
            Rutina rutina = listaRutinas.get(i);
            if (rutina.isActiva() && rutina.contarPracticantes() > maxPracticantes) {
                maxPracticantes = rutina.contarPracticantes();
                rutinaPopular = rutina;
            }
        }
        
        System.out.println("\n=== RUTINA MÁS POPULAR ===");
        if (rutinaPopular != null) {
            rutinaPopular.mostrarInfo();
        } else {
            System.out.println("No hay rutinas activas.");
        }
    }
    
    // REPORTE 2: Total de rutinas activas
    public void mostrarRutinasActivas() {
        int contador = 0;
        
        System.out.println("\n=== RUTINAS ACTIVAS ===");
        for (int i = 0; i < listaRutinas.size(); i++) {
            Rutina rutina = listaRutinas.get(i);
            if (rutina.isActiva()) {
                contador++;
                System.out.println(contador + ". " + rutina.getNombre() + " - Practicantes: " + rutina.contarPracticantes());
            }
        }
        
        System.out.println("Total de rutinas activas: " + contador);
    }
    
    // REPORTE 3: Entrenador con más alumnos
    public void mostrarEntrenadorConMasAlumnos() {
        if (listaEntrenadores.size() == 0) {
            System.out.println("No hay entrenadores registrados.");
            return;
        }
        
        Entrenador entrenadorPopular = null;
        int maxAlumnos = 0;
        
        for (int i = 0; i < listaEntrenadores.size(); i++) {
            Entrenador entrenador = listaEntrenadores.get(i);
            if (entrenador.contarAlumnos() > maxAlumnos) {
                maxAlumnos = entrenador.contarAlumnos();
                entrenadorPopular = entrenador;
            }
        }
        
        System.out.println("\n=== ENTRENADOR CON MÁS ALUMNOS ===");
        if (entrenadorPopular != null) {
            entrenadorPopular.mostrarInfo();
            System.out.println("Sus alumnos:");
            ArrayList<Miembro> alumnos = entrenadorPopular.getMisAlumnos();
            for (int i = 0; i < alumnos.size(); i++) {
                System.out.println("  - " + alumnos.get(i).getNombreCompleto());
            }
        }
    }
    
    // Método para mostrar estadísticas generales
    public void mostrarEstadisticas() {
        System.out.println("\n=== ESTADÍSTICAS GENERALES ===");
        System.out.println("Total de miembros: " + listaMiembros.size());
        System.out.println("Total de entrenadores: " + listaEntrenadores.size());
        System.out.println("Total de rutinas: " + listaRutinas.size());
        System.out.println("Total de ejercicios: " + listaEjercicios.size());
        
        // Contar miembros activos
        int miembrosActivos = 0;
        for (int i = 0; i < listaMiembros.size(); i++) {
            if (listaMiembros.get(i).isActivo()) {
                miembrosActivos++;
            }
        }
        System.out.println("Miembros activos: " + miembrosActivos);
        
        // Contar rutinas activas
        int rutinasActivas = 0;
        for (int i = 0; i < listaRutinas.size(); i++) {
            if (listaRutinas.get(i).isActiva()) {
                rutinasActivas++;
            }
        }
        System.out.println("Rutinas activas: " + rutinasActivas);
    }
}

// Clase principal para probar el sistema
class GimnasioMain {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GIMNASIO ===");
        System.out.println("Creado por un estudiante de POO\n");
        
        // Crear el sistema
        SistemaGimnasio sistema = new SistemaGimnasio();
        
        // Crear entrenadores
        Entrenador entrenador1 = new Entrenador("Carlos", "Rodriguez", "Musculación");
        Entrenador entrenador2 = new Entrenador("Ana", "Martinez", "Cardio");
        Entrenador entrenador3 = new Entrenador("Luis", "Garcia", "Funcional");
        
        // Registrar entrenadores
        sistema.registrarEntrenador(entrenador1);
        sistema.registrarEntrenador(entrenador2);
        sistema.registrarEntrenador(entrenador3);
        
        // Crear ejercicios
        Ejercicio ejercicio1 = new Ejercicio("Press de banca", "Para pectorales", "Pecho", 4, 12);
        Ejercicio ejercicio2 = new Ejercicio("Sentadillas", "Para piernas", "Piernas", 3, 15);
        Ejercicio ejercicio3 = new Ejercicio("Dominadas", "Para espalda", "Espalda", 3, 10);
        
        // Registrar ejercicios
        sistema.registrarEjercicio(ejercicio1);
        sistema.registrarEjercicio(ejercicio2);
        sistema.registrarEjercicio(ejercicio3);
        
        // Crear rutinas
        Rutina rutina1 = new Rutina("Fuerza Básica", "Rutina de fuerza para principiantes", "Principiante", entrenador1);
        Rutina rutina2 = new Rutina("Cardio Intenso", "Rutina de cardio", "Intermedio", entrenador2);
        Rutina rutina3 = new Rutina("Funcional", "Ejercicios funcionales", "Avanzado", entrenador3);
        
        // Agregar ejercicios a rutinas
        rutina1.agregarEjercicio(ejercicio1);
        rutina1.agregarEjercicio(ejercicio2);
        rutina2.agregarEjercicio(ejercicio3);
        
        // Crear rutinas en el sistema
        sistema.crearRutina(rutina1);
        sistema.crearRutina(rutina2);
        sistema.crearRutina(rutina3);
        
        // Crear miembros
        Miembro miembro1 = new Miembro("Juan", "Perez", 1001, "Premium");
        Miembro miembro2 = new Miembro("Maria", "Garcia", 1002, "Básica");
        Miembro miembro3 = new Miembro("Pedro", "Lopez", 1003, "Premium");
        Miembro miembro4 = new Miembro("Sofia", "Martinez", 1004, "Básica");
        
        // Registrar miembros
        sistema.registrarMiembro(miembro1);
        sistema.registrarMiembro(miembro2);
        sistema.registrarMiembro(miembro3);
        sistema.registrarMiembro(miembro4);
        
        // Asignar entrenadores a miembros
        sistema.asignarEntrenadorAMiembro(1001, "Carlos", "Rodriguez");
        sistema.asignarEntrenadorAMiembro(1002, "Carlos", "Rodriguez");
        sistema.asignarEntrenadorAMiembro(1003, "Ana", "Martinez");
        sistema.asignarEntrenadorAMiembro(1004, "Luis", "Garcia");
        
        // Asignar rutinas a miembros
        sistema.asignarRutinaAMiembro(1001, "Fuerza Básica");
        sistema.asignarRutinaAMiembro(1002, "Fuerza Básica");
        sistema.asignarRutinaAMiembro(1003, "Cardio Intenso");
        sistema.asignarRutinaAMiembro(1004, "Funcional");
        
        // Asignar una rutina más popular
        sistema.asignarRutinaAMiembro(1003, "Fuerza Básica"); // Ahora "Fuerza Básica" tendrá 3 practicantes
        
        // Mostrar reportes
        sistema.mostrarEstadisticas();
        sistema.mostrarRutinaConMasPracticantes();
        sistema.mostrarRutinasActivas();
        sistema.mostrarEntrenadorConMasAlumnos();
        
        System.out.println("\n=== FIN DEL PROGRAMA ===");
    }
}