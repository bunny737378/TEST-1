package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class zl9 {
    public static final zk4 a = new zk4(new za7((byte) 23), (byte) 1);

    public static final wzi a(uu5 uu5Var) {
        wzi wziVar = (wzi) uu5Var.k(jd8.a);
        if (wziVar != null) {
            return wziVar;
        }
        ds.r("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        return null;
    }
}
