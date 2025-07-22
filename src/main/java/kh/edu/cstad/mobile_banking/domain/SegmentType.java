//package kh.edu.cstad.mobile_banking.domain;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import javax.swing.text.Segment;
//import java.util.List;
//
//@Entity
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//@Table(name = "SegmentType")
//public class SegmentType {
//    @Id
//    @GeneratedValue(strategy = GenerationType.AUTO)
//    private Integer segmentTypeId;
//
//    private String segmentType;
//
//    private Double overLimit;
//
//    private boolean isDeleted;
//
//    @OneToMany(mappedBy = "segmentType")
//    private List<CustomerSegment> customerSegments;
//}
