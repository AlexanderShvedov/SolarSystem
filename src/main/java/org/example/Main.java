package org.example;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.ScrollEvent;
import javafx.scene.transform.Rotate;
import javafx.stage.Stage;
import javafx.scene.*;
import java.util.ArrayList;

public class Main extends Application {
    AnimationTimer simulation;
    final ArrayList<MassiveSphere> spheres = new ArrayList<>();
    private static class RotateCamera extends Group {

        private final Camera camera;
        private final Rotate xRotate = new Rotate(-90, Rotate.X_AXIS);
        private final Rotate yRotate = new Rotate(0, Rotate.Y_AXIS);
        private final Rotate zRotate = new Rotate(0, Rotate.Z_AXIS);

        public RotateCamera() {
            camera = new PerspectiveCamera(true);
            camera.setFarClip(6000);
            camera.setNearClip(0.01);
            camera.setTranslateY(-2000);
            camera.getTransforms().addAll(xRotate, yRotate, zRotate);
        }
    }

    @Override
    public void start(Stage stage) {
        RotateCamera g = new RotateCamera();
        Scene scene = new Scene(g, 1200, 1200);
        scene.setCamera(g.camera);

        MassiveSphere a = new MassiveSphere(SpheresConsts.RED_M
                , SpheresConsts.RED_V_X
                , SpheresConsts.RED_V_Y
                , SpheresConsts.RED_V_Z
                , SpheresConsts.RED_X
                , SpheresConsts.RED_Y
                , SpheresConsts.RED_Z);
        a.do_it_red();

        MassiveSphere b = new MassiveSphere(SpheresConsts.BLUE_M
                , SpheresConsts.BLUE_V_X
                , SpheresConsts.BLUE_V_Y
                , SpheresConsts.BLUE_V_Z
                , SpheresConsts.BLUE_X
                , SpheresConsts.BLUE_Y
                , SpheresConsts.BLUE_Z);
        b.do_it_blue();

        MassiveSphere c = new MassiveSphere(SpheresConsts.GREEN_M
                , SpheresConsts.GREEN_V_X
                , SpheresConsts.GREEN_V_Y
                , SpheresConsts.GREEN_V_Z
                , SpheresConsts.GREEN_X
                , SpheresConsts.GREEN_Y
                , SpheresConsts.GREEN_Z);
        c.do_it_green();

        MassiveSphere d = new MassiveSphere(SpheresConsts.YELLOW_M
                , SpheresConsts.YELLOW_V_X
                , SpheresConsts.YELLOW_V_Y
                , SpheresConsts.YELLOW_V_Z
                , SpheresConsts.YELLOW_X
                , SpheresConsts.YELLOW_Y
                , SpheresConsts.YELLOW_Z);
        d.do_it_yellow();

        MassiveSphere ee = new MassiveSphere(SpheresConsts.CYAN_M
                , SpheresConsts.CYAN_V_X
                , SpheresConsts.CYAN_V_Y
                , SpheresConsts.CYAN_V_Z
                , SpheresConsts.CYAN_X
                , SpheresConsts.CYAN_Y
                , SpheresConsts.CYAN_Z);
        ee.do_it_cyan();

        spheres.add(a);
        spheres.add(b);
        spheres.add(c);
        spheres.add(d);
        spheres.add(ee);

        for (MassiveSphere sphere: spheres) {
            g.getChildren().add(sphere);
        }



        stage.setScene(scene);
        stage.show();
        scene.setOnScroll((final ScrollEvent e) -> {
            g.xRotate.setAngle(g.xRotate.getAngle() + e.getDeltaY() / 10);
            g.yRotate.setAngle(g.yRotate.getAngle() - e.getDeltaX() / 10);
            g.setTranslateX(g.getTranslateX() + e.getDeltaX());
            g.setTranslateY(g.getTranslateY() + e.getDeltaY());
        });
        scene.setOnKeyPressed((KeyEvent e) -> {
            System.out.println(g.getTranslateY());
            KeyCode code = e.getCode();
            switch (code) {
                case LEFT:
                    g.zRotate.setAngle(g.zRotate.getAngle() + 10);
                    break;
                case RIGHT:
                    g.zRotate.setAngle(g.zRotate.getAngle() - 10);
                    break;
                case UP:
                    g.setTranslateY(g.getTranslateY() - 100);
                    break;
                case DOWN:
                    g.setTranslateY(g.getTranslateY() + 100);
                    break;
                case HOME:
                    g.xRotate.setAngle(-90);
                    g.yRotate.setAngle(0);
                    g.zRotate.setAngle(0);
                    g.setTranslateX(0);
                    g.setTranslateY(0);
                    g.setTranslateZ(0);
                    break;
                default:
                    break;
            }
        });
        startSimulation();
    }
    public static void main(String[] args) {
        launch(args);
    }

    private void startSimulation() {
        simulation = new AnimationTimer() {
            @Override
            public void handle(long now) {
                for (MassiveSphere sphere: spheres) {
                    sphere.do_the_math(spheres);
                }
            }
        };
        simulation.start();
    }

}