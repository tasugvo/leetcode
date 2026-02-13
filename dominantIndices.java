// # GEMINI #
class Solution {
    public int dominantIndices(int[] nums) {
        int count = 0;
        long somaDireita = 0; // Use long para não estourar o limite
        int qtdDireita = 0;

        // Vamos varrer o array de trás para frente (da direita para esquerda).
        // Assim, a gente já vai somando os números e sabe a média da direita.
        for (int i = nums.length - 1; i >= 0; i--) {
            
            // O último elemento nunca conta, pois não tem ninguém à direita dele.
            // Então só entramos no IF se já tivermos passado por alguém (qtdDireita > 0).
            if (qtdDireita > 0) {
                
                // A verificação original seria: nums[i] > (somaDireita / qtdDireita)
                // Mas divisão pode dar erro de precisão. 
                // Então multiplicamos: nums[i] * qtdDireita > somaDireita
                
                // Usamos (long) no nums[i] porque a multiplicação pode gerar um número muito grande
                if ((long) nums[i] * qtdDireita > somaDireita) {
                    count++;
                }
            }

            // Depois de verificar, adicionamos o número atual na soma 
            // para que ele conte como "direita" do próximo número (que está à esquerda)
            somaDireita += nums[i];
            qtdDireita++;
        }

        return count;
    }
}