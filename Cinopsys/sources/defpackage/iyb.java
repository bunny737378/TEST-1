package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class iyb extends fu5 implements gt5 {
    public static final iyb z = new iyb(1, lyb.class, "railKey", "railKey(Lcom/cinopsys/movieshows/ui/screens/profile/own/FavouriteRailItem;)Ljava/lang/String;", 1);

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        t45 t45Var = (t45) obj;
        t45Var.getClass();
        if (t45Var instanceof s45) {
            rvb rvbVar = ((s45) t45Var).a;
            return cg5.n("fav_", rvbVar.l ? "show" : "movie", "_", rvbVar.a);
        }
        if (!(t45Var instanceof r45)) {
            qp3.c();
            return null;
        }
        w35 w35Var = ((r45) t45Var).a;
        return "fav_" + w35Var.c + "_" + w35Var.a;
    }
}
