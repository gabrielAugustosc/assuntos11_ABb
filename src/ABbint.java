public class ABbint {

    private class NO{
        int dado;
        NO esq, dir;
    }

    public NO root = null;
    //começar com a arvore zerada

    public NO inserir(NO p, int info) {
        if (p==null){
            p= new NO();
            p.dado = info;
            p.esq = null;
            p.dir = null;
        }
        else if (info < p.dado)
            p.esq = inserir(p.esq, info);
        else
            p.dir = inserir(p.dir, info);
        return p;
    }

    public void show(NO p) {
        if(p!=null){
            show(p.esq);
            System.out.println(p.dado);
            show(p.dir);
        }
    }

}
