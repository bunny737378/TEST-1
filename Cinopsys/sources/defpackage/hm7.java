package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class hm7 implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ px6 t;

    public /* synthetic */ hm7(px6 px6Var, byte b) {
        this.q = b;
        this.t = px6Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        px6 px6Var = this.t;
        switch (b) {
            case 0:
                return Integer.valueOf(px6Var.d(((pm7) obj).getKey())).compareTo(Integer.valueOf(px6Var.d(((pm7) obj2).getKey())));
            case 1:
                return Integer.valueOf(px6Var.d(((pm7) obj).getKey())).compareTo(Integer.valueOf(px6Var.d(((pm7) obj2).getKey())));
            case 2:
                return Integer.valueOf(px6Var.d(((pm7) obj2).getKey())).compareTo(Integer.valueOf(px6Var.d(((pm7) obj).getKey())));
            default:
                return Integer.valueOf(px6Var.d(((pm7) obj2).getKey())).compareTo(Integer.valueOf(px6Var.d(((pm7) obj).getKey())));
        }
    }
}
