public class Cliente {
     private String nombre;
     private int id;
     private double saldo;
     
     void  setNombre(String nombre) {
         this.nombre = nombre;
     }
     
     String getNombre() {
          return this.nombre;
     }
     
     void setId(int id) {
          this.id = id;
     }
     
     int getId() {
          return this.id;
     }
     
     void setSaldo(double saldo) {
          this.saldo = saldo;
     }
     
     double getSaldo() {
          return this.saldo;
     }
     
}
