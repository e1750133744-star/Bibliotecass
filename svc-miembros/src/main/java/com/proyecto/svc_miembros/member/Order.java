
package com.proyecto.svc_miembros.member;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long orderId;

    @Column(name = "book_id", nullable = false)
    private String nombre;

    @Column(name = "member_id")
    private String memberEmail;

    @Column(name = "email_member")
    private String membertype;

    @Column(name = "member_type")
    private String registrationDate;

    @Column(name = "registration_date")
    private Integer loanactive;

    @Column(name = "loan_active")
    private Boolean loanActive;
}
