import java.awt.*;
import java.awt.geom.*;
import java.awt.image.*;
import java.nio.file.*;
import javax.imageio.ImageIO;

// Original geometric glyphs, drawn in a normalized 100 x 100 coordinate space.
public class GeneratePhosphor {
    static final String[] NAMES = {"gauge","settings","power","maintenance","map",
        "vehicle","phone","music","cpu","usb","info"};
    static final int SIZE = 400;
    static void stroke(Graphics2D g, float w, Shape s) {
        g.setStroke(new BasicStroke(w, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g.draw(s);
    }
    static void line(Graphics2D g,float w,double x,double y,double xx,double yy) {
        stroke(g,w,new Line2D.Double(x,y,xx,yy));
    }
    static Shape path(double... xy) {
        Path2D p=new Path2D.Double(); p.moveTo(xy[0],xy[1]);
        for(int i=2;i<xy.length;i+=2)p.lineTo(xy[i],xy[i+1]); p.closePath(); return p;
    }
    static void circle(Graphics2D g,double x,double y,double r) {
        g.fill(new Ellipse2D.Double(x-r,y-r,r*2,r*2));
    }
    static void cut(Graphics2D g,Shape s) {
        Composite old=g.getComposite(); g.setComposite(AlphaComposite.Clear); g.fill(s); g.setComposite(old);
    }
    static void glyph(Graphics2D g,String name) {
        g.setColor(Color.WHITE);
        switch(name) {
            case "gauge" -> {
                stroke(g,6,new Arc2D.Double(15,18,70,70,-14,208,Arc2D.OPEN));
                for(int a=25;a<=155;a+=26) {
                    double t=Math.toRadians(a);
                    line(g,4.7f,50+27*Math.cos(t),53-27*Math.sin(t),
                        50+34*Math.cos(t),53-34*Math.sin(t));
                }
                line(g,5.5f,50,60,67,39);circle(g,50,60,6);
            }
            case "settings" -> {
                Area a=new Area(new Ellipse2D.Double(23,23,54,54));
                for(int i=0;i<8;i++) {
                    AffineTransform t=AffineTransform.getRotateInstance(i*Math.PI/4,50,50);
                    a.add(new Area(t.createTransformedShape(new RoundRectangle2D.Double(44,13,12,19,2,2))));
                }
                a.subtract(new Area(new Ellipse2D.Double(36,36,28,28)));g.fill(a);
            }
            case "power" -> {
                stroke(g,8,new Arc2D.Double(21,22,58,58,132,276,Arc2D.OPEN));
                line(g,8,50,16,50,47);
            }
            case "maintenance" -> {
                Graphics2D h=(Graphics2D)g.create();
                h.rotate(Math.PI/4,50,50);
                h.fill(new RoundRectangle2D.Double(43,36,14,50,14,14));
                Area head=new Area(new Ellipse2D.Double(29,10,42,42));
                head.subtract(new Area(path(39,6,61,6,61,26,50,33,39,26)));
                h.fill(head);h.dispose();
            }
            case "map" -> g.fill(path(17,67,82,18,65,84,49,62));
            case "vehicle" -> {
                g.fill(new RoundRectangle2D.Double(17,45,66,30,9,9));
                g.fill(path(22,48,34,26,66,26,78,48));
                g.fill(new RoundRectangle2D.Double(18,65,13,17,4,4));
                g.fill(new RoundRectangle2D.Double(69,65,13,17,4,4));
                line(g,5,15,45,23,45);line(g,5,77,45,85,45);
                cut(g,path(29,43,38,32,62,32,71,43));
                cut(g,new RoundRectangle2D.Double(24,51,14,7,3,3));
                cut(g,new RoundRectangle2D.Double(62,51,14,7,3,3));
            }
            case "phone" -> {
                Path2D p=new Path2D.Double();
                p.moveTo(28,18);p.quadTo(33,15,36,20);p.lineTo(44,34);
                p.quadTo(46,38,41,42);p.lineTo(35,47);
                p.quadTo(42,60,54,66);p.lineTo(61,58);
                p.quadTo(64,55,69,58);p.lineTo(82,67);
                p.quadTo(86,70,82,76);p.quadTo(74,87,61,82);
                p.quadTo(29,69,18,38);p.quadTo(14,26,28,18);p.closePath();g.fill(p);
                stroke(g,4.5f,new Arc2D.Double(42,16,42,42,0,90,Arc2D.OPEN));
                stroke(g,4.5f,new Arc2D.Double(42,28,30,30,0,90,Arc2D.OPEN));
            }
            case "music" -> {
                g.fill(path(36,26,77,16,77,30,42,39,42,71,36,71));
                g.fill(path(70,23,77,23,77,61,70,61));
                g.fill(new Ellipse2D.Double(19,63,23,16));g.fill(new Ellipse2D.Double(54,53,23,16));
            }
            case "cpu" -> {
                stroke(g,6,new RoundRectangle2D.Double(29,29,42,42,6,6));
                for(int i=0;i<3;i++) {
                    double v=36+i*14;
                    line(g,4.6f,v,17,v,29);line(g,4.6f,v,71,v,83);
                    line(g,4.6f,17,v,29,v);line(g,4.6f,71,v,83,v);
                }
            }
            case "usb" -> {
                line(g,5,50,72,50,26);g.fill(path(50,13,41,27,59,27));
                Path2D p=new Path2D.Double();p.moveTo(50,63);p.curveTo(50,51,30,56,30,41);
                stroke(g,5,p);circle(g,30,38,6);
                p=new Path2D.Double();p.moveTo(50,54);p.curveTo(50,42,70,47,70,33);
                stroke(g,5,p);g.fill(new Rectangle2D.Double(64,24,12,12));
                circle(g,50,77,7);
            }
            case "info" -> {
                circle(g,55,24,8);
                Path2D p=new Path2D.Double();p.moveTo(36,43);p.quadTo(51,33,58,40);
                p.quadTo(61,44,56,57);p.lineTo(48,75);p.quadTo(44,83,60,74);
                p.lineTo(62,77);p.quadTo(48,90,39,82);p.quadTo(34,78,39,66);
                p.lineTo(47,46);p.quadTo(49,41,38,47);p.closePath();g.fill(p);
            }
            default -> throw new IllegalArgumentException(name);
        }
    }
    static BufferedImage render(String name) {
        BufferedImage mask=new BufferedImage(SIZE,SIZE,BufferedImage.TYPE_INT_ARGB);
        Graphics2D g=mask.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,RenderingHints.VALUE_ANTIALIAS_ON);
        g.scale(SIZE/100.0,SIZE/100.0); glyph(g,name);g.dispose();
        float[] alpha=new float[SIZE*SIZE];
        for(int y=0;y<SIZE;y++)for(int x=0;x<SIZE;x++)alpha[y*SIZE+x]=(mask.getRGB(x,y)>>>24)/255f;
        float[] a=blur(alpha,7.0), b=blur(alpha,16.0);
        BufferedImage result=new BufferedImage(SIZE,SIZE,BufferedImage.TYPE_INT_ARGB);
        for(int y=0;y<SIZE;y++)for(int x=0;x<SIZE;x++) {
            int i=y*SIZE+x;float core=alpha[i], halo=Math.min(1f,a[i]*.56f+b[i]*.26f);
            float out=core+halo*(1-core);
            if(out<.003f)continue;
            float w=core/out;
            int r=Math.round(248*w+98*(1-w)), green=Math.round(250*w+218*(1-w)),
                blue=Math.round(239*w+155*(1-w));
            result.setRGB(x,y,(Math.round(out*255)<<24)|(r<<16)|(green<<8)|blue);
        }
        return result;
    }
    static float[] blur(float[] in,double sigma) {
        int rad=(int)Math.ceil(3*sigma);float[] k=new float[rad*2+1];double sum=0;
        for(int i=-rad;i<=rad;i++){k[i+rad]=(float)Math.exp(-i*i/(2*sigma*sigma));sum+=k[i+rad];}
        for(int i=0;i<k.length;i++)k[i]/=sum;
        float[] temp=new float[in.length],out=new float[in.length];
        for(int y=0;y<SIZE;y++)for(int x=0;x<SIZE;x++){
            float s=0;for(int j=-rad;j<=rad;j++)if(x+j>=0&&x+j<SIZE)s+=in[y*SIZE+x+j]*k[j+rad];temp[y*SIZE+x]=s;
        }
        for(int y=0;y<SIZE;y++)for(int x=0;x<SIZE;x++){
            float s=0;for(int j=-rad;j<=rad;j++)if(y+j>=0&&y+j<SIZE)s+=temp[(y+j)*SIZE+x]*k[j+rad];out[y*SIZE+x]=s;
        }
        return out;
    }
    public static void main(String[] args) throws Exception {
        Path base=Path.of(args.length>0?args[0]:"phosphor");
        for(String name:NAMES){
            BufferedImage master=render(name);
            for(int size:new int[]{40,80,256}){
                Path dir=base.resolve(Integer.toString(size));Files.createDirectories(dir);
                BufferedImage dest=new BufferedImage(size,size,BufferedImage.TYPE_INT_ARGB);
                Graphics2D g=dest.createGraphics();
                g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,RenderingHints.VALUE_INTERPOLATION_BICUBIC);
                g.drawImage(master,0,0,size,size,null);g.dispose();
                ImageIO.write(dest,"png",dir.resolve(name+".png").toFile());
            }
        }
    }
}
