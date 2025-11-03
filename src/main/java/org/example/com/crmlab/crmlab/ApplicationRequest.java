package org.example.com.crmlab.crmlab;

import jakarta.persistence.*;
import lombok.*;
import org.example.com.crmlab.crmlab.Course;
import org.example.com.crmlab.crmlab.Operator;

@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
public class ApplicationRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String userName;
    private String commentary;
    private String phone;
    private boolean handled = false;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @ManyToOne
    @JoinColumn(name = "operator_id")
    private Operator operator;
}