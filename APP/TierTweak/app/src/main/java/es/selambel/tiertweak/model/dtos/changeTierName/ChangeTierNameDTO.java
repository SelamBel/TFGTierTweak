package es.selambel.tiertweak.model.dtos.changeTierName;

public class ChangeTierNameDTO {
    private String mail;
    private String name;
    private String newName;

    public ChangeTierNameDTO() {
    }

    public ChangeTierNameDTO(String mail, String name, String newName) {
        this.mail = mail;
        this.name = name;
        this.newName = newName;
    }

    @Override
    public String toString() {
        return "ChangeTierNameDTO{" +
                "mail='" + mail + '\'' +
                ", name='" + name + '\'' +
                ", newName='" + newName + '\'' +
                '}';
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getNewName() {
        return newName;
    }

    public void setNewName(String newName) {
        this.newName = newName;
    }
}
