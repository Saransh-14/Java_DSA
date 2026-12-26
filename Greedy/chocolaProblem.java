import java.util.Arrays;
import java.util.Collections;

public class chocolaProblem {
    /*
     * PROBLEM:
     * We are given a bar of chocolate composed of MxN square pieces. One should
     * break the chocolate into single
     * squares. Each break of a part of the chocolate is charges a cost expressed by
     * a positive integer.
     * This cost does not depend on the size of the part that is being broken but
     * only depends on the line the break
     * goes along. Let us denote the cost of breaking along consecutive verticle
     * lines with x1, x2, x3, ........,
     * Xm-1 and along horizontal lines with y1, y2, y3, .......................,
     * Yn-1.
     * Compute the minimal cost of breaking the chocolate into single squares.
     */

    /*
     * INFERENCE
     * 1. We will need to make a cut along each and every line in the grid in order
     * to cut the chocolate into
     * single squares.
     * 2. Each cut increases the number of chocolate pieces which further require
     * more number of cuts with their costs.
     * 3. (i) cost of horizontal cut = (number of vertical pieces)*(cost of cut at
     * that horizontal line)
     * (ii) cost of verticle cut = (number of horizontal pieces)*(cost of cut at
     * that verticle line)
     */

    /*
     * APPROACH
     * Since we know that each cut will increase the number of chocolate piece which
     * will inturn require more
     * number of cuts to cut them into single squares therefore, we will make the
     * cuts with maximum costs
     * in the beginning when the chocolate will be in its initial stage of dividing
     * with lowest number of pieces.
     * Thus saving the lower costing cuts for later will help us reduce overall
     * cost.
     * To achieve this we will be required to sort the horizontal and verticle cost
     * array in descending order.
     * Then chose the maximum of them both index wise and make that cut and move
     * that pointer forward
     * repeat this until both array are completely traversed.
     */

    public static Integer cut(int n, int m, Integer[] costVer, Integer[] costHor) {
        Arrays.sort(costVer, Collections.reverseOrder());
        Arrays.sort(costHor, Collections.reverseOrder());
        int h = 0, v = 0;
        int hp = 1, vp = 1;

        int finCost = 0;
        while (h < costHor.length && v < costVer.length) {
            if (costHor[h] >= costVer[v]) {
                finCost += costHor[h] * vp;
                h++;
                hp++;
            } else {
                finCost += costVer[v] * hp;
                v++;
                vp++;
            }
        }

        while (h < costHor.length) {
            finCost += costHor[h] * vp;
            h++;
            hp++;
        }
        while (v < costVer.length) {
            finCost += costVer[v] * hp;
            v++;
            vp++;
        }
        return finCost;
    }

    public static void main(String[] args) {
        int n = 4, m = 6;
        Integer[] costVer = { 2, 1, 3, 1, 4 };
        Integer[] costHor = { 4, 1, 2 };

        System.out.println(cut(n, m, costVer, costHor));
    }
}
