public class SomaLinhasColunas {

    public static void somaLinhas(int[][] m) {
        int soma;
        for(int i = 0; i < m.length; i++){
            soma = 0;
            for(int j = 0; j < m[0].length;j++){
                soma += m[i][j];
            }
            System.out.println("Soma linha " + (i+1) + ": " + soma);
        }
    }

    public static void somaColunas(int[][] m) {
        int soma;
        for(int j = 0; j < m[j].length; j++){
            soma = 0;
            for(int i = 0; i < m.length; i++){
                soma += m[i][j];
            }
            System.out.println("Soma Coluna " + (j+1) + ": " + soma);
        }
    }

    public static void main(String[] args) {
        int[][] m =    {
                            {1, 2, 3},
                            {3, 4, 5},
                            {5, 6, 7},
                            {7, 8, 8}
                        };

        somaLinhas(m);
        System.out.println();
        somaColunas(m);
    }

    
}