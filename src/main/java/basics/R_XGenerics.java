package basics;

/**
 * Minimal generic class: {@code Gen<T>} holds one {@code T}, so the same class works as
 * {@code Gen<String>} or {@code Gen<Integer>} with compile-time type safety and no casts.
 */
public class R_XGenerics {

    public static void main(String[] args) {

        Gen<String> st=new Gen<>();
        st.setData("sumit");
        System.out.println(st.getData());//sumit
        Gen<Integer> sts=new Gen<>();
        sts.setData(4);
        System.out.println(sts.getData());//4

    }

}

class Gen<T>{

    private  T data;

    public void setData(T data){
        this.data=data;
    }
    public T getData(){
       return data;
    }

}
