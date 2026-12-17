

package in.kce.wad.model;

public class User {

    private int id;
    private String username;
    private String password;
    private String email;
    private String patientName;
    private int age;
    private String ward;
    private String doctor;
    private String symptoms;

    public User() {
    }

    public User(String username, String password,
            String email, String patientName,
            int age, String ward, String doctor,
            String symptoms) {

        this.username = username;
        this.password = password;
        this.email = email;
        this.patientName = patientName;
        this.age = age;
        this.ward = ward;
        this.doctor = doctor;
        this.symptoms = symptoms;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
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

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getWard() {
        return ward;
    }

    public void setWard(String ward) {
        this.ward = ward;
    }

    public String getDoctor() {
        return doctor;
    }

    public void setDoctor(String doctor) {
        this.doctor = doctor;
    }

    public String getSymptoms() {
        return symptoms;
    }

    public void setSymptoms(String symptoms) {
        this.symptoms = symptoms;
    }
}
