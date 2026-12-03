import java.awt.Color;

public class Main {

    public static void main(String[] args) {
        Turtle snowmanArtist = new Turtle();
        snowmanArtist.up();
        snowmanArtist.penColor(new Color(15, 25, 55));
        snowmanArtist.width(6);
        for (int y = -260; y <= 260; y += 5) {
            snowmanArtist.setPosition(-260, y);
            snowmanArtist.down();
            snowmanArtist.setPosition(260, y);
            snowmanArtist.up();
        }

        snowmanArtist.penColor(Color.WHITE);
        snowmanArtist.width(6);
        for (int y = -260; y <= -135; y += 5) {
            snowmanArtist.setPosition(-260, y);
            snowmanArtist.down();
            snowmanArtist.setPosition(260, y);
            snowmanArtist.up();
        }

        int[][] bodyCircles = {
            {-95, 62},
            {-18, 46},
            {48,  32}
        };

        for (int i = 0; i < bodyCircles.length; i++) {
            int centerY = bodyCircles[i][0];
            int radius = bodyCircles[i][1];

            snowmanArtist.penColor(new Color(180, 215, 240));
            snowmanArtist.width(5);
            for (int r = radius + 2; r >= radius - 1; r -= 2) {
                snowmanArtist.setPosition(0, centerY - r);
                snowmanArtist.down();
                snowmanArtist.setPosition(0, centerY - r);
                double stepLen = (2.0 * Math.PI * r) / 36.0;
                for (int step = 0; step < 36; step++) {
                    snowmanArtist.forward(stepLen);
                    snowmanArtist.left(10);
                }
                snowmanArtist.up();
            }

            snowmanArtist.penColor(Color.WHITE);
            snowmanArtist.width(4);
            for (int r = radius - 2; r >= 2; r -= 3) {
                snowmanArtist.setPosition(0, centerY - r);
                double stepLen = (2.0 * Math.PI * r) / 36.0;
                snowmanArtist.down();
                for (int step = 0; step < 36; step++) {
                    snowmanArtist.forward(stepLen);
                    snowmanArtist.left(10);
                }
                snowmanArtist.up();
            }
        }

        int[] eyeXPositions = {-11, 11};
        for (int eyeX : eyeXPositions) {
            snowmanArtist.setPosition(eyeX, 56);
            snowmanArtist.penColor(Color.BLACK);
            snowmanArtist.width(7);
            snowmanArtist.down();
            snowmanArtist.setPosition(eyeX, 56);
            snowmanArtist.up();

            snowmanArtist.setPosition(eyeX - 1, 58);
            snowmanArtist.penColor(Color.WHITE);
            snowmanArtist.width(3);
            snowmanArtist.down();
            snowmanArtist.setPosition(eyeX - 1, 58);
            snowmanArtist.up();
        }

        snowmanArtist.setPosition(0, 48);
        snowmanArtist.penColor(new Color(255, 110, 0));
        snowmanArtist.width(3);
        snowmanArtist.down();
        for (int step = 0; step < 9; step++) {
            double length = 22.0 - (step * 1.8);
            snowmanArtist.forward(length);
            snowmanArtist.left(165);
            snowmanArtist.forward(length);
            snowmanArtist.right(165);
        }
        snowmanArtist.up();

        int[][] smilePoints = {
            {-13, 39}, {-7, 34}, {0, 32}, {7, 34}, {13, 39}
        };
        snowmanArtist.penColor(Color.DARK_GRAY);
        snowmanArtist.width(5);
        for (int[] point : smilePoints) {
            snowmanArtist.setPosition(point[0], point[1]);
            snowmanArtist.down();
            snowmanArtist.setPosition(point[0], point[1]);
            snowmanArtist.up();
        }

        snowmanArtist.penColor(new Color(200, 30, 30));
        snowmanArtist.width(12);
        snowmanArtist.setPosition(-28, 18);
        snowmanArtist.down();
        snowmanArtist.setPosition(28, 18);
        snowmanArtist.up();

        snowmanArtist.setPosition(15, 18);
        snowmanArtist.down();
        snowmanArtist.setPosition(20, -25);
        snowmanArtist.up();

        snowmanArtist.penColor(new Color(30, 140, 60));
        snowmanArtist.width(4);
        for (int x = -18; x <= 18; x += 12) {
            snowmanArtist.setPosition(x, 23);
            snowmanArtist.down();
            snowmanArtist.setPosition(x, 13);
            snowmanArtist.up();
        }
        for (int y = 7; y >= -17; y -= 12) {
            snowmanArtist.setPosition(12, y);
            snowmanArtist.down();
            snowmanArtist.setPosition(23, y);
            snowmanArtist.up();
        }

        snowmanArtist.penColor(new Color(30, 30, 35));
        snowmanArtist.width(8);
        snowmanArtist.setPosition(-36, 78);
        snowmanArtist.down();
        snowmanArtist.setPosition(36, 78);
        snowmanArtist.up();

        snowmanArtist.width(5);
        for (int y = 82; y <= 116; y += 3) {
            snowmanArtist.setPosition(-21, y);
            snowmanArtist.down();
            snowmanArtist.setPosition(21, y);
            snowmanArtist.up();
        }

        snowmanArtist.penColor(new Color(200, 30, 30));
        snowmanArtist.width(6);
        snowmanArtist.setPosition(-21, 85);
        snowmanArtist.down();
        snowmanArtist.setPosition(21, 85);
        snowmanArtist.up();

        snowmanArtist.penColor(Color.BLACK);
        snowmanArtist.width(7);
        for (int y = 2; y >= -30; y -= 16) {
            snowmanArtist.setPosition(0, y);
            snowmanArtist.down();
            snowmanArtist.setPosition(0, y);
            snowmanArtist.up();
        }

        snowmanArtist.penColor(new Color(101, 67, 33));
        snowmanArtist.width(4);

        snowmanArtist.setPosition(-40, -8);
        snowmanArtist.down();
        snowmanArtist.setPosition(-84, 22);
        snowmanArtist.setPosition(-98, 36);
        snowmanArtist.up();
        snowmanArtist.setPosition(-84, 22);
        snowmanArtist.down();
        snowmanArtist.setPosition(-102, 15);
        snowmanArtist.up();

        snowmanArtist.setPosition(40, -8);
        snowmanArtist.down();
        snowmanArtist.setPosition(84, 22);
        snowmanArtist.setPosition(98, 36);
        snowmanArtist.up();
        snowmanArtist.setPosition(84, 22);
        snowmanArtist.down();
        snowmanArtist.setPosition(102, 15);
        snowmanArtist.up();

        int[][] snowflakeCoords = {
            {-150, 125}, {-110, 75}, {-165, 15}, {-125, -45},
            {145, 130},  {105, 80},  {160, 20},  {130, -40},
            {-60, 150},  {65, 145},  {-85, -95}, {90, -90}
        };

        snowmanArtist.penColor(Color.WHITE);
        snowmanArtist.width(2);

        for (int[] coord : snowflakeCoords) {
            snowmanArtist.setPosition(coord[0], coord[1]);
            for (int arm = 0; arm < 6; arm++) {
                snowmanArtist.down();
                snowmanArtist.forward(10);
                snowmanArtist.backward(10);
                snowmanArtist.left(60);
                snowmanArtist.up();
            }
        }
    }
}