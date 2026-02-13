class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        //crio um listnode chamado principal iniciando nulo
        ListNode primario = new ListNode(-1);
        ListNode secundario = primario;//o apontamento faz com que secundario preencha primario

        while(list1!=null && list2!=null){
            // .val representa o valor do apontamento de list1 e 2
            if(list1.val <= list2.val){
                secundario.next = list1;//aponta para o proximo valor da cabeça de secundario e engata os valores de list 1
                list1 = list1.next;//a cabeça de list1 agora aponta para o proximo no apos a cabeça
            }
            else{
                secundario.next = list2;
                list2 = list2.next;
            }
            secundario = secundario.next;
        }

        if(list1 != null){
            secundario.next = list1;
        }
        if(list2 != null){
            secundario.next = list2;
        }
    return primario.next;
    }
}