
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Type;
import com.google.gson.reflect.TypeToken;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Administrator
 */
public class Main {
    
    public static List<Doctor>listaDoctores= new ArrayList<>();
    public static List<Paciente>listaPacientes= new ArrayList<>();
    public static List<Cita>listaCitas= new ArrayList<>();
    
    public static void main(String [] args){
        
        Scanner scanner =new Scanner(System.in);
        String usuario,contrasena;
        System.out.println("Bienvenidos al consultorio Medika");
        System.out.println("Introduce tus credenciales");
        System.out.println("usuario:");
        usuario=scanner.nextLine();
        System.out.println("contrasena:");
        contrasena=scanner.nextLine();
        boolean esUsuarioValido=validarCredenciales(usuario, contrasena);
        if(esUsuarioValido==true){
            cargarBaseDatos();
            menu();
        }
    }
     static boolean validarCredenciales(String usuario, String contrasena){
     
         if(usuario.equals("admin")&& contrasena.equals("1234")){
         System.out.println("El usuario es correcto");
         return true;
         }
         System.out.println("Usuario incorrecto");
         return false;
     }    
     static void altaMedico(){
     Scanner scanner = new Scanner(System.in);
     Doctor doctor = new Doctor();
     System.out.println("ID del doctor:");
     doctor.id= scanner.nextLine();
     System.out.println("Dame el nombre:");
     doctor.nombre= scanner.nextLine();
     System.out.println("Dame la especialidad:");
     doctor.especialidad= scanner.nextLine();
     listaDoctores.add(doctor);
     }
     
     static void altaPaciente(){
         Scanner scanner = new Scanner(System.in);
         Paciente paciente= new Paciente();
         System.out.println("ID del paciente:");
         paciente.id= scanner.nextLine();
         System.out.println("Nombre del paciente:");
         paciente.nombre= scanner.nextLine();
         listaPacientes.add(paciente);
         
     }
     
     static void altaCita(){
         Scanner scanner= new Scanner (System.in);
         Cita cita = new Cita();
         
         System.out.println("ID de la cita:");
         cita.id= scanner.nextLine();
         System.out.println("Fecha y Hora de la cita (Ej: 2025-09-29 13:00):");
         cita.fechaHora= scanner.nextLine();
         System.out.println("Motivo de la cita:");
         cita.motivo= scanner.nextLine();
         
         //Mostrar doctores disponibles
         System.out.println("Seleccione el ID del doctor:");
         for (Doctor doctor: listaDoctores){
             System.out.println("-"+doctor.id + "|"+ doctor.nombre+"("+doctor.especialidad+")");
         }
         String idDoctor= scanner.nextLine();
         Doctor doctorSeleccionado = null;
         for (Doctor d : listaDoctores){
             if (d.id.equals(idDoctor)){
                 doctorSeleccionado = d;
                 break;
             }
         }
         if(doctorSeleccionado== null){
             System.out.println("Doctor no encontrado");
             return;
         }
         //Mostrar pacientes
         System.out.println("Seleccione el ID del paciente:");
         for (Paciente paciente: listaPacientes){
             System.out.println("-" +paciente.id + "|"+ paciente.nombre);
         }
         String idPaciente= scanner.nextLine();
         Paciente pacienteSeleccionado= null;
         for (Paciente p: listaPacientes){
             if(p.id.equals(idPaciente)){
                 pacienteSeleccionado= p;
                 break;
             }
         }
         if(pacienteSeleccionado== null){
             System.out.println("Paciente no encontrado");
             return;
         }
         
         //Asignar doctor y paciente a la cita
         cita.doctor= doctorSeleccionado;
         cita.paciente= pacienteSeleccionado;
         listaCitas.add(cita);
         System.out.println("Cita registrada correctamente.");
     }
     
     static void verDoctores(){
         System.out.println("Lista doctores");
         for (Doctor doctor: listaDoctores){
             System.out.println("ID:"+doctor.id);
             System.out.println("Nombre:"+doctor.nombre);
             System.out.println("Especialidad:"+doctor.especialidad);
             System.out.println(".......");
         }
     }
     
     static void guardar(){
         String json = new Gson().toJson(listaDoctores);
         System.out.println(json);
         try{
             FileWriter writer= new FileWriter("listaDoctores.json");
             writer.write(json);
             writer.close();
             System.out.println("Doctores");
         }catch (IOException e){
             System.out.println("Ocurrio un error:" + e.getMessage());
         }
         
     }
     static void verPacientes(){
         System.out.println("Lista de Pacientes:");
         for (Paciente paciente: listaPacientes){
             System.out.println("ID:"+paciente.id);
             System.out.println("Nombre:"+paciente.nombre);
             System.out.println(".......");
         }
     }
     
     static void verCitas(){
         System.out.println("Lista de citas:");
         for (Cita cita: listaCitas){
             System.out.println("ID:"+cita.id);
             System.out.println("Fecha y Hora:"+cita.fechaHora);
             System.out.println("Motivo:"+cita.motivo);
             System.out.println("Doctor:"+cita.doctor.nombre+"("+cita.doctor.especialidad+")");
             System.out.println("Paciente:"+cita.paciente.nombre);
             System.out.println(".......");
         }
     }
             
     static void menu(){
         Scanner scanner =new Scanner(System.in);
         Integer opcion = 0;
         while(opcion !=8){
         System.out.println("1. Dar de alta medico");
         System.out.println("2. Dar de alta paciente");
         System.out.println("3. Dar de alta cita");
         System.out.println("4. Ver Medicos");
         System.out.println("5. Ver Pacientes");
         System.out.println("6. Ver Citas");
         System.out.println("7. Guardar");
         System.out.println("8. Salir");
         System.out.println("Escribe una opcion:");
         opcion = scanner.nextInt();
         switch (opcion){
             case 1:
                 altaMedico();
                 break;
             case 2:
                 altaPaciente();
                 break;
             case 3:
                 altaCita();
                 break;
             case 4:
                 verDoctores();
                 break;
             case 5:
                 verPacientes();
                 break;
             case 6:
                 verCitas();
                 break;
             case 7:
                 guardar();
                 break;
             default:
                 opcion = 8;
         }}
     }
     public static void cargarBaseDatos(){
         try{
         BufferedReader br= new BufferedReader(new FileReader("listaDoctores.json"));
         String linea;
         while((linea= br.readLine())!=null){
             System.out.println(linea);
             Type listType= new TypeToken<List<Doctor>>(){
             }.getType();
             Gson gson = new Gson();
             
             //Convertir el JSON a lista de objetos
             listaDoctores = gson.fromJson(linea, listType);
         }
         }catch (IOException e){
            e.printStackTrace();
    }
}
}
        