/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dtos;

import java.util.Calendar;

/**
 *
 * @author Hp
 */
public class ProfileDTO {
    String nombre;
    String apellidoPaterno;
    String apellidoMaterno;
    Calendar fechaNacimiento;
    String foto;
    String email;
    String genero;
    String pais;
    String telefono;
    String celular;
    String doreccion;
    int edad;

    public ProfileDTO() {
    }

    public ProfileDTO(String nombre, String apellidoPaterno, String apellidoMaterno, Calendar fechaNacimiento, String foto, String email, String genero, String pais, String telefono, String celular, String doreccion, int edad) {
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.apellidoMaterno = apellidoMaterno;
        this.fechaNacimiento = fechaNacimiento;
        this.foto = foto;
        this.email = email;
        this.genero = genero;
        this.pais = pais;
        this.telefono = telefono;
        this.celular = celular;
        this.doreccion = doreccion;
        this.edad = edad;
    }

    public ProfileDTO(String nombre, String apellidoPaterno, String pais) {
        this.nombre = nombre;
        this.apellidoPaterno = apellidoPaterno;
        this.pais = pais;
    }
    
    

    public String getNombre() {
        return nombre;
    }

    public String getApellidoPaterno() {
        return apellidoPaterno;
    }

    public String getApellidoMaterno() {
        return apellidoMaterno;
    }

    public Calendar getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getFoto() {
        return foto;
    }

    public String getEmail() {
        return email;
    }

    public String getGenero() {
        return genero;
    }

    public String getPais() {
        return pais;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCelular() {
        return celular;
    }

    public String getDoreccion() {
        return doreccion;
    }

    public int getEdad() {
        return edad;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setApellidoPaterno(String apellidoPaterno) {
        this.apellidoPaterno = apellidoPaterno;
    }

    public void setApellidoMaterno(String apellidoMaterno) {
        this.apellidoMaterno = apellidoMaterno;
    }

    public void setFechaNacimiento(Calendar fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public void setDoreccion(String doreccion) {
        this.doreccion = doreccion;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }
    
    
}
