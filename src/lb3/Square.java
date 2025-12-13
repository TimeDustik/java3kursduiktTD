package Laboratory_3;

public class Square extends Rectangle {

    @Override
    public void setWidth(int width) {
        super.setWidth(width);
        super.setHeight(width); // робимо висоту рівною ширині
    }

    @Override
    public void setHeight(int height) {
        super.setWidth(height); 
        super.setHeight(height); // робимо ширину рівною висоті
    }
}