package SpaceObjects;
public class testArrayCreattion {


public static double[][] createArrays(double percentage, double[] inpArray   ){
        double[] minArray = new double[3];
        double[] maxArray = new double[3];   
        for(int d=0;d<3;d++){
            minArray[d] = inpArray[d] - (inpArray[d]*percentage/100);
            maxArray[d] = inpArray[d] + (inpArray[d]*percentage/100);
        }
        double max = 1+(percentage/100);
        double min = 1-(percentage/100);
        double[][] listArray = new double[3][50];
        
        for(int iA=0; iA<48; iA++){
            for(int d=0;d<3;d++){
                listArray[d][iA] = ((Math.random() * (max - min)) + min)*inpArray[d];
            }
        }
        for(int d=0;d<3;d++){
            listArray[d][48] = minArray[d];
            listArray[d][49] = maxArray[d];
        }
        
    return listArray;
}
public static void main(String[] args) {
    double[] array = {1.00,1.00,1.00};
    double per = 5.0;
    double[][] allArrays = createArrays(per,array);
    for(int f=0;f<50;f++){
        for(int k=0;k<3;k++){
            System.out.print(allArrays[k][f]);
        }
        System.out.print("\n");
    }
   
}


}