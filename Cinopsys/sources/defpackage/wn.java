package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class wn implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ qe8 t;
    public final /* synthetic */ LinkedHashMap u;

    public /* synthetic */ wn(qe8 qe8Var, LinkedHashMap linkedHashMap, byte b) {
        this.q = b;
        this.t = qe8Var;
        this.u = linkedHashMap;
    }

    @Override // defpackage.et5
    public final Object b() {
        byte b = this.q;
        LinkedHashMap linkedHashMap = this.u;
        qe8 qe8Var = this.t;
        switch (b) {
            case 0:
                StringBuilder sb = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb.append(' ');
                return tb2.r(new Object[]{linkedHashMap}, 1, "Caching term skus for receipts: \n %s", sb);
            case 1:
                StringBuilder sb2 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb2.append(' ');
                return tb2.r(new Object[]{linkedHashMap.keySet()}, 1, "Tokens in cache before saving %s", sb2);
            case 2:
                StringBuilder sb3 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb3.append(' ');
                return tb2.r(new Object[]{linkedHashMap.keySet()}, 1, "Tokens already posted: %s", sb3);
            case 3:
                StringBuilder sb4 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb4.append(' ');
                return tb2.r(new Object[]{linkedHashMap.keySet()}, 1, "Saving tokens %s", sb4);
            default:
                StringBuilder sb5 = new StringBuilder(ql2.R0(qe8Var.a(), "", null, null, null, 62));
                sb5.append(' ');
                return tb2.r(new Object[]{linkedHashMap}, 1, "Retrieved productData: %s", sb5);
        }
    }
}
