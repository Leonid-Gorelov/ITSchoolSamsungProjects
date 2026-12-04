class Rectangle extends Figure implements Moveable {
    private float heigh;
    private float width;

    public Rectangle(float x, float y, float heigh, float width) {
        super(x + width / 2, y + heigh / 2);

        this.heigh = heigh;
        this.width = width;
    }

    @Override
    public float getArea() {
        return heigh * width;
    }

    @Override
    public float getPerimeter() {
        return heigh * 2 + width * 2;
    }

    @Override
    public void move(float dx, float dy) {
        x += dx;
        y += dy;
    }

    @Override
    public void resize(float koeff) {
        float startX = x - width / 2;
        float startY = y - heigh / 2;
        heigh *= koeff;
        width *= koeff;
        x = startX + width / 2;
        y = startY + heigh / 2;
    }

    @Override
    public String toString() {
        return "Rectangle\nCenter: (" + x + ", " + y + ")\nHeight: " + heigh + "\nWidth: " + width;
    }
}
