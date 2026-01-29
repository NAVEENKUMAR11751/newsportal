package com.naveen.newsportal.core.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;
import org.apache.sling.models.annotations.injectorspecific.ChildResource;
import javax.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.List;

@Model(adaptables = Resource.class)
public class SchoolDetailsModel {

    @ValueMapValue
    private String schooldetails;

    @ChildResource
    private List<Student> students;

    @ChildResource
    private List<Teacher> teachers;

    public String getSchooldetails() {
        return schooldetails;
    }

    public List<Student> getStudents() {
        return students != null ? students : new ArrayList<>();
    }

    public List<Teacher> getTeachers() {
        return teachers != null ? teachers : new ArrayList<>();
    }

    public static class Student {
        @ValueMapValue
        private String name;
        @ValueMapValue
        private String age;
        @ValueMapValue
        private String dob;
        @ValueMapValue
        private String gender;
        @ValueMapValue
        private String image;
        @ValueMapValue
        private String status;

        public String getName() { return name; }
        public String getAge() { return age; }
        public String getDob() { return dob; }
        public String getGender() { return gender; }
        public String getImage() { return image; }
        public String getStatus() { return status; }
    }

    public static class Teacher {
        @ValueMapValue
        private String name;
        @ValueMapValue
        private String age;
        @ValueMapValue
        private String dob;
        @ValueMapValue
        private String gender;
        @ValueMapValue
        private String subject;
        @ValueMapValue
        private String experience;
        @ValueMapValue
        private String image;
        @ValueMapValue
        private String status;

        public String getName() { return name; }
        public String getAge() { return age; }
        public String getDob() { return dob; }
        public String getGender() { return gender; }
        public String getSubject() { return subject; }
        public String getExperience() { return experience; }
        public String getImage() { return image; }
        public String getStatus() { return status; }
    }
}
