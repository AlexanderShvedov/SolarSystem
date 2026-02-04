package org.example;

import javafx.scene.paint.Color;
import javafx.scene.paint.PhongMaterial;
import javafx.scene.shape.Sphere;

import java.util.ArrayList;

public class MassiveSphere extends Sphere {

    private final double m;
    private final double bound = 1000;
    private final double r = 100;
    private static final double g = 10;
    private static final double delta_t = 0.01;
    private double v_x;
    private double v_y;
    private double v_z;

    MassiveSphere(double m, double v_x, double v_y, double v_z, double x, double y, double z) {
        this.m = m;
        this.v_x = v_x;
        this.v_y = v_y;
        this.v_z = v_z;
        this.setTranslateX(x);
        this.setTranslateY(y);
        this.setTranslateZ(z);
        this.setRadius(r);
    }
    void do_it_blue() {
        final PhongMaterial blueMaterial = new PhongMaterial();
        blueMaterial.setDiffuseColor(Color.BLUE);
        blueMaterial.setSpecularColor(Color.LIGHTBLUE);
        this.setMaterial(blueMaterial);
    }

    void do_it_red() {
        final PhongMaterial redMaterial = new PhongMaterial();
        redMaterial.setDiffuseColor(Color.RED);
        redMaterial.setSpecularColor(Color.PINK);
        this.setMaterial(redMaterial);
    }

    void do_it_yellow() {
        final PhongMaterial redMaterial = new PhongMaterial();
        redMaterial.setDiffuseColor(Color.YELLOW);
        redMaterial.setSpecularColor(Color.LIGHTYELLOW);
        this.setMaterial(redMaterial);
    }

    void do_it_cyan() {
        final PhongMaterial redMaterial = new PhongMaterial();
        redMaterial.setDiffuseColor(Color.CYAN);
        redMaterial.setSpecularColor(Color.LIGHTCYAN);
        this.setMaterial(redMaterial);
    }

    void do_it_green() {
        final PhongMaterial greenMaterial = new PhongMaterial();
        greenMaterial.setDiffuseColor(Color.GREEN);
        greenMaterial.setSpecularColor(Color.LIGHTGREEN);
        this.setMaterial(greenMaterial);
    }

    private double get_new_speed(double my_coord, double other_coord, double other_m) {
        double f = g * m * other_m / (my_coord - other_coord) * (my_coord - other_coord);
        int s = (my_coord < other_coord) ? 1 : -1;
        double a = f / m;
        return s * (a * delta_t);
    }

    public void do_the_math(ArrayList<MassiveSphere> others) {
        for (MassiveSphere other : others) {
            if (other != this) {
                v_x += get_new_speed(getTranslateX(), other.getTranslateX(), other.m);
                double new_x = getTranslateX() + v_x * delta_t;
                if (new_x < bound && new_x > -bound) {
                    setTranslateX(new_x);
                }

                v_y += get_new_speed(getTranslateY(), other.getTranslateY(), other.m);
                double new_y = getTranslateY() + v_y * delta_t;
                if (new_y < bound && new_y > -bound) {
                    setTranslateY(new_y);
                }

                v_z += get_new_speed(getTranslateZ(), other.getTranslateZ(), other.m);
                double new_z = getTranslateZ() + v_z * delta_t;
                if (new_z < bound && new_z > -bound) {
                    setTranslateZ(new_z);
                }

                double x = (getTranslateX() - other.getTranslateX()) * (getTranslateX() - other.getTranslateX());
                double y = (getTranslateY() - other.getTranslateY()) * (getTranslateY() - other.getTranslateY());
                double z = (getTranslateZ() - other.getTranslateZ()) * (getTranslateZ() - other.getTranslateZ());
                double ss = Math.sqrt(x + y + z);
                if (ss < 2 * r + 1) {
                    int s = (getTranslateX() < other.getTranslateX()) ? -1 : 1;
                    v_x += s * 50;
                    s = (getTranslateY() < other.getTranslateY()) ? -1 : 1;
                    v_y += s * 50;
                    s = (getTranslateZ() < other.getTranslateZ()) ? -1 : 1;
                    v_z += s * 50;
                }
            }
        }
    }
}
