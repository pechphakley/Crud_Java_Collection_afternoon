package co.istad.collection;



public class Student {
    private String id;
    private String name;
    private String gender;
    private double score;
    private Boolean status;

    public Student() {}

    public Student(String id, String name, String gender, double score, Boolean status) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.score = score;
        this.status = status;
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getScore() {
        return score;
    }
    public void setScore(double score) {
        this.score = score;
    }

    public Boolean getStatus() {
        return status;
    }
    public void setStatus(Boolean status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', gender='%s', score=%.2f, status=%s}",
                id, name, gender, score, status);
    }
}
