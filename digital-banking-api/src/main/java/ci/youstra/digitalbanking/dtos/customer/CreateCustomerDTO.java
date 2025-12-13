package ci.youstra.digitalbanking.dtos.customer;


public class CreateCustomerDTO {
    private String name;
    private String email;

    public CreateCustomerDTO() {
    }

    public CreateCustomerDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
