package com.ems.ems.entity;
import com.ems.ems.enums.Role;
import jakarta.persistence.*;

@Entity
@Table(name ="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true,nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column
    private boolean active= true;


    // default constructor
    public User(){}

    // getter and setter
    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id =id;
    }

    public String getEmail(){
        return email;
    }
    public void setEmail(String email){
        this.email=email;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password=password;
    }

    public Role getRole(){
        return role;
    }
    public void setRole(Role role){
        this.role=role;
    }

    public boolean isActive(){
        return active;
    }
    public void setActive(boolean active){
        this.active=active;
    }


}
