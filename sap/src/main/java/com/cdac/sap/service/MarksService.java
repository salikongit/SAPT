package com.cdac.sap.service;

import com.cdac.sap.dto.MarksDTO;
import com.cdac.sap.dto.MarksSummaryDTO;
import com.cdac.sap.entities.Marks;
import com.cdac.sap.entities.Student;
import com.cdac.sap.entities.Subject;
import com.cdac.sap.exception.ResourceNotFoundException;
import com.cdac.sap.mapper.DtoMapper;
import com.cdac.sap.repository.MarksRepository;
import com.cdac.sap.repository.StudentRepository;
import com.cdac.sap.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MarksService {
    @Autowired
    private MarksRepository marksRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Transactional
    public MarksDTO addOrUpdateMarks(Long studentId, Long subjectId, Double marks) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));

        Marks marksEntity = marksRepository
                .findByStudent_StudentIdAndSubject_SubjectId(studentId, subjectId)
                .orElse(new Marks());

        marksEntity.setStudent(student);
        marksEntity.setSubject(subject);
        marksEntity.setMarks(marks);

        marksEntity = marksRepository.save(marksEntity);
        return DtoMapper.toMarksDto(marksEntity);
    }

    public List<MarksDTO> getMarksByStudent(Long studentId) {
        return marksRepository.findByStudent_StudentId(studentId).stream()
                .map(DtoMapper::toMarksDto)
                .collect(Collectors.toList());
    }

    public List<MarksDTO> getMarksBySubject(Long subjectId) {
        return marksRepository.findBySubject_SubjectId(subjectId).stream()
                .map(DtoMapper::toMarksDto)
                .collect(Collectors.toList());
    }

    @Transactional
    public void deleteMarks(Long studentId, Long subjectId) {
        marksRepository.findByStudent_StudentIdAndSubject_SubjectId(studentId, subjectId)
                .ifPresent(marksRepository::delete);
    }

    public MarksSummaryDTO getSubjectSummary(Long subjectId) {
        Subject subject = subjectRepository.findById(subjectId)
                .orElseThrow(() -> new ResourceNotFoundException("Subject not found"));
        List<Marks> marks = marksRepository.findBySubject_SubjectId(subjectId);

        MarksSummaryDTO dto = new MarksSummaryDTO();
        dto.setSubjectId(subject.getSubjectId());
        dto.setSubjectName(subject.getSubjectName());
        dto.setMarksTrend(marks.stream()
                .map(m -> {
                    MarksSummaryDTO.MarksPoint point = new MarksSummaryDTO.MarksPoint();
                    point.setStudentId(m.getStudent().getStudentId());
                    point.setStudentName(m.getStudent().getUser().getName());
                    point.setRollNo(m.getStudent().getRollNo());
                    point.setMarks(m.getMarks());
                    return point;
                })
                .collect(Collectors.toList()));
        dto.setAverageMarks(marks.stream()
                .mapToDouble(Marks::getMarks)
                .average()
                .orElse(0.0));
        dto.setHighestMarks(marks.stream()
                .map(Marks::getMarks)
                .max(Comparator.naturalOrder())
                .orElse(0.0));
        dto.setLowestMarks(marks.stream()
                .map(Marks::getMarks)
                .min(Comparator.naturalOrder())
                .orElse(0.0));
        return dto;
    }
}

