package com.sonoda.odontologiawebee.model.entity;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.Email;

@Entity
@Table(name="user")
@NamedQuery(
    name="User.findByUsername",
        query="SELECT u FROM User u WHERE u.username = :username")
@NamedQuery(
    name="User.findByEmail",
        query="SELECT u FROM User u WHERE u.email = :email")
public class User implements Serializable {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name="username", unique=true, nullable=false)
    private String username;
    @Column(name="password")
    private String password;
    @Email
    @Column(name="email", unique=true, nullable=false)
    private String email;
    private String salt;
    private String rol;

    public User() {
    }

    public User(String username, String password, String email, String salt, String rol) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.salt = salt;
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }
}
