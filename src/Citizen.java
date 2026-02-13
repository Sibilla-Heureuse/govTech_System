import java.time.LocalDate;

public class Citizen {
    private int nationalId;
    private String firstName;
    private String lastName;
    private String gender;
    private LocalDate dateOfBirth;

    public Citizen(int nationalId, String firstName, String lastName, String gender, LocalDate dateOfBirth){
        this.nationalId = nationalId;
        this.firstName = firstName;
        this.lastName = lastName ;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth ;

    }

    public int getNationalId() {
        return nationalId;
    }
    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public String getGender(){
        return gender ;
    }
    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setNationalId (int nationalId ){
        this.nationalId = nationalId;
    }
    public void setFirstName  (String firstName ) {
        this.firstName = firstName ;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public void getCitizen(int nationalId, String firstName, String lastName, String gender, LocalDate dateOfBirth ){
        System.out.println("Citizens' credentials: ID = " + nationalId + " FIRSTNAME= " + firstName + " LASTNAME= " + lastName + " gender= " + gender + "DATE OF BIRTH" + dateOfBirth);
    }
}
