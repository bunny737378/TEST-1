package defpackage;

import java.text.Collator;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class rk0 implements Comparator {
    public final /* synthetic */ pk5 q;
    public final /* synthetic */ Collator t;
    public final /* synthetic */ yj0 u;

    public rk0(pk5 pk5Var, Collator collator, yj0 yj0Var) {
        this.q = pk5Var;
        this.t = collator;
        this.u = yj0Var;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iCompare = this.q.compare(obj, obj2);
        if (iCompare != 0) {
            return iCompare;
        }
        String str = ((pk0) obj).a;
        yj0 yj0Var = this.u;
        return this.t.compare((String) yj0Var.j(str), (String) yj0Var.j(((pk0) obj2).a));
    }
}
