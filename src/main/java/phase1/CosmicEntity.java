package GitHub.solarSystem_titanLanding_g11.src.main.java.phase1;

import java.awt.*;
import java.awt.geom.Ellipse2D;

public class CosmicEntity {
    private int x;
    private int y;
    private int width;
    private int height;

    private Image image;

    public CosmicEntity(int x, int y, int width, int height, Image image) {
        this.x = CosmicEnvironment.FRAME_WIDTH/2 + x;
        this.y = CosmicEnvironment.FRAME_HEIGHT/2 + y;
        this.width = width;
        this.height = height;
        this.image = image;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void draw(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
//        g2.setColor(color);
        Shape shape =  new Ellipse2D.Double(x, y, width, height);
//        g2.fill(shape);

        if (image != null) {
            int imgWidth = width;
            int imgHeight = height;
            int imgX = x - width/2;
            int imgY = y - height/2;
            g.drawImage(image, imgX, imgY, imgHeight, imgWidth,  null);
        }
    }
    public void move(int dx, int dy) {
        x += dx;
        y += dy;
    }
}
//public class CosmicEntity extends JComponent { // Any Entity
//
//    private Image img;
//    private Ellipse2D.Double planet;
//    private String imgPath;
//
//    final static double G = 6.6743 * Math.pow(10, -20);
//
//    private double mass;
//    private int radius;
//
//    private double posX;
//    private double posY;
//    private double posZ;
//    private double vel1;
//    private double vel2;
//    private double vel3;
//
//    public CosmicEntity(double m, double x, double y, double z, int r, String imgPath){
//        this.mass = m;
//        this.radius = r;
//        this.posX = CosmicEnvironment.FRAME_WIDTH/2 + x;
//        this.posY = CosmicEnvironment.FRAME_HEIGHT/2 + y;
//        this.posZ = z;
//        this.imgPath = imgPath;
//
//        this.planet = new Ellipse2D.Double(this.posX - this.radius, this.posY - this.radius, 2*this.radius, 2*this.radius);
//
//        Toolkit t = Toolkit.getDefaultToolkit();
//        this.img = t.getImage(this.imgPath);
//
//    }
//    /**
//     *  Gets mass
//     *
//     * @return  mass
//     */
//    public double getMass() { return mass; }
//
//    public Image getImg() {
//        return img;
//    }
//
//    public void setMass(int mass) {
//        this.mass = mass;
//    }
//
//    public void setPosXYZ(int posX, int posZ, int posY) {
//        this.posX = posX;
//        this.posY = posY;
//        this.posZ = posZ;
//    }
//
//    public void setVel(double vel1, double vel2, double vel3) {
//        this.vel1 = vel1;
//        this.vel2 = vel2;
//        this.vel3 = vel3;
//    }
//
//    public double getPosX() {
//        return posX;
//    }
//
//    public double getPosY() {
//        return posY;
//    }
//
//    public int getRadius() {
//        return radius;
//    }
//
//    public void draw(Graphics2D g2, ImageObserver o) {
//        g2.drawImage(this.img, (int)this.planet.x, (int)this.planet.y, (int)this.planet.width, (int)this.planet.height, o);
//    }
//
////    public void paintComponent (Graphics g){
////        Graphics2D g2 = (Graphics2D) g;
//////        g2.setStroke(new BasicStroke(4.0f));
//////        g2.setColor(Color.green);
////        Toolkit t=Toolkit.getDefaultToolkit();
////        if (img == null){
////            img = t.getImage(this.imgPath);
////        }
////
////        PlanetCreator planet = new PlanetCreator(this.posX, this.posY, this.radius, img);
////
////        planet.draw(g2);
//////
//////        Rectangle box = new Rectangle(100, 130, 20, 30);
//////
//////        g2.draw(box);
////
////    }
////    static class PlanetCreator {
////
////        private Image img = null;
////        private Ellipse2D.Double planet;
////
////        public PlanetCreator(double x, double y, int r, Image img) {
////            this.img = img;
////            this.planet = new Ellipse2D.Double(x - r, y - r, 2*r, 2*r);
////        }
////
////        public void draw(Graphics2D g2) {
////
////            g2.drawImage(this.img, (int)this.planet.x, (int)this.planet.y, (int)this.planet.width, (int)this.planet.height, null);
////        }
//
////        public static Graphics2D drawImage(Image img, double x, double y, double w, double h, Graphics2D graphics) {
////            graphics.drawImage(img, round(x), round(y), round(w), round(h), null);
////            return graphics;
////        }
////        private static int round(double val) {
////            return (int) Math.round(val);
////        }
//
////        private double posX;
////        private int radius;
////        private double posY;
////        private Color ringColor;
//
////    }
//
//
//}
