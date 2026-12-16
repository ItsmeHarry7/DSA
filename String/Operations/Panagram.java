package String.Operations;

public class Panagram {
    public static void main(String[] args) {
        String str = " A the quick brown forx jumps over the lazy dog";
        byte [] arr = new byte[127];
        for(int i = 0; i<str.length();i++){;
        char ch = str.charAt(i);
        if(ch<=65 && ch >= 90) arr[ch+32]++;
        else arr[ch]++;
    }
        boolean assump = true;
        for(int i = 97;i<=122;i++){
            if(arr[i]==0){
                assump = true;
                break;
            }
        }
        System.out.println(str);
        if(assump){
            System.out.println("Panagram");
        }else{
            System.out.println("not ");
        }
    }
}
